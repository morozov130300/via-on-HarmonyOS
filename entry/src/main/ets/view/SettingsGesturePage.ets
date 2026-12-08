import { consumeSearchTarget, SearchTargetHost } from '../common/SettingsSearchLocator'
import { AppSettings } from '../common/Settings'
import { SettingCheckRow, SettingNavRow } from '../components/SettingRows'
import { AppBar, AppBarSpacer } from '../components/AppBar'
import { UiaIcon } from '../components/UiaIcon'
import { computeDialogWidthVp } from '../components/UiaDialogCard'
import { dialogTransition } from '../common/Transitions'
import { buildNavSlide } from './PageTransitions'
import { SettingsEdgeBackTracker } from '../common/SettingsEdgeBack'
import { VIEW_DRAG_CURVE } from '../common/SwipeBackGesture'
import { TOOLBAR_ACTION_NAMES } from './SettingsToolbarPage'

const ROW_H: number = 48

// 原版 ib/m 的 5 个按钮槽 → 动作存储键 target（同 SettingsToolbarPage 语义）
type SlotTarget = 'back' | 'forward' | 'home' | 'tab' | 'menu'

@ComponentV2
export struct SettingsGesturePage {
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()
  // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
  @Local slideOffset: string = '0'
  // 动作选择弹窗状态（原版 hb/l6 disposable 模式：点行立即写入返回）
  @Local pickerDialogId: number = -1
  @Local pickerTarget: string = ''
  @Local pickerValue: number = 0
  // Snackbar 状态（原版 g6/n.t：底部深色条 + 「修改」动作按钮，2750ms 自动消失）
  @Local snackbarText: string = ''
  @Local snackbarActionText: string = ''
  private snackbarCallback: (() => void) | null = null
  private snackbarTimer: number = -1

  private bindAppBar(): void {
    AppBar.show({
      title: $r('app.string.orig_to'),
      onBack: () => {
        this.navPathStack.pop()
      }
    }, this)
  }

  private scroller: Scroller = new Scroller()
  // 搜索定位高亮（页级 overlay，SettingsSearchLocator 触发）
  @Local hlX: number = 0
  @Local hlY: number = 0
  @Local hlW: number = 0
  @Local hlH: number = 0
  @Local hlAlpha: number = 0

