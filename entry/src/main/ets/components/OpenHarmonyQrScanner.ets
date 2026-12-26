import camera from '@ohos.multimedia.camera'
import image from '@ohos.multimedia.image'
import { abilityAccessCtrl, common, Permissions } from '@kit.AbilityKit'
import { BusinessError } from '@kit.BasicServicesKit'
import taskpool from '@ohos.taskpool'
import { photoAccessHelper } from '@kit.MediaLibraryKit'
import { decodeImageFile } from '../common/QrImageDecoder'
import { decodeQrYuv } from '../common/QrZxingCodec'
import { UiaIcon } from './UiaIcon'

// OpenHarmony 设备专用扫码器（无 ScanKit 时兜底）：
// Camera Kit 预览流经 ImageReceiver 直取 Y 平面 → 紧凑灰度缓冲 → 内置纯 ArkTS 解码核。
//
// 解码核为纯 ArkTS 实现（无 native so）。相机预览的 Y 平面本身
// 就是灰度图，RGBLuminanceSource 单通道构造器直接吃它，省掉 Y→RGBA 的 4 倍内存与转换。
//
// 解码在 taskpool 里跑：HybridBinarizer + 检测是纯计算，放主线程会卡住取景与手势。
// 只扫二维码。

// 中心裁切区域（软件变焦用）
interface ScanRegion {
  left: number
  top: number
  width: number
  height: number
}

interface CopyResult {
  pixels: Uint8ClampedArray
  width: number
  height: number
}

const DECODE_INTERVAL_MS: number = 180
const RECEIVER_CAPACITY: number = 3

@ComponentV2
export struct OpenHarmonyQrScanner {
  @Param @Require context: common.UIAbilityContext
  @Event onResult: (value: string) => void = (_value: string): void => {}
  @Event onClose: () => void = (): void => {}

  @Local private surfaceId: string = ''
  @Local private status: string = '正在准备相机'
  @Local private zoomRatio: number = 1
  @Local private torchEnabled: boolean = false
  @Local private galleryBusy: boolean = false
  @Local private scanSquareSide: number = 0
  private xController: XComponentController = new XComponentController()
  private imageReceiver: image.ImageReceiver | undefined = undefined
  private cameraInput: camera.CameraInput | undefined = undefined
  private previewOutput: camera.PreviewOutput | undefined = undefined
  private frameOutput: camera.PreviewOutput | undefined = undefined
  private session: camera.PhotoSession | undefined = undefined
  private cameraManager: camera.CameraManager | undefined = undefined
  private stopped: boolean = false
  private cameraStarting: boolean = false
  private reading: boolean = false
  private lastDecodeAt: number = 0
  private previewBytesPerPixel: number = 1
  private permissionGranted: boolean = false
  private zoomRange: number[] = [1, 1]
  private systemZoom: boolean = false
  private gestureBaseZoom: number = 1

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
      this.cameraManager = manager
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
      const capabilities = manager.getSupportedOutputCapability(selected, camera.SceneMode.NORMAL_PHOTO)
      if (capabilities.previewProfiles.length === 0) {
        this.status = '摄像头不支持扫码预览'
        return
      }
      const preview = this.pickPreviewProfile(capabilities.previewProfiles)
      if (preview.format === camera.CameraFormat.CAMERA_FORMAT_RGBA_8888) {
        this.previewBytesPerPixel = 4
      } else if (preview.format === camera.CameraFormat.CAMERA_FORMAT_YUV_420_SP) {
        this.previewBytesPerPixel = 1
      } else {
        this.status = `不支持的相机预览格式 (${preview.format})`
        return
      }
      stage = '创建取帧接收器'
      this.imageReceiver = image.createImageReceiver({
        size: { width: preview.size.width, height: preview.size.height },
        capacity: RECEIVER_CAPACITY
      })
      if (this.imageReceiver === undefined) {
        throw new Error('Failed to create image receiver')
      }
      this.imageReceiver.on('imageArrival', (): void => {
        this.onFrameArrival()
      })
      stage = '创建摄像头输入'
      this.cameraInput = manager.createCameraInput(selected)
      stage = '创建预览输出'
      this.previewOutput = manager.createPreviewOutput(preview, this.surfaceId)
      this.xController.setXComponentSurfaceRect({
        surfaceWidth: preview.size.width,
        surfaceHeight: preview.size.height
      })
      stage = '创建取帧输出'
      const receiverSurfaceId = await this.imageReceiver.getReceivingSurfaceId()
      this.frameOutput = manager.createPreviewOutput(preview, receiverSurfaceId)
      stage = '打开摄像头'
      await this.cameraInput.open()
      stage = '创建相机会话'
      this.session = manager.createSession<camera.PhotoSession>(camera.SceneMode.NORMAL_PHOTO)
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

