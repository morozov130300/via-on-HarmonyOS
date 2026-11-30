import camera from '@ohos.multimedia.camera'
import image from '@ohos.multimedia.image'
import { BarcodeReader, Binarizer, Format, Options } from '@harmony-lib/zxing'
import { common2D } from '@kit.ArkGraphics2D'
import { abilityAccessCtrl, common, Permissions } from '@kit.AbilityKit'
import { BusinessError } from '@kit.BasicServicesKit'

// OpenHarmony 设备专用扫码器（无 ScanKit 时兜底）：
// Camera Kit 预览流经 ImageReceiver 直取 Y 平面 → 原样包成 PixelMap → zxing-cpp 原生解码。
//
// 解码核 @harmony-lib/zxing 的 libzxingcpp.so 只认两种 PixelMap 格式（ARM64 反汇编 readBitmap
// 里仅 cmp #6 / cmp #3 两个分支）：6=ALPHA_8 按 rowStride×height 读入直接当灰度、3=RGBA_8888。
// NV21/NV12/RGB_565 一律抛 Unsupported image format。故这里把相机 Y 平面零转换塞进 ALPHA_8
// （省掉 Y→RGBA 的 4 倍带宽与转换），仅当设备建不出 ALPHA_8 PixelMap 时才降级扩成 RGBA。
//
// 相比旧的自建实现（taskpool 里跑 ArkTS 版 zxing：降采样 + Global/Hybrid 二值化 + 反色多路重试），
// 解码全程在 native 线程池（napi_create_async_work），不占 ArkTS 主线程、不吃 taskpool 名额。
@ComponentV2
export struct OpenHarmonyQrScanner {
  @Param @Require context: common.UIAbilityContext
  @Event onResult: (value: string) => void = (_value: string): void => {}
  @Event onClose: () => void = (): void => {}

  @Local private surfaceId: string = ''
  @Local private status: string = '正在准备相机'
  @Local private zoomRatio: number = 1
  private xController: XComponentController = new XComponentController()
  private imageReceiver: image.ImageReceiver | undefined = undefined
  private cameraInput: camera.CameraInput | undefined = undefined
  private previewOutput: camera.PreviewOutput | undefined = undefined
  private frameOutput: camera.PreviewOutput | undefined = undefined
  private session: camera.CaptureSession | undefined = undefined
  private stopped: boolean = false
  private cameraStarting: boolean = false
  private reading: boolean = false
  private lastDecodeAt: number = 0
  private permissionGranted: boolean = false
  private zoomRange: number[] = [1, 1]
  private systemZoom: boolean = false
  private gestureBaseZoom: number = 1
  // ALPHA_8 建型失败后置位，后续帧直接走 RGBA 兜底，避免每帧重试
  private lumFormatFailed: boolean = false
  // 只扫二维码、单结果即停；tryDownscale 交给 native 做，比 ArkTS 侧手工降采样省一次全图遍历
  private reader: BarcodeReader = new BarcodeReader(new Options(
    new Set<Format>([Format.QR_CODE]),
    false, // tryHarder：关，靠 tryDownscale 保证速度
    true, // tryRotate：取帧方向随设备持握变化，交给 native 转身最省事
    false, // tryInvert：反色码极罕见，关掉省一整遍全图解码
    true, // tryDownscale：大图自动降采样
    false, // tryDenoise
    false, // isPure：真实取景有背景干扰
    Binarizer.LOCAL_AVERAGE, // 光照不均比全局直方图稳
    3, // downscaleFactor
    500, // downscaleThreshold
    2, // minLineCount
    1 // maxNumberOfSymbols：拿到一个就返回
  ))

  aboutToAppear(): void {
    this.requestCameraPermission()
  }

  aboutToDisappear(): void {
    this.stopCamera()
  }

  private async requestCameraPermission(): Promise<void> {
    try {
      const manager = abilityAccessCtrl.createAtManager()
      const result = await manager.requestPermissionsFromUser(this.context, ['ohos.permission.CAMERA' as Permissions])
      if (result.authResults.length === 0 || result.authResults[0] !== 0) {
        this.status = '未获得相机权限'
        return
      }
      this.permissionGranted = true
      this.status = '将二维码放入取景范围'
      if (this.surfaceId !== '') {
        await this.startCamera()
      }
    } catch (error) {
      const businessError = error as BusinessError
      this.status = `相机权限失败 (${businessError.code})`
    }
  }

