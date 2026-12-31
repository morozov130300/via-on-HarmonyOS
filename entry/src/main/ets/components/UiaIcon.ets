import { SkinStore } from '../common/SkinStore'
import { skinNameForIcon } from '../common/SkinHelp'
import { image } from '@kit.ImageKit'
import { AppSettings } from '../common/Settings'
import { iconTintMatrix } from '../common/ColorHex'

@ComponentV2
export struct UiaIcon {
  @Param @Require icon: Resource
  @Param iconSize: number = 24
  @Param supersample: boolean = false
  @Param iconColor: ResourceColor = $r('app.color.icon')
  // 未指定时按内置资源查找皮肤名，空串禁用皮肤覆盖。
  @Param iconName: string | undefined = undefined
  // Grid 拖拽场景（如定制菜单宫格）内置的 Image 拖拽会抢走宿主 GridItem 的拖拽事件，
  // 需要在宫格内禁用（ faqs-arkui-1188），因此暴露开关，默认保持原行为
  @Param imageDraggable: boolean = true
  // 仅用于控件状态变化，方向图标按各自的资源绘制。
  @Param rotateDeg: number = 0
  @Local private settings: AppSettings = AppSettings.getInstance()

  // 矢量描边和皮肤位图共用按覆盖率着色的滤镜。
  // 通过本组件的 @Local 状态依赖主题代数，确保 V2 能观察颜色资源变化。
  @Computed
  get tintMatrix(): number[] {
    const epoch: number = this.settings.colorEpoch
    return iconTintMatrix(this.resolveColor(epoch))
  }

  @Param syncSkin: boolean = false
  @Local private skins: SkinStore = SkinStore.getInstance()
  @Local private bitmap: image.PixelMap | undefined = undefined
  private request: number = 0

  // SVG 直绘不支持插值。小图标按显示区域的两倍边长采样，着色和旋转复用同一张图。
  @Computed
  get imageSource(): Resource | image.PixelMap {
    if (this.bitmap !== undefined) {
      return this.bitmap
    }
    if (!this.supersample) {
      return this.icon
    }
    const ui = this.getUIContext()
    const context = ui.getHostContext()
    if (context === undefined) {
      return this.icon
    }
    const side = 2 * Math.max(1, Math.round(ui.vp2px(this.iconSize)))
    let source: image.ImageSource | undefined = undefined
    try {
      const bytes = context.resourceManager.getMediaContentSync(this.icon.id)
      source = image.createImageSource(bytes.buffer.slice(bytes.byteOffset, bytes.byteOffset + bytes.byteLength))
      return source.createPixelMapSync({ desiredSize: { width: side, height: side } })
    } catch {
      return this.icon
    } finally {
      source?.release()
    }
  }

  aboutToAppear(): void {
    this.resolveIcon()
  }

  aboutToDisappear(): void {
    this.request++
  }

  @Monitor('icon', 'iconName', 'syncSkin', 'skins.revision')
  private resolveIcon(): void {
    const request = ++this.request
    const revision = this.skins.revision
    const context = this.getUIContext().getHostContext()
    const name = this.iconName ?? skinNameForIcon(this.icon)
    const result = context === undefined || name === '' ? undefined : this.skins.icon(context, name, this.syncSkin)
    if (result instanceof Promise) {
      this.bitmap = undefined
      result.then((bitmap: image.PixelMap | undefined): void => {
        if (this.request === request && revision === this.skins.revision) {
          this.bitmap = bitmap
        }
      })
    } else {
      this.bitmap = result
    }
  }

  // epoch 仅作响应式依赖锚点：夜间切换 colorEpoch 自增 → @Computed 重算 →
  // resolveColor 重新按当前 colorMode 解析资源色（数值本身不参与计算）
  private resolveColor(epoch: number): number {
    if (epoch < 0) {
      return 0xFFFFFFFF;
    }
    const colorValue: ResourceColor = this.iconColor;
    if (typeof colorValue === 'number') {
      return colorValue > 0 && colorValue <= 0xFFFFFF ? colorValue | 0xFF000000 : colorValue;
    }
    if (typeof colorValue === 'string') {
      return UiaIcon.parseHexColor(colorValue as string);
    }
    try {
      const res: Resource = colorValue as Resource;
      // 官方 FAQ faqs-arkui-354：getColorSync 传完整 Resource 对象不会按深浅色
      // 限定词目录解析（夜间永远拿到 base 浅色 → 深面板黑图标），传 res.id 才会
      const context = this.getUIContext().getHostContext()
      if (context === undefined) {
        return 0xFFFFFFFF
      }
      return context.resourceManager.getColorSync(res.id);
    } catch (error) {
      return 0xFFFFFFFF;
    }
  }

  private static parseHexColor(hexStr: string): number {
    let hex: string = hexStr.startsWith('#') ? hexStr.substring(1) : hexStr;
    if (hex.length === 3) {
      const r3: number = parseInt(hex.substring(0, 1), 16) * 17;
      const g3: number = parseInt(hex.substring(1, 2), 16) * 17;
      const b3: number = parseInt(hex.substring(2, 3), 16) * 17;
      return (0xFF << 24) | (r3 << 16) | (g3 << 8) | b3;
    }
    if (hex.length === 6) {
      return (0xFF << 24) | parseInt(hex, 16);
    }
    if (hex.length === 8) {
      return parseInt(hex, 16);
    }
    return 0xFFFFFFFF;
  }

  build() {
    Image(this.imageSource)
      .width(this.iconSize)
      .height(this.iconSize)
      .syncLoad(this.bitmap !== undefined || this.supersample)
      .objectFit(ImageFit.Contain)
      .interpolation(this.supersample ? ImageInterpolation.Medium : ImageInterpolation.Low)
      // 让滤镜覆盖整个 SVG，包括没有描边的填充路径。
      .supportSvg2(true)
      .colorFilter(this.tintMatrix)
      .rotate({ angle: this.rotateDeg })
      .draggable(this.imageDraggable)
  }
}