  // Prefer a QR-capable YUV/RGBA stream near 1280x720 while avoiding excessive frame cost.
  private pickPreviewProfile(profiles: camera.Profile[]): camera.Profile {
    let candidates: camera.Profile[] = []
    for (let i = 0; i < profiles.length; i++) {
      const format = profiles[i].format
      if (format === camera.CameraFormat.CAMERA_FORMAT_YUV_420_SP ||
        format === camera.CameraFormat.CAMERA_FORMAT_RGBA_8888) {
        candidates.push(profiles[i])
      }
    }
    if (candidates.length === 0) {
      throw new Error('No supported YUV or RGBA preview profile')
    }
    let best = candidates[0]
    let bestGap = Number.MAX_VALUE
    for (let i = 0; i < candidates.length; i++) {
      const w = candidates[i].size.width
      const h = candidates[i].size.height
      const gap = Math.abs(w * 9 - h * 16) * 4 + Math.abs(w - 1280)
      if (gap < bestGap) {
        bestGap = gap
        best = candidates[i]
      }
    }
    return best
  }

  // 双指捏合缩放：硬件变焦优先；不支持时软件变焦（视觉放大 + 解码 ROI 裁剪）
  private toggleTorch(): void {
    if (this.session === undefined || this.stopped) {
      return
    }
    try {
      const nextMode = this.torchEnabled ? camera.TorchMode.OFF : camera.TorchMode.ON
      if (!this.cameraManager?.isTorchModeSupported(nextMode)) {
        this.status = '设备不支持补光'
        return
      }
      this.cameraManager?.setTorchMode(nextMode)
      this.torchEnabled = !this.torchEnabled
    } catch (error) {
      const businessError = error as BusinessError
      console.error(`OH scan torch failed: ${businessError.code} ${businessError.message ?? ''}`)
      this.status = '补光开启失败'
    }
  }

  private async pickGalleryImage(): Promise<void> {
    if (this.galleryBusy || this.stopped) {
      return
    }
    this.galleryBusy = true
    try {
      const photoPicker = new photoAccessHelper.PhotoViewPicker()
      const options = new photoAccessHelper.PhotoSelectOptions()
      options.MIMEType = photoAccessHelper.PhotoViewMIMETypes.IMAGE_TYPE
      options.maxSelectNumber = 1
      const result = await photoPicker.select(options)
      if (result.photoUris.length === 0 || this.stopped) {
        return
      }
      this.status = '正在识别图片'
      const text = await decodeImageFile(result.photoUris[0])
      if (this.stopped) {
        return
      }
      if (text.trim() !== '') {
        this.stopCamera()
        this.onResult(text)
      } else {
        this.status = '图片中未识别到二维码'
      }
    } catch (error) {
      const businessError = error as BusinessError
      console.error(`OH scan gallery failed: ${businessError.code ?? 'unknown'} ${businessError.message ?? String(error)}`)
      this.status = '图库图片读取失败'
    } finally {
      this.galleryBusy = false
    }
  }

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

  // 软件变焦：只裁中心区域投给解码器，省掉每帧一次全图二值化
  private centerRegion(width: number, height: number): ScanRegion {
    const cw = Math.floor(width / this.zoomRatio)
    const ch = Math.floor(height / this.zoomRatio)
    const region: ScanRegion = {
      left: Math.floor((width - cw) / 2),
      top: Math.floor((height - ch) / 2),
      width: cw,
      height: ch
    }
    return region
  }