  private async startCamera(): Promise<void> {
    if (this.stopped || this.cameraStarting || !this.permissionGranted || this.surfaceId === '') {
      return
    }
    this.cameraStarting = true
    let stage: string = '获取相机服务'
    try {
      const manager = camera.getCameraManager(this.context)
      stage = '枚举摄像头'
      const cameras = manager.getSupportedCameras()
      console.info(`OpenHarmony camera devices: ${cameras.length}`)
      if (cameras.length === 0) {
        this.status = '设备没有可用摄像头'
        return
      }
      let selected = cameras[0]
      for (let i = 0; i < cameras.length; i++) {
        if (cameras[i].cameraPosition === camera.CameraPosition.CAMERA_POSITION_BACK) {
          selected = cameras[i]
          break
        }
      }
      stage = '查询相机输出能力'
      const capabilities = manager.getSupportedOutputCapability(selected)
      if (capabilities.previewProfiles.length === 0) {
        this.status = '摄像头不支持扫码预览'
        return
      }
      const preview = this.pickPreviewProfile(capabilities.previewProfiles)
      stage = '创建取帧接收器'
      // 接收器尺寸与预览档位一致（2000=JPEG 组件槽位，底层透传预览原始缓冲）
      this.imageReceiver = image.createImageReceiver(preview.size.width, preview.size.height, 2000, 8)
      this.imageReceiver.on('imageArrival', (): void => {
        this.onFrameArrival()
      })
      stage = '创建摄像头输入'
      this.cameraInput = manager.createCameraInput(selected)
      stage = '创建预览输出'
      this.previewOutput = manager.createPreviewOutput(preview, this.surfaceId)
      this.xController.setXComponentSurfaceSize({
        surfaceWidth: preview.size.width,
        surfaceHeight: preview.size.height
      })
      stage = '创建取帧输出'
      const receiverSurfaceId = await this.imageReceiver.getReceivingSurfaceId()
      this.frameOutput = manager.createPreviewOutput(preview, receiverSurfaceId)
      stage = '打开摄像头'
      await this.cameraInput.open()
      stage = '创建相机会话'
      this.session = manager.createCaptureSession()
      stage = '配置相机会话'
      this.session.beginConfig()
      this.session.addInput(this.cameraInput)
      this.session.addOutput(this.previewOutput)
      this.session.addOutput(this.frameOutput)
      stage = '提交相机配置'
      await this.session.commitConfig()
      stage = '启动相机预览'
      await this.session.start()
      // 连续自动对焦：对焦拉胯会让识别整段拖慢，支持就开
      try {
        this.session.setFocusMode(camera.FocusMode.FOCUS_MODE_CONTINUOUS_AUTO)
      } catch (_error) {
      }
      // 变焦范围（会话级）：硬件支持则走相机变焦，否则解码/显示层软件变焦兜底
      try {
        this.zoomRange = this.session.getZoomRatioRange()
        this.session.setZoomRatio(1)
      } catch (_error) {
        this.zoomRange = [1, 1]
      }
      this.systemZoom = this.zoomRange.length >= 2 && this.zoomRange[1] > this.zoomRange[0]
      this.cameraStarting = false
    } catch (error) {
      const businessError = error as BusinessError
      this.status = `${stage}失败 (${businessError.code})`
      console.error(`OpenHarmony camera stage ${stage} failed: ${businessError.code}`)
      await this.releaseCamera()
      this.cameraStarting = false
    }
  }

  // 预览档位选择：最接近 1280×720（16:9）的一档，取景满幅、解码量适中
  private pickPreviewProfile(profiles: camera.Profile[]): camera.Profile {
    let best = profiles[0]
    let bestGap = Number.MAX_VALUE
    for (let i = 0; i < profiles.length; i++) {
      const w = profiles[i].size.width
      const h = profiles[i].size.height
      const gap = Math.abs(w * 9 - h * 16) + Math.abs(w - 1280)
      if (gap < bestGap) {
        bestGap = gap
        best = profiles[i]
      }
    }
    return best
  }

