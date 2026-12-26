import { SkinStore } from '../common/SkinStore'
import { image } from '@kit.ImageKit'
import { AppSettings } from '../common/Settings'

@ComponentV2
export struct UiaIcon {
  @Param @Require icon: Resource
  @Param iconSize: number = 24
  @Param iconColor: ResourceColor = $r('app.color.fg')
  // 皮肤图标名（如 ic_menu_night）。非空且当前皮肤目录存在 <name>.png
  // 时用皮肤位图替换默认资源（96x96 BitmapDrawable），空串走默认资源
  @Param iconName: string = ''
  // Grid 拖拽场景（如定制菜单宫格）内置的 Image 拖拽会抢走宿主 GridItem 的拖拽事件，
  // 需要在宫格内禁用（ faqs-arkui-1188），因此暴露开关，默认保持原行为
  @Param imageDraggable: boolean = true
  // 仅用于控件状态变化，方向图标按各自的资源绘制。
  @Param rotateDeg: number = 0
  @Local private settings: AppSettings = AppSettings.getInstance()

  // 等价 PorterDuff.SRC_IN 着色：图标本体是纯黑 alpha 蒙版 PNG（uia_ic_*/uia_menu_*），
  // RGB 整体替换为目标色、alpha 保留原图（与已验证可用的小组件卡片同口径 0~1 归一化）。
  // 旧写法把目标色塞进「alpha 系数列」（R' = r*A），r/g/b 又没归一化到 0~1，
  // 结果通道值被钳到 255 → 所有图标恒为白色，浅色底上直接看不见（真机实测）。
  // fillColor 仅对 SVG 图源生效（覆盖其内部填充色；对 PNG/位图无效）：
  // SVG 图标不吃 colorFilter 矩阵，必须靠 fillColor 同步染成 iconColor，
  // 否则 SVG 图标保持自身颜色、与 colorFilter 染色的 PNG 蒙版图标不同色。
  // 通过本组件的 @Local 状态依赖主题代数，确保 V2 能观察颜色资源变化。
  @Computed
  get tintMatrix(): number[] {
    const epoch: number = this.settings.colorEpoch
    const c: number = this.resolveColor(epoch)
    const r: number = ((c >>> 16) & 0xFF) / 255;
    const g: number = ((c >>> 8) & 0xFF) / 255;
    const b: number = (c & 0xFF) / 255;
    return [0, 0, 0, 0, r,
      0, 0, 0, 0, g,
      0, 0, 0, 0, b,
      0, 0, 0, 1, 0];
  }

  @Param syncSkin: boolean = false
  @Local private skins: SkinStore = SkinStore.getInstance()
  @Local private bitmap: image.PixelMap | undefined = undefined
  private request: number = 0

  aboutToAppear(): void {
    this.resolveIcon()
  }

  aboutToDisappear(): void {
    this.request++
  }

  @Monitor('iconName', 'syncSkin', 'skins.revision')
  private resolveIcon(): void {
    const request = ++this.request
    const revision = this.skins.revision
    const context = this.getUIContext().getHostContext()
    const result = context === undefined || this.iconName === '' ? undefined :
      this.skins.icon(context, this.iconName, this.syncSkin)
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
      return colorValue as number;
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
    Image(this.bitmap ?? this.icon)
      .width(this.iconSize)
      .height(this.iconSize)
      .syncLoad(this.bitmap !== undefined)
      .objectFit(ImageFit.Contain)
      .fillColor(this.iconColor)
      .colorFilter(this.tintMatrix)
      .rotate({ angle: this.rotateDeg })
      .draggable(this.imageDraggable)
  }
}
