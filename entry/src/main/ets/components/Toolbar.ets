import { TabItem } from '../common/Types'
import { TabStore } from '../common/TabStore'
import { AppSettings } from '../common/Settings'
import { AddressBar } from './AddressBar'
import { UiaIcon } from './UiaIcon'
import { common } from '@kit.AbilityKit'
import { emitter } from '@kit.BasicServicesKit'
import { toolbarBackgroundColor, homeWallpaperThrough } from '../common/ChromeColors'
import { BEZIER_0202_CURVE } from '../common/Transitions'

// 标签栈回弹事件的触发点：进隐身与标签事件（且标签数>1）两处。
// 退出隐身不触发，禁止在此路径调用。
// 事件 ID 必须与 FavIcons.HOME_FAVICON_UPDATED_EVENT_ID(30002) 错开：
// emitter 是全局总线，ID 撞车会让 favicon 更新误触发标签回弹（图标上跳）。
export const TAB_BOUNCE_EVENT_ID: number = 30001

// re-export 保持 Index 等既有 import 路径不变
export { toolbarBackgroundColor } from '../common/ChromeColors'

const BAR_HEIGHT: number = 48
// 13dp 内边距 → 22dp 图标本体
const ICON_SIZE: number = 22

@ComponentV2
export struct Toolbar {
  @Param @Require tab: TabItem
  // 地址栏内嵌进工具栏首槽（应用布局 1/2），否则独立成行（布局 0/3）
  @Param embedAddress: boolean = false
  @Event onOpenSearch: () => void = () => {}
  @Event onOpenBookmarks: () => void = () => {}
  // 打开书签快捷选择对话框（工具栏动作 30）
  @Event onBookmarkDialog: () => void = () => {}
  @Event onOpenHistory: () => void = () => {}
  @Event onSiteInfoLong: () => void = () => {}
  @Event onBack: () => void = () => {}
  @Event onForward: () => void = () => {}
  @Event onHome: () => void = () => {}
  @Event onTabs: () => void = () => {}
  @Event onMenu: () => void = () => {}
  @Event onTryCloseTabPanel: () => boolean = () => false
  @Event onAddressTap: () => void = () => {}
  @Event onOpenMedia: (urls: string[]) => void = (urls: string[]) => {
  }
  // 工具栏动作中需要页面级能力的项，由 Index 统一分发
  @Event onCommand: (cmd: string) => void = (cmd: string) => {
  }
  private tabStore: TabStore = TabStore.getInstance()
  private settings: AppSettings = AppSettings.getInstance()
  @Local swipeOffset: number = 0
  // 横滑预览方向（0 无 / -1 上一标签 / +1 下一标签），预览时标签图标 alpha 0.15
  @Local swipePreviewCur: number = -1
  private swipeDir: number = 0
  // 拖拽距离 84dp，比例 |位移| > 0.8 触发
  private swipeDistance: number = 84
  @Local barWidth: number = 0
  // 标签栈 translationY 回弹（0 → -0.3*height → 0，280ms，0.2/0.2/0.8/0.8）
  @Local tabBounceY: number = 0

  private toolbarBg(): ResourceColor {
    // 主页有背景图时工具栏背景全透明，壁纸透出
    if (homeWallpaperThrough(this.tab, this.settings)) {
      return Color.Transparent
    }
    return toolbarBackgroundColor(this.tab, this.settings)
  }