  // 双指捏合缩放：硬件变焦优先；不支持时软件变焦（视觉放大 + 解码 ROI 裁剪）
  private applyZoom(scale: number): void {
    const max = this.systemZoom ? this.zoomRange[1] : 5
    const ratio = Math.min(max, Math.max(1, this.gestureBaseZoom * scale))
    if (this.systemZoom && this.session !== undefined) {
      try {
        this.session.setZoomRatio(ratio)
      } catch (_error) {
      }
    }
    this.zoomRatio = Math.round(ratio * 10) / 10
  }

  // 软件变焦不进像素拷贝：只把取景中心区域框给原生解码，省掉每帧一次手动裁剪
  private centerRoi(width: number, height: number): common2D.Rect {
    const cw = Math.floor(width / this.zoomRatio)
    const ch = Math.floor(height / this.zoomRatio)
    const left = Math.floor((width - cw) / 2)
    const top = Math.floor((height - ch) / 2)
    const rect: common2D.Rect = {
      left: left,
      top: top,
      right: left + cw,
      bottom: top + ch
    }
    return rect
  }

  // Y 平面 → 单通道 PixelMap：stride 有行尾填充时先压紧成紧凑灰度，其余零转换直通
  private async toLumPixelMap(yuv: Uint8ClampedArray, width: number, height: number,
    stride: number): Promise<image.PixelMap> {
    const count = width * height
    const tight = new Uint8Array(count)
    if (stride === width && yuv.byteOffset === 0) {
      tight.set(yuv.subarray(0, count))
    } else {
      for (let y = 0; y < height; y++) {
        const from = y * stride
        tight.set(yuv.subarray(from, from + width), y * width)
      }
    }
    // ALPHA_8 每行按 4 字节对齐，行宽非 4 倍数时建型会错位，直接降级
    if (!this.lumFormatFailed && width % 4 === 0) {
      try {
        const lumOptions: image.InitializationOptions = {
          size: { width: width, height: height },
          srcPixelFormat: image.PixelMapFormat.ALPHA_8,
          pixelFormat: image.PixelMapFormat.ALPHA_8,
          editable: false
        }
        return await image.createPixelMap(tight.buffer as ArrayBuffer, lumOptions)
      } catch (error) {
        this.lumFormatFailed = true
        console.warn(`ALPHA_8 pixelmap unavailable, fallback RGBA: ${(error as BusinessError).code}`)
      }
    }
    // 兜底：亮度铺成 RGBA（R=G=B=Y），原生读进去自己再转灰度
    const rgba = new Uint8Array(count * 4)
    for (let i = 0; i < count; i++) {
      const value = tight[i]
      const offset = i * 4
      rgba[offset] = value
      rgba[offset + 1] = value
      rgba[offset + 2] = value
      rgba[offset + 3] = 255
    }
    const rgbaOptions: image.InitializationOptions = {
      size: { width: width, height: height },
      srcPixelFormat: image.PixelMapFormat.RGBA_8888,
      pixelFormat: image.PixelMapFormat.RGBA_8888,
      editable: false
    }
    return await image.createPixelMap(rgba.buffer as ArrayBuffer, rgbaOptions)
  }

  // 排空最新帧：节流/解码占用时不读帧会让接收队列积满、预览流帧率崩塌
  private async drainFrame(): Promise<void> {
    try {
      const img = await this.imageReceiver?.readLatestImage()
      try {
        await img?.release()
      } catch (_error) {
      }
    } catch (_error) {
    }
  }