  private copyLuminance(source: Uint8ClampedArray, width: number, height: number, stride: number,
    region: ScanRegion | undefined, bytesPerPixel: number): CopyResult {
    if (width <= 0 || height <= 0 || stride < width * bytesPerPixel ||
      source.length < (height - 1) * stride + width * bytesPerPixel) {
      throw new Error(`Invalid camera frame buffer: ${width}x${height} stride=${stride} bytes=${source.length}`)
    }
    const cropWidth = region === undefined ? width : region.width
    const cropHeight = region === undefined ? height : region.height
    const left = region === undefined ? 0 : region.left
    const top = region === undefined ? 0 : region.top
    if (left < 0 || top < 0 || cropWidth <= 0 || cropHeight <= 0 ||
      left + cropWidth > width || top + cropHeight > height) {
      throw new Error('Invalid camera scan region')
    }
    const pixels = new Uint8ClampedArray(cropWidth * cropHeight)
    for (let row = 0; row < cropHeight; row++) {
      const offset = (top + row) * stride + left * bytesPerPixel
      if (bytesPerPixel === 1) {
        pixels.set(source.subarray(offset, offset + cropWidth), row * cropWidth)
      } else {
        for (let column = 0; column < cropWidth; column++) {
          const pixel = offset + column * 4
          pixels[row * cropWidth + column] = (source[pixel] + 2 * source[pixel + 1] + source[pixel + 2]) >>> 2
        }
      }
    }
    return { pixels: pixels, width: cropWidth, height: cropHeight }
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

  // 帧到达即读最新帧投递 taskpool 解码；reading 防重入，节流控制解码频率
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
    try {
      captured = await this.imageReceiver.readLatestImage()
      if (captured === undefined) {
        return
      }
      const now = Date.now()
      if (now - this.lastDecodeAt < DECODE_INTERVAL_MS) {
        return
      }
      this.lastDecodeAt = now
      if (this.stopped || captured === undefined) {
        return
      }
      const component = await captured.getComponent(image.ComponentType.JPEG)
      const width = captured.size.width
      const height = captured.size.height
      const bytesPerPixel = this.previewBytesPerPixel
      const stride = component.rowStride > 0 ? component.rowStride : width * bytesPerPixel
      const source = new Uint8ClampedArray(component.byteBuffer)
      const region: ScanRegion | undefined = !this.systemZoom && this.zoomRatio > 1
        ? this.centerRegion(width, height) : undefined
      const frame = this.copyLuminance(source, width, height, stride, region, bytesPerPixel)
      await captured.release()
      captured = undefined
      if (this.stopped) {
        return
      }
      const startedAt = Date.now()
      const text = await this.decodeLuminance(frame)
      console.info(`OH scan decode ${Date.now() - startedAt}ms plane=${width}x${height} ` +
        `format=${bytesPerPixel === 1 ? 'YUV' : 'RGBA'} roi=${region === undefined ? 'full' : 'center'} ` +
        `hit=${text !== ''}`)
      if (!this.stopped && text !== '') {
        this.stopCamera()
        this.onResult(text)
      }
    } catch (error) {
      const businessError = error as BusinessError
      console.error(`OH scan frame failed: ${businessError.code ?? 'unknown'} ${businessError.message ?? String(error)}`)
    } finally {
      if (captured !== undefined) {
        try {
          await captured.release()
        } catch (_error) {
        }
      }
      this.reading = false
    }
  }