  // 工具栏图标/标签数着色三分支：
  //   夜间(zD) → color u = #9F9F9F
  //   非夜间且工具栏背景偏亮（y.C 亮度>=192）→ color t = #232323
  //   其余（非夜间暗背景）→ 白色
  // @Computed 保证图标 Text 同一次取值——普通方法在 build 中各元素独立求值，
  // colorMode 这类非状态量变化时 Text 不会重算（曾出现图标白/数字仍 #232323 的分裂）。
  @Computed
  get toolbarAccent(): ResourceColor {
    const epoch: number = this.settings.colorEpoch
    if (epoch < 0) {
      return '#FFFFFF'
    }
    if (this.settings.isNightActive()) {
      return '#9F9F9F'
    }
    const bg = this.toolbarBg()
    let hex = ''
    if (typeof bg === 'string') {
      hex = bg
    } else if (typeof bg === 'object' && (bg as Resource).id !== undefined) {
      // Resource 色（home_bg）：按应用当前 colorMode 实际解析值判亮度。
      // 夜间分支只拦 isNightActive()（nightMode2 1/3）；「夜间关 + 系统深色」时
      // 应用 colorMode 仍跟随系统为深色，home_bg 解析为 #1C1B1D——
      // 若像旧实现硬编码 #FFFFFF 判亮，会算出 #232323 深图标叠深底 → 按钮全部隐形。
      hex = this.resolveResourceHex(bg as Resource)
    }
    hex = hex.replace('#', '')
    if (hex.length === 8) {
      hex = hex.substring(2)
    }
    if (hex.length === 6) {
      const r = parseInt(hex.substring(0, 2), 16)
      const g = parseInt(hex.substring(2, 4), 16)
      const b = parseInt(hex.substring(4, 6), 16)
      if (r * 0.299 + g * 0.587 + b * 0.114 >= 192) {
        return '#232323'
      }
    }
    return '#FFFFFF'
  }

  // 解析 Resource 颜色在**当前应用 colorMode** 下的实际 #RRGGBB（ChromeColors 同口径）
  private resolveResourceHex(res: Resource): string {
    try {
      const ctx = this.getUIContext().getHostContext() as common.UIAbilityContext
      // FAQ faqs-arkui-354：传完整 Resource 不按深浅色限定词解析，传 res.id 才会
      const argb = ctx.resourceManager.getColorSync(res.id)
      const r = (argb >> 16) & 0xFF
      const g = (argb >> 8) & 0xFF
      const b = argb & 0xFF
      const to2 = (v: number): string => v.toString(16).padStart(2, '0')
      return `#${to2(r)}${to2(g)}${to2(b)}`
    } catch (error) {
      return '#FFFFFF'
    }
  }

  // 按宽度决定返回/前进是否显示及地址槽权重
  private wideBar(): boolean {
    if (!this.embedAddress) {
      return true
    }
    const w = this.barWidth
    if (w <= 0) {
      return false
    }
    const col = w < 420 ? w / 7 : w > 900 ? 72 : 60
    return w / (col <= 0 ? 6 : col) > 8
  }

  private addressWeight(): number {
    const w = this.barWidth
    if (w <= 0) {
      return 4
    }
    const col = w < 420 ? w / 7 : w > 900 ? 72 : 60
    const cols = w / (col <= 0 ? 6 : col)
    return Math.max(Math.round(cols - 3 - (cols > 8 ? 2 : 0)), 1)
  }

  private tabCountText(): string {
    const count = this.tabStore.tabs.length
    return count <= 99 ? String(count) : ':)'
  }

  // 无障碍播报：普通态播报标签总数（「N 个标签页」单元串）；
  // 鸿蒙用「N 个标签页」单元串等价）；横滑预览态播报 vr「第 %1$d 个标签，共 %2$d 个」。
  private tabAccessibilityText(): string {
    const total = this.tabStore.tabs.length
    if (this.swipePreviewCur >= 0) {
      try {
        return this.getUIContext().getHostContext()!.resourceManager
          .getStringSync($r('app.string.orig_vr', this.swipePreviewCur, total).id)
      } catch (error) {
        return `${this.swipePreviewCur}/${total}`
      }
    }
    let unit: string = ''
    try {
      unit = this.getUIContext().getHostContext()!.resourceManager
        .getStringSync($r('app.string.tab_count_unit').id)
    } catch (error) {
      unit = ''
    }
    if (total > 99) {
      return String(total)
    }
    return `${total} ${unit}`
  }