  // 帧到达即读最新帧投递原生解码；reading 防重入，节流控制解码频率
  private async onFrameArrival(): Promise<void> {
    if (this.stopped || this.imageReceiver === undefined) {
      return
    }
    if (this.reading) {
      await this.drainFrame()
      return
    }
    this.reading = true
    let captured: image.Image | undefined = undefined
    let pixelMap: image.PixelMap | undefined = undefined
    try {
      const now = Date.now()
      if (now - this.lastDecodeAt < 50) {
        await this.drainFrame()
        return
      }
      this.lastDecodeAt = now
      captured = await this.imageReceiver.readLatestImage()
      if (this.stopped || captured === undefined) {
        return
      }
      const component = await captured.getComponent(image.ComponentType.JPEG)
      const width = captured.size.width
      const height = captured.size.height
      const stride = component.rowStride > 0 ? component.rowStride : width
      const yuv = new Uint8ClampedArray(component.byteBuffer)
      await captured.release()
      captured = undefined
      if (this.stopped) {
        return
      }
      pixelMap = await this.toLumPixelMap(yuv, width, height, stride)
      const roi = !this.systemZoom && this.zoomRatio > 1 ? this.centerRoi(width, height) : undefined
      const results = await this.reader.read(pixelMap, roi, 0)
      console.info(`OH scan decode ${this.reader.lastReadTime}ms plane=${width}x${height} ` +
        `roi=${roi === undefined ? 'full' : 'center'} hit=${results.length > 0}`)
      const value = results.length > 0 && results[0].text !== undefined ? results[0].text : ''
      if (!this.stopped && value !== '') {
        this.stopCamera()
        this.onResult(value)
      }
    } catch (error) {
      // 无码帧属正常轮询；相机异常已在 startCamera 上报
      const businessError = error as BusinessError
      if (businessError.code !== undefined) {
        console.error(`OH scan frame failed: ${businessError.code} ${businessError.message ?? ''}`)
      }
    } finally {
      if (pixelMap !== undefined) {
        try {
          await pixelMap.release()
        } catch (_error) {
        }
      }
      if (captured !== undefined) {
        try {
          await captured.release()
        } catch (_error) {
        }
      }
      this.reading = false
    }
  }

  private async releaseCamera(): Promise<void> {
    try {
      await this.session?.stop()
    } catch (_error) {
    }
    try {
      await this.session?.release()
    } catch (_error) {
    }
    try {
      await this.frameOutput?.release()
    } catch (_error) {
    }
    try {
      await this.previewOutput?.release()
    } catch (_error) {
    }
    try {
      await this.cameraInput?.close()
    } catch (_error) {
    }
    try {
      await this.imageReceiver?.release()
    } catch (_error) {
    }
    this.session = undefined
    this.frameOutput = undefined
    this.previewOutput = undefined
    this.cameraInput = undefined
    this.imageReceiver = undefined
  }

  private async stopCamera(): Promise<void> {
    if (this.stopped) {
      return
    }
    this.stopped = true
    this.permissionGranted = false
    await this.releaseCamera()
  }

  build() {
    Stack() {
      XComponent({ id: 'uia_oh_qr_camera', type: XComponentType.SURFACE, controller: this.xController })
        .width('100%')
        .height('100%')
        .onLoad((): void => {
          this.surfaceId = this.xController.getXComponentSurfaceId()
          this.xController.setXComponentSurfaceSize({
            surfaceWidth: 1280,
            surfaceHeight: 720
          })
          if (this.permissionGranted) {
            this.startCamera()
          }
        })
        // 软件变焦的视觉放大：硬件不支持时直接放大取景画面（中心锚点）
        .scale({
          x: this.systemZoom ? 1 : this.zoomRatio,
          y: this.systemZoom ? 1 : this.zoomRatio,
          centerX: '50%',
          centerY: '50%'
        })
      Column({ space: 16 }) {
        Text('扫描二维码')
          .fontSize(20)
          .fontWeight(FontWeight.Medium)
          .fontColor(Color.White)
        Text(this.zoomRatio > 1 ? `${this.status} ×${this.zoomRatio}` : this.status)
          .fontSize(14)
          .fontColor(Color.White)
        Button('取消')
          .onClick((): void => this.onClose())
      }
      .width('100%')
      .height('100%')
      .justifyContent(FlexAlign.SpaceBetween)
      .padding({ top: 48, bottom: 48 })
      .backgroundColor(Color.Transparent)
    }
    .width('100%')
    .height('100%')
    // 双指捏合缩放绑在整个弹层容器上：全屏任意位置可捏合，按钮点击不受影响
    .gesture(PinchGesture({ fingers: 2 })
      .onActionStart((event: GestureEvent): void => {
        this.gestureBaseZoom = this.zoomRatio
      })
      .onActionUpdate((event: GestureEvent): void => {
        this.applyZoom(event.scale)
      }))
  }
}
