import { UiaIcon } from './UiaIcon'
import { AppIcon } from './AppIcon'
import { UiInsets } from '../common/Immersive'
import { AppSettings } from '../common/Settings'

// 设置页面各自持有标题栏，前后两页在交互转场中可以同时显示和移动。
export interface AppBarSlots {
  title: ResourceStr
  closeButton?: boolean
  colorMode?: ThemeColorMode
  rightText?: ResourceStr
  rightIcon?: Resource | null
  // 右侧动作图标的皮肤文件名（如 ic_add）；空串走默认资源
  rightIconName?: string
  rightText2?: ResourceStr
  rightIcon2?: Resource | null
  rightIcon2Name?: string
  // 各页面为右上动作键设置 contentDescription（如加号键=「添加脚本」）
  rightIconDesc?: Resource
  rightIcon2Desc?: Resource
  onBack?: () => void
  onRight?: (event: ClickEvent) => void
  onRight2?: () => void
  onTitle?: () => void
  // 深色标题栏：底色 #222222、文字与图标白色、无分割线
  dark?: boolean
}

// sys.symbol.* 是 SymbolGlyph 专用资源，Image（UiaIcon 内部）加载不出来 → 槽位空图不可见；
// 媒体资源交由 UiaIcon 处理主题色与皮肤覆盖。
function isSymbolResource(icon: Resource): boolean {
  const rec = icon as object as Record<string, Object>
  const bundle = rec['bundleName']
  if (typeof bundle === 'string' && bundle === 'sys') {
    return true
  }
  const id = rec['id']
  return typeof id === 'number' && id >= 125830000 && id < 126000000
}

@ObservedV2
export class AppBar {
  private static instance: AppBar | null = null
  @Trace visible: boolean = false
  @Trace title: ResourceStr = ''
  @Trace closeButton: boolean = false
  @Trace colorMode: ThemeColorMode = ThemeColorMode.SYSTEM
  @Trace rightText: ResourceStr = ''
  @Trace rightIcon: Resource | null = null
  @Trace rightIconName: string = ''
  @Trace rightText2: ResourceStr = ''
  @Trace rightIcon2: Resource | null = null
  @Trace rightIcon2Name: string = ''
  @Trace rightIconDesc: Resource | null = null
  @Trace rightIcon2Desc: Resource | null = null
  @Trace dark: boolean = false
  private owner: object | null = null
  private backAction: (() => void) | null = null
  private rightAction: ((event: ClickEvent) => void) | null = null
  private rightAction2: (() => void) | null = null
  private titleAction: (() => void) | null = null

  static getInstance(): AppBar {
    if (AppBar.instance === null) {
      AppBar.instance = new AppBar()
    }
    return AppBar.instance
  }

  // 页面在 onReady / onWillAppear 时调用：改写当前显示的标题栏内容（静态网关）
  static show(slots: AppBarSlots, owner: object): void {
    AppBar.getInstance().apply(slots, owner)
  }

  // 页面在 onWillDisappear 时调用：只有自己仍是当前标题栏持有者时才收起
  static maybeHide(owner: object): void {
    AppBar.getInstance().clear(owner)
  }

  apply(slots: AppBarSlots, owner?: object): void {
    this.owner = owner ?? null
    this.title = slots.title
    this.closeButton = slots.closeButton ?? false
    this.colorMode = slots.colorMode ?? ThemeColorMode.SYSTEM
    this.rightText = slots.rightText ?? ''
    this.rightIcon = slots.rightIcon ?? null
    this.rightIconName = slots.rightIconName ?? ''
    this.rightText2 = slots.rightText2 ?? ''
    this.rightIcon2 = slots.rightIcon2 ?? null
    this.rightIcon2Name = slots.rightIcon2Name ?? ''
    this.rightIconDesc = slots.rightIconDesc ?? null
    this.rightIcon2Desc = slots.rightIcon2Desc ?? null
    this.backAction = slots.onBack ?? null
    this.rightAction = slots.onRight ?? null
    this.rightAction2 = slots.onRight2 ?? null
    this.titleAction = slots.onTitle ?? null
    this.dark = slots.dark ?? false
    this.visible = true
    // 页面内标题栏参与转场时，根页面仍需要同步系统栏颜色，但不再绘制第二份标题栏。
    if (AppBar.instance !== null && AppBar.instance !== this) {
      AppBar.instance.closeButton = this.closeButton
      AppBar.instance.colorMode = this.colorMode
      AppBar.instance.dark = this.dark
    }
  }

  private clear(owner: object): void {
    if (this.owner !== owner) {
      return
    }
    this.owner = null
    this.closeButton = false
    this.colorMode = ThemeColorMode.SYSTEM
    this.backAction = null
    this.rightAction = null
    this.rightAction2 = null
    this.rightIconDesc = null
    this.rightIcon2Desc = null
    this.visible = false
  }

  fireBack(): void {
    if (this.backAction !== null) {
      this.backAction()
    }
  }

  fireRight(event: ClickEvent): void {
    this.rightAction?.(event)
  }

  fireRight2(): void {
    if (this.rightAction2 !== null) {
      this.rightAction2()
    }
  }

  fireTitle(): void {
    if (this.titleAction !== null) {
      this.titleAction()
    }
  }
}

// 页面内容顶部占位，高度与 AppBarHeader 一致，保证内容不被全局标题栏遮挡
@ComponentV2
export struct AppBarSpacer {
  private insets: UiInsets = UiInsets.getInstance()

  build() {
    Column()
      .width('100%')
      .height(54 + this.insets.top)
      .padding({ top: this.insets.top })
  }
}