  // 标签栈 translationY 关键帧动画：0 → -0.3*height → 0，
  //   总时长 280ms + PathInterpolator(0.2,0.2,0.8,0.8)。
  // 关键帧 0 / 0.5 / 1 即两段 140ms。只动标签栈，不动整条工具栏。
  // 触发点仅两处：进隐身、标签事件且标签数>1。
  playTabBounce(): void {
    const amplitude: number = BAR_HEIGHT * 0.3
    const frames: KeyframeState[] = [
      {
        duration: 140,
        curve: BEZIER_0202_CURVE,
        event: (): void => {
          this.tabBounceY = -amplitude
        }
      },
      {
        duration: 140,
        curve: BEZIER_0202_CURVE,
        event: (): void => {
          this.tabBounceY = 0
        }
      }
    ]
    this.getUIContext().keyframeAnimateTo({ delay: 0, iterations: 1 }, frames)
  }

  aboutToAppear(): void {
    emitter.on({ eventId: TAB_BOUNCE_EVENT_ID }, this.onTabBounce)
  }

  aboutToDisappear(): void {
    emitter.off(TAB_BOUNCE_EVENT_ID, this.onTabBounce)
  }

  // emitter.off 必须带回调引用，否则会摘掉同事件 ID 的全部监听
  private onTabBounce = (): void => {
    this.playTabBounce()
  }

  // 预览态：cur>=0 时标签数显示 "%d/%d" 且标签图标 alpha 0.15；cur<0 恢复
  private swipePreviewText(): string {
    if (this.swipePreviewCur >= 0) {
      return `${this.swipePreviewCur}/${this.tabStore.tabs.length}`
    }
    return this.tabCountText()
  }

  // 横滑预览：|比例|>0.8 时按方向动作键映射（10→-1，11→+1），
  // 预览序号 = 当前+1+delta（越下界取 total，越上界保持 1）
  private updateSwipePreview(fraction: number): void {
    let action: number = 0
    if (Math.abs(fraction) > 0.8) {
      action = fraction > 0 ? this.settings.gesturetoolbarleft : this.settings.gesturetoolbarright
    }
    if (action === this.swipeDir) {
      return
    }
    this.swipeDir = action
    if (action !== 10 && action !== 11) {
      this.swipePreviewCur = -1
      return
    }
    const total: number = this.tabStore.tabs.length
    const delta: number = action === 10 ? -1 : 1
    const target: number = this.tabStore.currentIndex + 1 + delta
    if (target <= 0) {
      this.swipePreviewCur = total
    } else if (target <= total) {
      this.swipePreviewCur = target
    } else {
      this.swipePreviewCur = 1
    }
  }

  // 长按动作全集：
  // 0=无 1=刷新 2=回顶部 3=到底部 4=输入网址 5=新建标签 6=添加书签 7=书签 8=历史
  // 9=关闭标签 10=上一标签 11=下一标签 12=网页后退 13=网页前进 14=页内查找 15=翻译
  // 16=关闭所有 17=上翻页 18=下翻页 19=保存网页 20=源码 23=标签面板 24=朗读
  // 25=阅读模式 26=设置 27=复制标签页 28=下载 29=AI 30=书签对话框
  private longPressAction(key: number): void {
    switch (key) {
      case 1:
        try {
          this.tab.controller.refresh()
        } catch (error) {
          console.error('long press refresh failed')
        }
        break
      case 2:
      case 3:
        try {
          const pos = key === 2 ? '0' : 'document.body.scrollHeight'
          this.tab.controller.runJavaScript(`window.scrollTo(0, ${pos})`)
        } catch (error) {
          console.error('long press scroll failed')
        }
        break
      case 4:
        this.onOpenSearch()
        break
      case 5:
        this.tabStore.newTab(this.tabStore.sessionIncognito)
        break
      case 6:
        this.onCommand('addBookmark')
        break
      case 7:
        // 动作 7 = 打开**书签管理页**（不是对话框）；动作 8 = 历史页。
        // 动作文案：case7 =「打开书签」、case8 =「历史」。
        this.onOpenBookmarks()
        break
      case 30:
        // 动作 30 = 书签**快捷选择对话框**（文案「打开书签对话框」），
        // 点书签后在当前标签打开。
        // 不是跳书签管理页，也不是「添加书签」。
        this.onBookmarkDialog()
        break
      case 8:
        this.onOpenHistory()
        break
      case 9:
        this.tabStore.closeTab(this.tabStore.currentIndex)
        break
      case 10:
        this.tabStore.stepTab(-1)
        break
      case 11:
        this.tabStore.stepTab(1)
        break
      case 12:
        this.onBack()
        break
      case 13:
        this.onForward()
        break
      case 14:
        this.onCommand('find')
        break
      case 15:
        this.onCommand('translate')
        break
      case 16:
        this.tabStore.closeAll()
        break
      case 17:
      case 18:
        try {
          const dir = key === 17 ? '-' : ''
          this.tab.controller.runJavaScript(`window.scrollBy(0, ${dir}window.innerHeight)`)
        } catch (error) {
          console.error('long press page scroll failed')
        }
        break
      case 19:
        this.onCommand('savePage')
        break
      case 20:
        this.onCommand('viewSource')
        break
      case 23:
        this.onTabs()
        break
      case 24:
        this.onCommand('tts')
        break
      case 25:
        this.onCommand('reader')
        break
      case 26:
        this.onCommand('settings')
        break
      case 27:
        this.tabStore.duplicateTab(this.tabStore.currentIndex)
        break
      case 28:
        this.onCommand('downloads')
        break
      case 29:
        this.onCommand('ai')
        break
      default:
        break
    }
  }