  // taskpool 解码：纯 ArkTS 检测 + 二值化，扔到并发线程，主线程只管取景与手势
  private async decodeLuminance(frame: CopyResult): Promise<string> {
    try {
      const task = new taskpool.Task(decodeQrYuv, frame.pixels, frame.width, frame.height, frame.width)
      task.setTransferList([frame.pixels.buffer])
      const text = await taskpool.execute(task) as string
      return text === undefined || text === null ? '' : text
    } catch (error) {
      console.error(`OH scan decode failed: ${String(error)}`)
      return ''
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
    this.cameraManager = undefined
    this.torchEnabled = false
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
          this.xController.setXComponentSurfaceRect({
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
      Column() {
        Row() {
          Button() {
            UiaIcon({ icon: $r('app.media.uia_skin_ic_close'), iconName: 'ic_close', iconSize: 34, iconColor: Color.White })
          }
            .accessibilityText('关闭')
            .padding(0)
            .backgroundColor('#33201810')
            .width(56)
            .height(56)
            .borderRadius(28)
            .onClick((): void => this.onClose())
          Blank()
            .layoutWeight(1)
        }
        .width('100%')
        .padding({ left: 24, right: 24, top: 52 })

        Text('扫描二维码/条形码')
          .fontSize(22)
          .fontColor(Color.White)
          .margin({ top: 24 })

        Column() {
          Stack() {
            Column() {}
              .width('100%')
              .height('100%')
              .border({ width: 2, color: Color.White })
            Row() {
              Text('┏')
                .fontSize(32)
                .fontColor(Color.White)
              Blank()
                .layoutWeight(1)
              Text('┓')
                .fontSize(32)
                .fontColor(Color.White)
            }
            .width('100%')
            .height('100%')
            .justifyContent(FlexAlign.SpaceBetween)
            Row() {
              Text('┗')
                .fontSize(32)
                .fontColor(Color.White)
              Blank()
                .layoutWeight(1)
              Text('┛')
                .fontSize(32)
                .fontColor(Color.White)
            }
            .width('100%')
            .height('100%')
            .justifyContent(FlexAlign.SpaceBetween)
            Text(this.zoomRatio > 1 ? `${this.status} ×${this.zoomRatio}` : this.status)
              .fontSize(14)
              .fontColor(Color.White)
              .align(Alignment.Bottom)
              .margin({ bottom: 12 })
          }
          .width(this.scanSquareSide > 0 ? this.scanSquareSide : '75%')
          .height(this.scanSquareSide > 0 ? this.scanSquareSide : '75%')
        }
        .width('100%')
        .layoutWeight(1)
        .justifyContent(FlexAlign.Center)

        Column({ space: 10 }) {
          Button() {
            UiaIcon({ icon: $r('app.media.uia_skin_ic_torch'), iconName: 'ic_torch', iconSize: 28, iconColor: Color.White })
          }
            .accessibilityText(this.torchEnabled ? '关闭手电筒' : '打开手电筒')
            .padding(0)
            .backgroundColor('#33201810')
            .width(54)
            .height(54)
            .onClick((): void => this.toggleTorch())
          Text(this.torchEnabled ? '轻触关闭' : '轻触照亮')
            .fontSize(15)
            .fontColor(Color.White)
        }
        .alignItems(HorizontalAlign.Center)
        .margin({ bottom: 112 })

        Column({ space: 8 }) {
          Button() {
            UiaIcon({ icon: $r('app.media.uia_skin_ic_image'), iconName: 'ic_image', iconSize: 32, iconColor: Color.White })
          }
            .accessibilityText('图库')
            .padding(0)
            .backgroundColor('#33201810')
            .width(76)
            .height(76)
            .borderRadius(38)
            .enabled(!this.galleryBusy)
            .onClick((): void => {
              this.pickGalleryImage()
            })
          Text(this.galleryBusy ? '识别中' : '图库')
            .fontSize(16)
            .fontColor(Color.White)
        }
        .alignItems(HorizontalAlign.Center)
        .margin({ bottom: 36 })
      }
      .width('100%')
      .height('100%')
      .backgroundColor(Color.Transparent)
    }
    .width('100%')
    .height('100%')
    .onAreaChange((_old: Area, area: Area): void => {
      const side = Math.min(Number(area.width), Number(area.height)) * 0.75
      if (side > 0 && Math.abs(side - this.scanSquareSide) > 1) {
        this.scanSquareSide = side
      }
    })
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