  // 原版 ValueAnimator：alpha 85→25→85→0 共 1800ms，四段各 450ms
  showHighlight(x: number, y: number, w: number, h: number): void {
    this.hlX = x
    this.hlY = y
    this.hlW = w
    this.hlH = h
    this.hlAlpha = 0.333
    this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
      this.hlAlpha = 0.098
    })
    setTimeout(() => {
      this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
        this.hlAlpha = 0.333
      })
    }, 450)
    setTimeout(() => {
      this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
        this.hlAlpha = 0
      })
    }, 900)
    setTimeout(() => {
      this.hlAlpha = 0
      this.hlH = 0
    }, 1800)
  }

  // 原版 ItemDecoration 高亮：18dp 圆角矩形，颜色随主题亮暗（base/dark 双色资源）
  @Builder
  HlBox() {
    if (this.hlH > 0) {
      Rect()
        .width(this.hlW)
        .height(this.hlH)
        .radius(18)
        .fill($r('app.color.search_highlight'))
        .opacity(this.hlAlpha)
        .position({ x: this.hlX, y: this.hlY })
    }
  }

  private consumeTarget(params: string): void {
    const host = new SearchTargetHost(this.scroller, (x: number, y: number, w: number, h: number): void => {
      this.showHighlight(x, y, w, h)
    })
    consumeSearchTarget(this.getUIContext(), params, host)
  }

  build() {
    NavDestination() {
      Column() {
        AppBarSpacer()
        Scroll(this.scroller) {
          Column() {
            SettingCheckRow({
              rowLabel: $r('app.string.orig_cm'), searchId: 'ssi_v4_1',
              isChecked: this.settings.swipeSwitchTab,
              onCheckRow: (isOn: boolean) => {
                this.settings.setSwipeSwitchTab(isOn)
              }
            })
            SettingCheckRow({
              rowLabel: $r('app.string.orig_a1l'), searchId: 'ssi_v4_2',
              isChecked: this.settings.volumePageFlip,
              onCheckRow: (isOn: boolean) => {
                this.settings.setVolumePageFlip(isOn)
              }
            })
            SettingCheckRow({
              rowLabel: $r('app.string.orig_hq'), searchId: 'ssi_v4_4',
              rowDesc: $r('app.string.orig_hr'),
              isChecked: this.settings.videoGesture,
              onCheckRow: (isOn: boolean) => {
                this.settings.setVideoGesture(isOn)
              }
            })
            // v7.5.0 对齐（原版 mark/via/data/preference/VideoGesture 位掩码）：
            // 滑动快进快退/长按倍速/音量调节/亮度调节 四项细分开关（总开关关闭时禁用）
            SettingCheckRow({
              rowLabel: $r('app.string.vg_seek'), searchId: 'ssi_c8_1',
              isChecked: (this.settings.videoGestureFlags & 1) !== 0,
              disabled: !this.settings.videoGesture,
              onCheckRow: (isOn: boolean) => {
                this.settings.setVideoGestureFlags(isOn
                  ? this.settings.videoGestureFlags | 1
                  : this.settings.videoGestureFlags & ~1)
              }
            })
            SettingCheckRow({
              rowLabel: $r('app.string.vg_hold'), searchId: 'ssi_c8_2',
              isChecked: (this.settings.videoGestureFlags & 2) !== 0,
              disabled: !this.settings.videoGesture,
              onCheckRow: (isOn: boolean) => {
                this.settings.setVideoGestureFlags(isOn
                  ? this.settings.videoGestureFlags | 2
                  : this.settings.videoGestureFlags & ~2)
              }
            })
            SettingCheckRow({
              rowLabel: $r('app.string.vg_volume'), searchId: 'ssi_c8_4',
              isChecked: (this.settings.videoGestureFlags & 4) !== 0,
              disabled: !this.settings.videoGesture,
              onCheckRow: (isOn: boolean) => {
                this.settings.setVideoGestureFlags(isOn
                  ? this.settings.videoGestureFlags | 4
                  : this.settings.videoGestureFlags & ~4)
              }
            })
            SettingCheckRow({
              rowLabel: $r('app.string.vg_brightness'), searchId: 'ssi_c8_8',
              isChecked: (this.settings.videoGestureFlags & 8) !== 0,
              disabled: !this.settings.videoGesture,
              onCheckRow: (isOn: boolean) => {
                this.settings.setVideoGestureFlags(isOn
                  ? this.settings.videoGestureFlags | 8
                  : this.settings.videoGestureFlags & ~8)
              }
            })
            SettingNavRow({ rowLabel: $r('app.string.orig_m5'), searchId: 'ssi_v4_3', onTapRow: () => {
              this.navPathStack.pushPathByName('keyboardShortcuts', '', true)
            } })
            // 原版 u4.X1 尾部 add("")：String 行由 ib.m 渲染 = 工具栏动作分配预览
            this.ToolbarActionPreview()
          }
          .width('100%')
        }
        .width('100%')
        .layoutWeight(1)
        .align(Alignment.Top)
.id('searchScroll')
        this.SnackbarHost()
      }
      .width('100%')
      .height('100%')
    }
    .backgroundColor(AppSettings.getInstance().isShowSettingsBackground()
      ? Color.Transparent : $r('app.color.page_bg'))
    .hideTitleBar(true)
    .gesture(PanGesture({ fingers: 1, direction: PanDirection.Horizontal, distance: 44 })
      .onActionStart((event: GestureEvent): void => {
        this.settingsEdgeBackTracker.onPanStart(event)
      })
      .onActionUpdate((event: GestureEvent): void => {
        const progress: number = this.settingsEdgeBackTracker.onPanUpdate(event)
        if (progress >= 0) {
          this.slideOffset = `${progress * this.settingsEdgeBackTracker.width()}`
        }
      })
      .onActionEnd((event: GestureEvent): void => {
        const commit: boolean = this.settingsEdgeBackTracker.onPanEnd(event)
        if (commit) {
          this.navPathStack.pop()
          return
        }
        // 未提交：按 b0/d 的结算时长与五次方曲线回弹
        const duration: number = this.settingsEdgeBackTracker.settleDuration(false, event.velocityX)
        this.getUIContext().animateTo({ duration: duration, curve: VIEW_DRAG_CURVE }, () => {
          this.slideOffset = '0'
        })
      })
      .onActionCancel((): void => {
        const duration: number = this.settingsEdgeBackTracker.onPanCancel()
        this.getUIContext().animateTo({ duration: duration, curve: VIEW_DRAG_CURVE }, () => {
          this.slideOffset = '0'
        })
      }))
    .id('searchRoot')
    .overlay(this.HlBox(), { align: Alignment.TopStart })
    .translate({ x: this.slideOffset })
    // 原版 g6/i.java:67 = setCustomAnimations(anim/f, anim/g, anim/h, anim/i)，
    // 时长 integer/b=220、accelerate_decelerate —— 改用鸿蒙原生 NavDestination 转场接口
    .customTransition((operation: NavigationOperation, isEnter: boolean):
      Array<NavDestinationTransition> | undefined => {
      return buildNavSlide(operation, isEnter, (value: string): void => {
        this.slideOffset = value
      })
    })
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.consumeTarget(typeof ctx.pathInfo.param === 'string' ? ctx.pathInfo.param : '')
      this.bindAppBar()
    })
    .onWillAppear(() => {
      this.bindAppBar()
    })
    .onShown(() => {
      this.bindAppBar()
    })
    .onWillDisappear(() => {
      AppBar.maybeHide(this)
    })
  }

  // ============ 原版 ib/m：工具栏动作分配预览 ============
  // 说明文字（x7.u.Gg→zu）+ 一条 5 槽工具栏（g0.i：back/forward/home/tabs/menu）。
  // 点击槽位 → n3 → 直接开 hb/l6 动作选择器（disposable）；
  // 长按槽位 → m3 → Snackbar 显示当前动作 + 「修改」按钮 → 选择器；
  // 横滑整条（|比例| >= 0.8，拖距 84dp）→ n3(5/6) → 左/右滑动动作选择器。
  @Builder
  ToolbarActionPreview() {
    Column() {
      Text($r('app.string.orig_zu'))
        .fontSize(14)
        .fontColor($r('app.color.fg_secondary'))
        .width('100%')
        .padding({ left: 16, right: 16, top: 10, bottom: 10 })

      // 原版 g0.i()：五个图标槽各 weight 1（预览无地址槽）
      Row() {
        this.PreviewSlot('back', $r('app.media.uia_ic_back'), 0)
        this.PreviewSlot('forward', $r('app.media.uia_ic_back'), 180)
        this.PreviewSlot('home', $r('app.media.uia_ic_home'), 0)
        this.PreviewTabsSlot()
        this.PreviewSlot('menu', $r('app.media.uia_ic_menu'), 0)
      }
      .width('100%')
      .height(ROW_H)
      // 原版 ib/m.n()：拖动 |f10| >= 0.8（84dp 拖距）按方向打开滑动动作设置
      .gesture(PanGesture({ fingers: 1, direction: PanDirection.Horizontal, distance: 1 })
        .onActionEnd((event: GestureEvent) => {
          const fraction = px2vp(event.offsetX) / 84
          if (Math.abs(fraction) < 0.8) {
            return
          }
          // 原版 ib/m.m：f10>0 → b(5) 左滑动作；否则 b(6) 右滑动作
          this.openActionPicker(fraction > 0 ? 'swipe0' : 'swipe1')
        }))
    }
    .width('100%')
  }

  // 原版 g0.g()：图标 22dp accent 着色；点击 = b(i) 选择器，长按 = a(i) Snackbar
  @Builder
  PreviewSlot(target: SlotTarget, icon: Resource, rotate: number) {
    Column() {
      UiaIcon({
        icon: icon,
        iconSize: 22,
        iconColor: $r('app.color.accent'),
        rotateDeg: rotate
      })
    }
    .layoutWeight(1)
    .height('100%')
    .justifyContent(FlexAlign.Center)
    .alignItems(HorizontalAlign.Center)
    .onClick(() => {
      this.openActionPicker(target)
    })
    .gesture(LongPressGesture({ repeat: false, duration: 500 }).onAction(() => {
      this.showActionSnackbar(this.actionValueOf(target), target)
    }))
  }

  // 原版 g0.h()：标签槽 = 方框图标 + 居中加粗数字
  @Builder
  PreviewTabsSlot() {
    Stack() {
      UiaIcon({ icon: $r('app.media.uia_ic_tabs'), iconSize: 22, iconColor: $r('app.color.accent') })
      Text('1')
        .fontSize(11)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.accent'))
        .maxLines(1)
    }
    .layoutWeight(1)
    .height('100%')
    .alignContent(Alignment.Center)
    .onClick(() => {
      this.openActionPicker('tab')
    })
    .gesture(LongPressGesture({ repeat: false, duration: 500 }).onAction(() => {
      this.showActionSnackbar(this.actionValueOf('tab'), 'tab')
    }))
  }

  private actionValueOf(target: string): number {
    if (target === 'back') {
      return this.settings.keyback
    }
    if (target === 'forward') {
      return this.settings.keyforward
    }
    if (target === 'home') {
      return this.settings.keyhome
    }
    if (target === 'tab') {
      return this.settings.keytab
    }
    if (target === 'menu') {
      return this.settings.keymenu
    }
    if (target === 'swipe0') {
      return this.settings.gesturetoolbarleft
    }
    return this.settings.gesturetoolbarright
  }

  private actionNameOf(action: number): string {
    return this.actionText(action)
  }

  // 资源名 → 当前语言文案（表内是资源键，绝非中文）
  private actionText(action: number): string {
    const key = TOOLBAR_ACTION_NAMES[action]
    if (key === undefined) {
      return ''
    }
    const context = this.getUIContext().getHostContext()
    if (context === undefined) {
      return key
    }
    try {
      return context.resourceManager.getStringByNameSync(key)
    } catch (error) {
      return key
    }
  }

  private groupTitleText(key: string): string {
    const context = this.getUIContext().getHostContext()
    if (context === undefined) {
      return key
    }
    try {
      return context.resourceManager.getStringByNameSync(key)
    } catch (error) {
      return key
    }
  }

  // 原版 u4.m3(i10)：g6.n.t(当前动作名, Z0(u.M=ab 修改), click→n3)
  // Snackbar 文案 = v4.b(当前动作)（不带槽位前缀，与工具栏设置页 zq/zr 格式不同）
  private showActionSnackbar(action: number, target: string): void {
    this.showSnackbar(this.actionNameOf(action), this.modifyLabel(), (): void => {
      this.openActionPicker(target)
    })
  }

  // x7.u.M → ab「修改」（Snackbar 动作按钮文案；跟随系统语言取资源）
  private modifyLabel(): string {
    const context = this.getUIContext().getHostContext()
    if (context === undefined) {
      return '修改'
    }
    try {
      return context.resourceManager.getStringByNameSync('orig_ab')
    } catch (error) {
      return '修改'
    }
  }

  // 原版 g6/n.t → u()：Snackbar（消息 + 动作按钮，2750ms 自动消失）
  private showSnackbar(text: string, actionText: string, onAction: () => void): void {
    this.snackbarText = text
    this.snackbarActionText = actionText
    this.snackbarCallback = onAction
    if (this.snackbarTimer >= 0) {
      clearTimeout(this.snackbarTimer)
    }
    this.snackbarTimer = setTimeout(() => {
      this.snackbarText = ''
      this.snackbarActionText = ''
      this.snackbarCallback = null
      this.snackbarTimer = -1
    }, 2750)
  }

  private dismissSnackbar(): void {
    if (this.snackbarTimer >= 0) {
      clearTimeout(this.snackbarTimer)
      this.snackbarTimer = -1
    }
    const cb = this.snackbarCallback
    this.snackbarText = ''
    this.snackbarActionText = ''
    this.snackbarCallback = null
    if (cb !== null) {
      cb()
    }
  }

  // 原版 Snackbar 视图（f6.i.c 进场：alpha 0→1 + translationY 20→0；y/f6.i 布局）：
  // 底部深色圆角条，消息白 14sp 左侧，动作按钮强调色加粗右侧，2750ms 自动消失
  @Builder
  SnackbarHost() {
    if (this.snackbarText !== '') {
      Row() {
        Text(this.snackbarText)
          .fontSize(14)
          .fontColor(Color.White)
          .maxLines(2)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
          .layoutWeight(1)
        if (this.snackbarActionText !== '') {
          Text(this.snackbarActionText)
            .fontSize(14)
            .fontWeight(FontWeight.Bold)
            .fontColor($r('app.color.accent'))
            .maxLines(1)
            .margin({ left: 16 })
            .onClick(() => {
              this.dismissSnackbar()
            })
        }
      }
      .width('100%')
      .padding({ left: 16, right: 16, top: 12, bottom: 12 })
      .backgroundColor('#323232')
      .borderRadius(8)
      .margin({ left: 16, right: 16, bottom: 16 })
      .transition(dialogTransition())
    }
  }

  // ============ 原版 hb/l6：动作选择器（disposable 模式） ============
  private openActionPicker(target: string): void {
    this.pickerTarget = target
    this.pickerValue = this.actionValueOf(target)
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.ActionPicker()
      },
      isModal: true,
      backgroundColor: Color.Transparent,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.pickerDialogId = dialogId
    }).catch(() => {
      console.error('open action picker failed')
    })
  }

  // 原版 u4.h3：disposable 选择器点击行立即写入（Q1/t/l2/G0/B0/f0/J0 按槽分派）
  private saveActionPicker(): void {
    if (this.pickerTarget === 'swipe0' || this.pickerTarget === 'swipe1') {
      this.settings.setGestureToolbar(this.pickerTarget === 'swipe0' ? 0 : 1, this.pickerValue)
    } else {
      this.settings.setToolbarKey(this.pickerTarget, this.pickerValue)
    }
    this.closeActionPicker()
  }

  private closeActionPicker(): void {
    if (this.pickerDialogId < 0) {
      return
    }
    try {
      this.getUIContext().getPromptAction().closeCustomDialog(this.pickerDialogId)
    } catch (error) {
      console.error('close action picker failed')
    }
    this.pickerDialogId = -1
  }

  // 原版 hb/l6.i3() 列表结构 = 无操作 + 四分组（与 SettingsToolbarPage 共用数据），
  // 此处仅弹窗壳（w5.k 卡片），不重复分组数据定义
  @Builder
  ActionPicker() {
    Column() {
      Text($r('app.string.toolbar_action_title'))
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.dialog_text'))
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .width('100%')
        .padding({ left: 16, right: 16, top: 8, bottom: 8 })
        .margin({ bottom: 6 })

      Scroll(this.scroller) {
        Column() {
          ForEach(ACTION_PICKER_GROUPS, (group: ActionPickerGroup) => {
            Text(this.groupTitleText(group.titleKey))
              .fontSize(14)
              .fontWeight(FontWeight.Bold)
              .fontColor($r('app.color.dialog_action'))
              .width('100%')
              .padding({ left: 16, right: 16, top: 12, bottom: 4 })
            ForEach(group.items, (action: number) => {
              this.ActionRow(action)
            }, (action: number) => `act-${action}`)
          }, (group: ActionPickerGroup) => `grp-${group.titleKey}`)
        }
        .width('100%')
      }
      .width('100%')
      .constraintSize({ maxHeight: 400 })
      .scrollBar(BarState.Auto)
    }
    .width('100%')
    .padding({ top: 12, bottom: 12 })
    .backgroundColor($r('app.color.dialog_bg'))
    .borderRadius(18)
    .border({ width: 1, color: $r('app.color.dialog_border') })
    .transition(dialogTransition())
  }

  // a6/i 行：14sp，选中 accent；点击立即写入返回（l6 disposable）
  @Builder
  ActionRow(action: number) {
    Row() {
      Text(this.actionPickerLabel(action))
        .fontSize(14)
        .fontColor(this.pickerValue === action ? $r('app.color.accent') : $r('app.color.dialog_text'))
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .layoutWeight(1)
    }
    .width('100%')
    .padding({ left: 16, right: 16, top: 13, bottom: 13 })
    .stateStyles({
      pressed: {
        .backgroundColor('rgba(128,128,128,0.19)')
      },
      normal: {
        .backgroundColor(Color.Transparent)
      }
    })
    .onClick(() => {
      this.pickerValue = action
      this.saveActionPicker()
    })
  }

  // 原版 hb/v4.b()：动作编号 → 文案（复用 SettingsToolbarPage 的名称表，表内是资源键）
  private actionPickerLabel(action: number): string {
    return this.actionText(action)
  }
}

// 原版 hb/l6.i3()：无操作 + 四分组（顺序与归属逐项照搬）。
// 「操作设定」页与「工具栏设置」页共用同一份分组数据（l6 被两处调用）。
class ActionPickerGroup {
  titleKey: string
  items: number[]

  constructor(titleKey: string, items: number[]) {
    this.titleKey = titleKey
    this.items = items
  }
}

const ACTION_PICKER_GROUPS: ActionPickerGroup[] = [
  new ActionPickerGroup('orig_vp', [5, 10, 11, 12, 13, 9, 16, 27]),
  new ActionPickerGroup('orig_j7', [7, 30, 8, 23, 28, 26, 14, 15, 24, 25, 29]),
  new ActionPickerGroup('orig_bg', [4]),
  new ActionPickerGroup('orig_a1r', [19, 1, 20, 6, 18, 17, 2, 3])
]

@Builder
export function SettingsGesturePageBuilder() {
  SettingsGesturePage()
}