  private keyOf(button: string): number {
    if (button === 'back') {
      return this.settings.keyback
    }
    if (button === 'forward') {
      return this.settings.keyforward
    }
    if (button === 'home') {
      return this.settings.keyhome
    }
    if (button === 'tabs') {
      return this.settings.keytab
    }
    return this.settings.keymenu
  }

  build() {
    Row() {
      if (this.embedAddress) {
        Row() {
          AddressBar({
            tab: this.tab,
            // 布局 1/2 的嵌入式地址栏带 4dp 内缩的圆角底（非透明）
            style: 'card',
            onAddressTap: () => {
              this.onAddressTap()
            },
            onOpenMedia: (urls: string[]) => {
              this.onOpenMedia(urls)
            },
            onReader: () => {
              this.onCommand('reader')
            }
          })
        }
        .layoutWeight(this.addressWeight())
        .height('100%')
        // 地址槽左 12dp / 右 0
        .padding({ left: 12, right: 0 })
      }
      if (this.showNavButtons('back')) {
        // 不可后退时按钮仍可点，由后退逻辑决定后退或关闭当前标签。
        this.ToolButton('back', $r('app.media.uia_ic_back'), true, () => {
          this.onBack()
        }, 0, 'ic_back')
      }
      if (this.showNavButtons('forward')) {
        // 前进图标 = 返回图标旋转 180°。
        // 可前进则前进，否则重开最近关闭的标签，同样恒可点。
        this.ToolButton('forward', $r('app.media.uia_ic_back'), true, () => {
          this.onForward()
        }, 180, 'ic_forward')
      }
      if (!this.hidden('home')) {
        this.ToolButton('home', $r('app.media.uia_ic_home'), true, () => {
          this.onHome()
        }, 0, 'ic_home')
      }
      if (!this.hidden('tabs')) {
        // 栈叠图标 + 加粗标签数叠加（>99 显示 :)）
        // 预览态（%d/%d）只由横滑预览分支调用，不涉隐身；
        // 回弹动画的调用点只有进隐身与标签事件（且数>1）——
        // 退出隐身路径无回弹，不要往退出路径加动画。
        // 图标与数字色三分支：夜间 #9F9F9F / 亮背景 #232323 / 其余白
        Stack() {
          UiaIcon({
            icon: $r('app.media.uia_ic_tabs'),
            iconName: 'ic_tabs',
            iconSize: ICON_SIZE,
            iconColor: this.toolbarAccent,
            imageDraggable: false
          })
          Text(this.swipePreviewText())
            .fontSize(11)
            .fontWeight(FontWeight.Bold)
            .fontColor(this.toolbarAccent)
            .maxLines(1)
        }
        .layoutWeight(1)
        .height('100%')
        .alignContent(Alignment.Center)
        .opacity(this.swipePreviewCur >= 0 ? 0.15 : 1)
        .translate({ y: this.tabBounceY })
        // 标签栈无障碍播报标签数/预览序号
        .accessibilityGroup(true)
        .accessibilityText(this.tabAccessibilityText() as string)
        // 标签栈回弹动画：
        //   translationY 0 → -0.3*height → 0，280ms，PathInterpolator(0.2,0.2,0.8,0.8)。
        // 单条 280ms 三关键帧动画（关键帧 0 / 0.5 / 1），作用对象只是标签栈本身，不是整条工具栏。
        // 鸿蒙用 keyframeAnimateTo 一条时间轴承载两段 140ms，替代分段 animateTo + setTimeout 拼接。
        .onClick(() => {
          if (!this.onTryCloseTabPanel()) {
            this.onTabs()
          }
        })
        .gesture(LongPressGesture({ repeat: false, duration: 400 }).onAction(() => {
          this.longPressAction(this.keyOf('tabs'))
        }))
      }
      if (!this.hidden('menu')) {
        this.ToolButton('menu', $r('app.media.uia_ic_menu'), true, () => {
          this.onMenu()
        }, 0, 'ic_menu')
      }
    }
    .width('100%')
    .height(BAR_HEIGHT)
    // 一个 ArgbEvaluator 动画器逐帧把**同一个**插值色
    // 同时推给工具栏、底栏容器 f9505y0、搜索工具栏 D0 —— 三者同帧同色。
    // 本端工具栏行必须与容器取同一动画值：直接刷计算值会在 themeColor/url 状态翻转时
    // 瞬切（该重渲染不在 Index.runToolbarColorAnimation 的 animateTo 闭包内，不补间），
    // 与容器的 240ms 补间错拍。工具栏行改透明，透出宿主容器（animatedOrComputedBg）
    // 的动画色，即与导航条避让处/底栏背景/搜索工具箱同一颜色同帧变化。
    .backgroundColor(Color.Transparent)
    .alignItems(VerticalAlign.Center)
    .onAreaChange((_old: Area, newArea: Area) => {
      this.barWidth = Number(newArea.width)
    })
    // 拖拽使用系统 touch slop 开始跟手，动作仍由 84dp * 0.8 提交门槛控制。
    .gesture(PanGesture({ fingers: 1, direction: PanDirection.Horizontal, distance: 5 })
      .onActionUpdate((event: GestureEvent) => {
        this.swipeOffset = event.offsetX
        this.updateSwipePreview(this.getUIContext().px2vp(this.swipeOffset) / this.swipeDistance)
      })
      .onActionEnd(() => {
        const fraction: number = this.getUIContext().px2vp(this.swipeOffset) / this.swipeDistance
        if (Math.abs(fraction) > 0.8) {
          const action: number = fraction > 0
            ? this.settings.gesturetoolbarleft : this.settings.gesturetoolbarright
          this.longPressAction(action)
        }
        this.swipeOffset = 0
        this.updateSwipePreview(0)
      })
      .onActionCancel(() => {
        this.swipeOffset = 0
        this.updateSwipePreview(0)
      }))
  }