// 页面内与全局标题栏共用相同的布局和事件分发。
// 对应 toolbar 容器：
// 高 54dp，底边 2px 分割线 #30808080；返回按钮宽 48dp（左右 padding 13dp），
// 标题 16sp 粗体左对齐（weight 24），Spacer weight 1，右侧动作依次排列：
// 图标动作宽 48dp，文字动作 14sp 全大写（左右 padding 13dp），四周 margin 1dp。
@ComponentV2
export struct AppBarHeader {
  @Param transparentBackground: boolean | undefined = undefined
  @Param bar: AppBar = AppBar.getInstance()
  private insets: UiInsets = UiInsets.getInstance()
  @Local dividerHeight: number = 1

  @Builder
  BarIcon(icon: Resource, size: number, fallbackColor: ResourceColor, iconName: string = '') {
    if (isSymbolResource(icon)) {
      AppIcon({ icon: icon, iconSize: size, iconColor: fallbackColor })
    } else {
      UiaIcon({ icon: icon, iconSize: size, iconColor: fallbackColor, iconName: iconName })
    }
  }

  aboutToAppear(): void {
    this.dividerHeight = this.getUIContext().px2vp(2)
  }

  // 右侧动作键描述（Resource → string；accessibilityText 重载不接受联合类型）
  private descText(desc: Resource | null): string {
    if (desc === null) {
      return ''
    }
    try {
      return this.getUIContext().getHostContext()!.resourceManager.getStringSync(desc.id)
    } catch (error) {
      return ''
    }
  }

  private iconColor(): ResourceColor {
    return this.bar.dark ? Color.White : $r('app.color.appbar_icon')
  }

  private fgColor(): ResourceColor {
    return this.bar.dark ? Color.White : $r('app.color.appbar_text')
  }

  build() {
    if (this.bar.visible) {
      Column() {
        Row() {
          Stack({ alignContent: Alignment.Center }) {
            UiaIcon({ icon: this.bar.closeButton ? $r('app.media.uia_skin_ic_close') : $r('app.media.uia_skin_ic_back2'),
              iconSize: 22, iconColor: this.iconColor(), iconName: this.bar.closeButton ? 'ic_close' : 'ic_back2' })
          }            .width(48)
            .height(52)
            .padding({ left: 13, right: 13 })
            .margin({ top: 1, bottom: 1 })
            .accessibilityText(this.bar.closeButton ? $r('app.string.close_btn') : $r('app.string.orig_o1'))
            .onClick(() => {
              this.bar.fireBack()
            })
          Text(this.bar.title)
            .fontSize('16fp')
            .fontWeight(FontWeight.Bold)
            .fontColor(this.fgColor())
            .maxLines(1)
            .textOverflow({ overflow: TextOverflow.Ellipsis })
            .layoutWeight(24)
            .onClick(() => {
              this.bar.fireTitle()
            })
          Blank()
            .layoutWeight(1)
          if (this.bar.rightIcon2 !== null) {
            Stack({ alignContent: Alignment.Center }) {
              this.BarIcon(this.bar.rightIcon2, 22, this.iconColor(), this.bar.rightIcon2Name)
            }
              .width(48)
              .height(52)
              .padding({ left: 13, right: 13 })
              .margin({ top: 1, bottom: 1 })
              .accessibilityText(this.descText(this.bar.rightIcon2Desc))
              .onClick(() => {
                this.bar.fireRight2()
              })
          } else if (this.bar.rightText2 !== '') {
            Text(this.bar.rightText2)
              .fontSize('14fp')
              .fontColor(this.fgColor())
              .maxLines(1)
              .constraintSize({ maxWidth: this.bar.closeButton ? '34%' : '100%' })
              .textOverflow({ overflow: TextOverflow.Ellipsis })
              .textCase(this.bar.closeButton ? TextCase.Normal : TextCase.UpperCase)
              .height(52)
              .padding({ left: 13, right: 13 })
              .margin({ top: 1, bottom: 1 })
              .alignSelf(ItemAlign.Center)
              .onClick(() => {
                this.bar.fireRight2()
              })
          }
          if (this.bar.rightIcon !== null) {
            Stack({ alignContent: Alignment.Center }) {
              this.BarIcon(this.bar.rightIcon, 22, this.iconColor(), this.bar.rightIconName)
            }
              .width(48)
              .height(52)
              .padding({ left: 13, right: 13 })
              .margin({ top: 1, bottom: 1 })
              .accessibilityText(this.descText(this.bar.rightIconDesc))
              .onClick((event: ClickEvent) => {
                this.bar.fireRight(event)
              })
          } else if (this.bar.rightText !== '') {
            Text(this.bar.rightText)
              .fontSize('14fp')
              .fontColor(this.fgColor())
              .maxLines(1)
              .textCase(TextCase.UpperCase)
              .height(52)
              .padding({ left: 13, right: 13 })
              .margin({ top: 1, bottom: 1 })
              .alignSelf(ItemAlign.Center)
              .onClick((event: ClickEvent) => {
                this.bar.fireRight(event)
              })
          }
        }
        .width('100%')
        .height(54)
        Divider()
          .vertical(false)
          .strokeWidth(this.dividerHeight)
          .color(this.bar.dark ? Color.Transparent : $r('app.color.appbar_divider'))
      }
      .width('100%')
      .padding({ top: this.insets.top })
      .backgroundColor(this.bar.dark ? '#222222'
        : ((this.transparentBackground ?? AppSettings.getInstance().isShowSettingsBackground())
          ? Color.Transparent : $r('app.color.page_bg')))
    }
  }
}