  // 地址栏未内嵌时返回/前进恒显；内嵌时仅宽屏显示
  private showNavButtons(id: string): boolean {
    if (this.hidden(id)) {
      return false
    }
    return !this.embedAddress || this.wideBar()
  }

  private hidden(id: string): boolean {
    return this.settings.toolbarHidden.indexOf(id) >= 0
  }

  @Builder
  ToolButton(id: string, icon: Resource, enabled: boolean, action: () => void, rotate: number = 0,
    iconName: string = '') {
    Column() {
      // 工具栏图标着色随背景明暗（三分支）
      UiaIcon({
        icon: icon,
        iconName: iconName,
        iconSize: ICON_SIZE,
        iconColor: this.toolbarAccent,
        rotateDeg: rotate
      })
    }
    .layoutWeight(1)
    .height('100%')
    .justifyContent(FlexAlign.Center)
    .alignItems(HorizontalAlign.Center)
    // 图标无禁用态灰化，不可后退时仍为 accent 原色（点击分支自行判断）
    .gesture(LongPressGesture({ repeat: false, duration: 400 }).onAction(() => {
      this.longPressAction(this.keyOf(id))
    }))
    .onClick(() => {
      if (enabled && !this.onTryCloseTabPanel()) {
        action()
      }
    })
  }
}
