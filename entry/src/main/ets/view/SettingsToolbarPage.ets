import { ImmersiveLight } from '../common/ImmersiveLight'
import { EdgeStretch } from '../common/EdgeStretch'
import { consumeSearchTarget, SearchTargetHost } from '../common/SettingsSearchLocator'
import { AppSettings } from '../common/Settings'
import { TabItem } from '../common/Types'
import { TabStrip } from '../components/TabStrip'
import { Toolbar } from '../components/Toolbar'
import { AddressBar } from '../components/AddressBar'
import { computeDialogWidthVp } from '../components/UiaDialogCard'
import { ViaStandardDialog, dialogActions } from '../components/ViaStandardDialog'
import { SettingCheckRow, SettingNavRow } from '../components/SettingRows'
import { AppBar, AppBarHeader } from '../components/AppBar'
import { UiaIcon } from '../components/UiaIcon'
import { SettingsPageMotion } from '../common/SettingsEdgeBack'

const LAYOUT_TRADITIONAL: number = 0
const LAYOUT_TOOLBAR_TOP: number = 1
const LAYOUT_TOOLBAR_BOTTOM: number = 2
const LAYOUT_DOUBLE: number = 3

const ROW_H: number = 48

class OptionItem {
  label: string
  value: number

  constructor(label: string, value: number) {
    this.label = label
    this.value = value
  }
}

// 动作编号 → 文案，值一律为 string.json 资源名（中英双语各一份），
// 取值经 resourceText()/getStringByNameSync，禁止硬编码中文否则英文环境失效。
// 语义：0=无操作、1=刷新、2=回顶、3=到底、4=输入网址…
const ACTION_NAME_KEYS: Record<number, string> = {
  0: 'orig_pm',
  1: 'refresh',
  2: 'orig_pu',
  3: 'orig_pe',
  4: 'search_or_type_url',
  5: 'orig_ad',
  6: 'add_bookmark',
  7: 'orig_po',
  8: 'orig_pq',
  9: 'orig_pf',
  10: 'orig_pk',
  11: 'orig_pl',
  12: 'orig_pg',
  13: 'orig_ph',
  14: 'find_in_page',
  15: 'translate',
  16: 'close_all_tabs',
  17: 'orig_qa',
  18: 'orig_q1',
  19: 'save',
  20: 'view_source',
  23: 'orig_pt',
  24: 'read_aloud_menu',
  25: 'reader_mode',
  26: 'orig_pr',
  27: 'duplicate_tab',
  28: 'orig_pp',
  29: 'orig_pd',
  30: 'orig_pn'
}

class ActionGroup {
  // titleKey = string.json 资源名（中英各一份），渲染时按当前语言取。
  titleKey: string
  items: number[]

  constructor(titleKey: string, items: number[]) {
    this.titleKey = titleKey
    this.items = items
  }
}

// 分组顺序与归属（标题为 string.json 资源名）
const ACTION_GROUPS: ActionGroup[] = [
  new ActionGroup('orig_vp', [5, 10, 11, 12, 13, 9, 16, 27]),
  new ActionGroup('orig_j7', [7, 30, 8, 23, 28, 26, 14, 15, 24, 25, 29]),
  new ActionGroup('orig_bg', [4]),
  new ActionGroup('orig_a1r', [19, 1, 20, 6, 18, 17, 2, 3])
]

// 动作编号 → 资源名，导出供「操作设定」页（预览 Snackbar）复用
export const TOOLBAR_ACTION_NAMES: Record<number, string> = ACTION_NAME_KEYS

// 应用布局数组（传统/顶部工具栏/底部工具栏/双工具栏）
const LAYOUT_OPTIONS: OptionItem[] = [
  new OptionItem('layout_traditional', LAYOUT_TRADITIONAL),
  new OptionItem('layout_toolbar_top', LAYOUT_TOOLBAR_TOP),
  new OptionItem('layout_toolbar_bottom', LAYOUT_TOOLBAR_BOTTOM),
  new OptionItem('layout_double_toolbar', LAYOUT_DOUBLE)
]

// 自动隐藏数组（始终/滑动/点击）
const AUTO_HIDE_OPTIONS: OptionItem[] = [
  new OptionItem('auto_hide_always', 0),
  new OptionItem('auto_hide_swipe', 1),
  new OptionItem('auto_hide_tap', 2)
]

// 地址栏内容数组（标题/地址/域名）
const ADDRESS_CONTENT_OPTIONS: OptionItem[] = [
  new OptionItem('content_title', 0),
  new OptionItem('content_address', 1),
  new OptionItem('content_domain', 2)
]

@ComponentV2
export struct SettingsToolbarPage {
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private pageMotion: SettingsPageMotion = new SettingsPageMotion()
  private pageBar: AppBar = new AppBar()
  @Local layoutDialogId: number = -1
  @Local autoHideDialogId: number = -1
  @Local addressContentDialogId: number = -1
  @Local tabBarPickDialogId: number = -1
  @Local pickerDialogId: number = -1
  @Local pickerTarget: string = ''
  @Local pickerValue: number = 0
  private readonly previewTab: TabItem = new TabItem(-1, false)

  aboutToAppear(): void {
    this.previewTab.url = 'https://example.com/'
    this.previewTab.title = this.resourceText('webpage', 'Webpage')
  }

  private bindAppBar(): void {
    this.pageBar.apply({
      title: $r('app.string.toolbar_settings'),
      onBack: () => {
        this.navPathStack.pop()
      }
    })
  }

  private scroller: Scroller = new Scroller()
  private readonly edgeStretch: EdgeStretch = new EdgeStretch(this.getUIContext(), { scroller: this.scroller })
  private readonly pickerStretch: EdgeStretch = new EdgeStretch(this.getUIContext())
  // 搜索定位高亮（页级 overlay，SettingsSearchLocator 触发）
  @Local hlX: number = 0
  @Local hlY: number = 0
  @Local hlW: number = 0
  @Local hlH: number = 0
  @Local hlAlpha: number = 0

  // alpha 85→25→85→0 共 1800ms，四段各 450ms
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

  // 行高亮：18dp 圆角矩形，颜色随主题亮暗（base/dark 双色资源）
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
    consumeSearchTarget(this.getUIContext(), params, host, 'searchScroll_SettingsToolbarPage', 'searchRoot_SettingsToolbarPage')
  }

  build() {
    NavDestination() {
      Column() {
        AppBarHeader({ bar: this.pageBar })
        Scroll(this.scroller) {
          Column() {
            // 快捷操作配置与只读布局预览分开，预览不接收点击。
            this.PreviewItem()

            // 悬浮球常驻开关
            SettingCheckRow({
              rowLabel: $r('app.string.fab_ball_title'), searchId: 'ssi_v4_m10002',
              rowDesc: $r('app.string.fab_ball_desc'),
              isChecked: this.settings.fabEnabled,
              onCheckRow: (isOn: boolean): void => {
                this.settings.setFabEnabled(isOn)
              }
            })
            Row() {
              ForEach(['fab0', 'fab2', 'fab4', 'fab3', 'fab1'], (target: string) => {
                Stack() {
                  UiaIcon({ icon: this.shortcutIcon(this.actionValueOf(target)), iconSize: 22,
                    iconColor: $r('app.color.icon') })
                }
                .height(48)
                .layoutWeight(1)
                .accessibilityText(this.resourceText(ACTION_NAME_KEYS[this.actionValueOf(target)], ''))
                .onClick(() => this.openActionPicker(target))
              })
            }
            .width('100%')
            .padding({ left: 16, right: 16, bottom: 12 })

            this.LayoutPreview()
            SettingNavRow({
              rowLabel: $r('app.string.app_layout'), searchId: 'ssi_l7_1',
              rowValue: this.layoutLabel(),
              onTapRow: () => {
                this.openLayoutDialog()
              }
            })
            SettingNavRow({
              rowLabel: $r('app.string.auto_hide_toolbar'), searchId: 'ssi_l7_2',
              rowValue: this.autoHideLabel(),
              onTapRow: () => {
                this.openAutoHideDialog()
              }
            })
            SettingCheckRow({
              rowLabel: $r('app.string.enable_tab_bar'), searchId: 'ssi_l7_3',
              isChecked: this.settings.tabBarEnabled,
              onCheckRow: (isOn: boolean) => {
                this.toggleTabBar(isOn)
              }
            })
            SettingNavRow({
              rowLabel: $r('app.string.address_content'), searchId: 'ssi_l7_4',
              rowValue: this.addressContentLabel(),
              onTapRow: () => {
                this.openAddressContentDialog()
              }
            })
            SettingCheckRow({
              rowLabel: $r('app.string.color_mode'), searchId: 'ssi_l7_5',
              rowDesc: $r('app.string.color_mode_desc'),
              isChecked: this.settings.toolbarColorAdapt,
              onCheckRow: (isOn: boolean) => {
                this.settings.setToolbarColorAdapt(isOn)
              }
            })
          }
          .width('100%')
        }
        .attributeModifier(this.edgeStretch)
        .width('100%')
        .layoutWeight(1)
        .align(Alignment.Top)
.id('searchScroll_SettingsToolbarPage')
      }
      .width('100%')
      .height('100%')
    }
    .backgroundColor(AppSettings.getInstance().isShowSettingsBackground()
      ? Color.Transparent : $r('app.color.page_bg'))
    .hideTitleBar(true)
    .gestureModifier(this.pageMotion)
    .id('searchRoot_SettingsToolbarPage')
    .overlay(this.HlBox(), { align: Alignment.TopStart })
    .translate({ x: this.pageMotion.x })
    .clipShape(this.pageMotion.clip)
    .customTransition(this.pageMotion.transition)
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.pageMotion.attach(ctx, this.getUIContext())
      this.consumeTarget(typeof ctx.pathInfo.param === 'string' ? ctx.pathInfo.param : '')
      this.bindAppBar()
    })
    .onWillAppear(() => {
      this.bindAppBar()
    })
    .onShown(() => {
      this.bindAppBar()
    })
    .onDisAppear(() => {
      this.pageMotion.detach()
    })
  }

  @Builder
  LayoutPreview() {
    Column() {
      if (this.settings.appLayout === LAYOUT_TRADITIONAL) {
        AddressBar({ tab: this.previewTab, style: 'plain' })
      } else if (this.settings.appLayout === LAYOUT_TOOLBAR_TOP) {
        Toolbar({ tab: this.previewTab, embedAddress: true, preview: true })
        if (this.settings.tabBarEnabled) {
          TabStrip({ preview: true })
        }
      }
      Column()
        .width('100%')
        .layoutWeight(1)
        .backgroundColor('#18808080')
      if (this.settings.appLayout === LAYOUT_TOOLBAR_BOTTOM && this.settings.tabBarEnabled) {
        TabStrip({ preview: true })
      }
      if (this.settings.appLayout === LAYOUT_DOUBLE) {
        AddressBar({ tab: this.previewTab, style: 'pill' })
      }
      if (this.settings.appLayout !== LAYOUT_TOOLBAR_TOP) {
        Toolbar({ tab: this.previewTab, embedAddress: this.settings.appLayout === LAYOUT_TOOLBAR_BOTTOM,
          preview: true })
      }
    }
    .width('100%')
    .height(300)
    .border({ width: 2, radius: 18, color: $r('app.color.dialog_border') })
    .backgroundColor($r('app.color.custom_preview_bg'))
    .clip(true)
    .scale({ x: 0.8, y: 0.8 })
    .hitTestBehavior(HitTestMode.BLOCK_DESCENDANTS)
    .accessibilityLevel('no-hide-descendants')
  }

  // 预览 = 说明文字 + 一条真实工具栏
  // 提示文案：「点击下列按钮来设置它的长按事件，长按查看它的事件。你也可以滑动工具栏来设置滑动事件。」
  // 文字 padding 16/10，工具栏高 48dp，无圆角/描边/卡片容器
  @Builder
  PreviewItem() {
    Column() {
      Text($r('app.string.orig_zu'))
        .fontSize(14)
        .fontColor($r('app.color.fg_secondary'))
        .width('100%')
        .padding({ left: 16, right: 16, top: 10, bottom: 10 })

      // 地址槽未填充时宽度 0，五个图标槽各 weight 1
      Row() {
        this.PreviewSlot('back', $r('app.media.uia_skin_ic_back'))
        this.PreviewSlot('forward', $r('app.media.uia_skin_ic_forward'))
        this.PreviewSlot('home', $r('app.media.uia_skin_ic_home'))
        this.PreviewTabsSlot()
        this.PreviewSlot('menu', $r('app.media.uia_skin_ic_menu'))
      }
      .width('100%')
      .height(ROW_H)
      // 触发门槛是**严格大于** 0.8（正好 0.8 不触发）。
      // 这里必须同为 <=，不能写成 <。
      .gesture(PanGesture({ fingers: 1, direction: PanDirection.Horizontal, distance: 1 })
        .onActionEnd((event: GestureEvent) => {
          const fraction = this.getUIContext().px2vp(event.offsetX) / 84
          if (Math.abs(fraction) <= 0.8) {
            return
          }
          this.openActionPicker(fraction > 0 ? 'swipe0' : 'swipe1')
        }))

    }
    .width('100%')
  }

  private shortcutIcon(action: number): Resource {
    const icons: Resource[] = [
      $r('app.media.uia_skin_ic_none'),
      $r('app.media.uia_skin_ic_reload'),
      $r('app.media.uia_skin_ic_scroll_to_top'),
      $r('app.media.uia_skin_ic_scroll_to_bottom'),
      $r('app.media.uia_skin_ic_search'),
      $r('app.media.uia_skin_ic_add'),
      $r('app.media.uia_skin_ic_menu_add_bookmark'),
      $r('app.media.uia_skin_ic_bookmark'),
      $r('app.media.uia_skin_ic_history'),
      $r('app.media.uia_skin_ic_close'),
      $r('app.media.uia_skin_ic_pre_tab'),
      $r('app.media.uia_skin_ic_next_tab'),
      $r('app.media.uia_skin_ic_back'),
      $r('app.media.uia_skin_ic_forward'),
      $r('app.media.uia_skin_ic_search'),
      $r('app.media.uia_skin_ic_menu_translate'),
      $r('app.media.uia_skin_ic_clear_all'),
      $r('app.media.uia_skin_ic_prev'),
      $r('app.media.uia_skin_ic_next'),
      $r('app.media.uia_skin_ic_menu_save'),
      $r('app.media.uia_skin_ic_menu_view_source'),
      $r('app.media.uia_skin_ic_none'),
      $r('app.media.uia_skin_ic_none'),
      $r('app.media.uia_skin_ic_tab'),
      $r('app.media.uia_skin_ic_menu_read_aloud'),
      $r('app.media.uia_skin_ic_reader'),
      $r('app.media.uia_skin_ic_settings'),
      $r('app.media.uia_skin_ic_copy_text'),
      $r('app.media.uia_skin_ic_download'),
      $r('app.media.uia_skin_ic_thread'),
      $r('app.media.uia_skin_ic_bookmark')
    ]
    return icons[action] ?? icons[0]
  }

  // 22vp 图标使用工具栏图标色，点击或长按可配置该按钮的长按动作。
  @Builder
  PreviewSlot(target: string, icon: Resource) {
    Column() {
      UiaIcon({
        icon: icon,
        iconName: 'ic_' + target,
        iconSize: 22,
        iconColor: $r('app.color.icon')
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
      this.openActionPicker(target)
    }))
  }

  // 标签槽 = 方框图标 + 居中加粗数字
  @Builder
  PreviewTabsSlot() {
    Stack() {
      UiaIcon({ icon: $r('app.media.uia_skin_ic_tabs'), iconSize: 22, iconColor: $r('app.color.icon'),
        iconName: 'ic_tabs' })
      Text('1')
        .fontSize(11)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.icon'))
        .maxLines(1)
    }
    .layoutWeight(1)
    .height('100%')
    .alignContent(Alignment.Center)
    .onClick(() => {
      this.openActionPicker('tab')
    })
    .gesture(LongPressGesture({ repeat: false, duration: 500 }).onAction(() => {
      this.openActionPicker('tab')
    }))
  }

  // 动作选择列表（无操作 + 四分组，顺序与分组归属逐项照搬）。
  // 结构为全屏子页：标题「选择行为」，右侧动作「保存」；
  // 点击行仅切换选中，「保存」写入并返回；一次性模式无「保存」，
  // 点击行立即写入返回。
  // 本页沿用该数据结构，但落地为中心弹窗样式（与 OptionDialog 同壳），
  // 避免为一个选择器新开 NavDestination 页面栈。
  private openActionPicker(target: string): void {
    this.pickerTarget = target
    this.pickerValue = this.actionValueOf(target)
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.ActionPicker()
      },
      isModal: true,
      backgroundColor: ImmersiveLight.hostColor,
      systemMaterial: ImmersiveLight.current?.dialog,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.pickerDialogId = dialogId
    }).catch(() => {
      console.error('open action picker failed')
    })
  }

  private actionValueOf(target: string): number {
    const action = this.settings.toolbarGestureAction(target)
    if (action !== undefined) {
      return action
    }
    // 悬浮球四向动作键
    if (target === 'fab0') {
      return this.settings.fableftaction
    }
    if (target === 'fab1') {
      return this.settings.fabrightaction
    }
    if (target === 'fab2') {
      return this.settings.fabupaction
    }
    return target === 'fab4' ? this.settings.fabmiddleaction : this.settings.fabdownaction
  }

  // 点「保存」才写入
  private saveActionPicker(): void {
    if (this.pickerTarget === 'swipe0' || this.pickerTarget === 'swipe1') {
      this.settings.setGestureToolbar(this.pickerTarget === 'swipe0' ? 0 : 1, this.pickerValue)
    } else if (this.pickerTarget.startsWith('fab')) {
      this.settings.setFabAction(Number(this.pickerTarget.substring(3)), this.pickerValue)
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

  @Builder
  ActionPicker() {
    ViaStandardDialog({
      systemBacked: true,
      title: $r('app.string.toolbar_action_title'),
      actions: dialogActions((): void => this.closeActionPicker(), (): void => this.saveActionPicker(),
        $r('app.string.save'))
    }) {
      Scroll(this.pickerStretch.scroller) {
        Column() {
          this.ActionRow(0)
          ForEach(ACTION_GROUPS, (group: ActionGroup) => {
            Text(this.resourceText(group.titleKey, group.titleKey))
              .fontSize(14)
              .fontWeight(FontWeight.Bold)
              .fontColor($r('app.color.dialog_action'))
              .width('100%')
              .padding({ left: 16, right: 16, top: 12, bottom: 4 })
            ForEach(group.items, (action: number) => {
              this.ActionRow(action)
            }, (action: number) => `act-${action}`)
          }, (group: ActionGroup) => `grp-${group.titleKey}`)
        }
        .width('100%')
      }
      .attributeModifier(this.pickerStretch)
      .width('100%')
      .constraintSize({ maxHeight: 400 })
      .scrollBar(BarState.Auto)
    }
  }

  @Builder
  ActionRow(action: number) {
    // 行：上下 20dp / 左右 16dp，14sp；选中 accent，未选中 fg；
    // 按压底 #30808080，无圆角（全宽行）。
    // 选中态读 this.pickerValue：@Builder 按值传参不刷新，选中高亮必须经 this 取得
    Row() {
      Text(this.resourceText(ACTION_NAME_KEYS[action], ACTION_NAME_KEYS[action]))
        .fontSize(14)
        .fontColor(this.pickerValue === action ? $r('app.color.accent') : $r('app.color.dialog_text'))
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .layoutWeight(1)
    }
    .width('100%')
    .padding({ left: 16, right: 16, top: 20, bottom: 20 })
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
    })
  }

  // 资源键统一走 string.json（en_US 已同步），禁止硬编码中文，否则英文环境失效。
  private resourceText(name: string, fallback: string): string {
    const context = this.getUIContext().getHostContext()
    if (context === undefined) {
      return fallback
    }
    try {
      return context.resourceManager.getStringByNameSync(name)
    } catch (error) {
      return fallback
    }
  }

  private layoutLabel(): string {
    const keys: string[] = ['layout_traditional', 'layout_toolbar_top', 'layout_toolbar_bottom',
      'layout_double_toolbar']
    const index = Math.max(0, Math.min(keys.length - 1, this.settings.appLayout))
    return this.resourceText(keys[index], keys[index])
  }

  private autoHideLabel(): string {
    const keys: string[] = ['auto_hide_always', 'auto_hide_swipe', 'auto_hide_tap']
    const index = Math.max(0, Math.min(keys.length - 1, this.settings.toolbarAutoHide))
    return this.resourceText(keys[index], keys[index])
  }

  private addressContentLabel(): string {
    const keys: string[] = ['content_title', 'content_address', 'content_domain']
    const index = Math.max(0, Math.min(keys.length - 1, this.settings.addressBarContent))
    return this.resourceText(keys[index], keys[index])
  }

  private toggleTabBar(isOn: boolean): void {
    if (!isOn) {
      this.settings.setTabBarEnabled(false)
      return
    }
    if (!this.settings.supportsTabBar()) {
      this.openTabBarPickDialog()
      return
    }
    this.settings.setTabBarEnabled(true)
  }

  private openDialog(dialogKind: number): void {
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.OptionDialog(dialogKind)
      },
      isModal: true,
      backgroundColor: ImmersiveLight.hostColor,
      systemMaterial: ImmersiveLight.current?.dialog,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.assignDialogId(dialogKind, dialogId)
    }).catch(() => {
      console.error('open toolbar dialog failed')
    })
  }

  private assignDialogId(dialogKind: number, dialogId: number): void {
    if (dialogKind === 0) {
      this.layoutDialogId = dialogId
    } else if (dialogKind === 1) {
      this.autoHideDialogId = dialogId
    } else if (dialogKind === 2) {
      this.addressContentDialogId = dialogId
    } else {
      this.tabBarPickDialogId = dialogId
    }
  }

  private openLayoutDialog(): void {
    this.openDialog(0)
  }

  private openAutoHideDialog(): void {
    this.openDialog(1)
  }

  private openAddressContentDialog(): void {
    this.openDialog(2)
  }

  private openTabBarPickDialog(): void {
    this.openDialog(3)
  }

  private closeDialog(dialogKind: number): void {
    let id = -1
    if (dialogKind === 0) {
      id = this.layoutDialogId
    } else if (dialogKind === 1) {
      id = this.autoHideDialogId
    } else if (dialogKind === 2) {
      id = this.addressContentDialogId
    } else {
      id = this.tabBarPickDialogId
    }
    if (id < 0) {
      return
    }
    try {
      this.getUIContext().getPromptAction().closeCustomDialog(id)
    } catch (error) {
      console.error('close toolbar dialog failed')
    }
    this.assignDialogId(dialogKind, -1)
  }

  private dialogTitle(kind: number): ResourceStr {
    if (kind === 1) {
      return $r('app.string.auto_hide_toolbar')
    }
    return $r('app.string.app_layout')
  }

  private dialogOptions(kind: number): OptionItem[] {
    if (kind === 1) {
      return AUTO_HIDE_OPTIONS
    }
    if (kind === 2) {
      return ADDRESS_CONTENT_OPTIONS
    }
    if (kind === 3) {
      return [
        new OptionItem('layout_toolbar_top', LAYOUT_TOOLBAR_TOP),
        new OptionItem('layout_toolbar_bottom', LAYOUT_TOOLBAR_BOTTOM)
      ]
    }
    return LAYOUT_OPTIONS
  }

  private dialogCurrentValue(kind: number): number {
    if (kind === 1) {
      return this.settings.toolbarAutoHide
    }
    if (kind === 2) {
      return this.settings.addressBarContent
    }
    return this.settings.appLayout
  }

  private applyOption(kind: number, value: number): void {
    if (kind === 1) {
      this.settings.setToolbarAutoHide(value)
      this.closeDialog(1)
    } else if (kind === 2) {
      this.settings.setAddressBarContent(value)
    } else if (kind === 3) {
      this.settings.setAppLayout(value)
      this.settings.setTabBarEnabled(true)
      this.closeDialog(3)
    } else {
      this.settings.setAppLayout(value)
    }
  }

  // 图形选择器对话框：标题=自动隐藏操作栏；三个手机示意图（50×90dp，圆角 6dp，1dp 描边）
  // 文案 始终/滑动/点击；选中高亮 accent，未选中 icon 色；点击保存并关闭
  @Builder
  AutoHidePicker() {
    ViaStandardDialog({ systemBacked: true, title: $r('app.string.auto_hide_toolbar') }) {
      Row() {
        ForEach(AUTO_HIDE_OPTIONS, (option: OptionItem) => {
          Column() {
            this.PhoneSchematic(option.value)
            Text(this.autoHideOptionText(option.value))
              .fontSize(14)
              .fontColor(this.settings.toolbarAutoHide === option.value ?
                $r('app.color.accent') : $r('app.color.dialog_text'))
              .maxLines(1)
              .textOverflow({ overflow: TextOverflow.Ellipsis })
              .margin({ top: 8 })
          }
          .layoutWeight(1)
          .margin(4)
          .onClick(() => {
            this.applyOption(1, option.value)
          })
        }, (option: OptionItem) => `picker-${option.value}`)
      }
      .width('100%')
    }
  }

  // 手机轮廓示意图（50×90，圆角 6，1dp 描边）
  // 0=内嵌全高操作条（上下 inset 10）；1=中段操作条（上下 inset 6）；2=底部圆点（10dp，距底 10）
  @Builder
  PhoneSchematic(mode: number) {
    Stack() {
      Column()
        .width(50)
        .height(90)
        .borderRadius(6)
        .border({
          width: 1,
          color: this.schematicStroke(mode)
        })

      if (mode === 0 || mode === 1) {
        Column()
          .width(50)
          .height(mode === 0 ? 70 : 78)
          .border({
            width: 1,
            color: this.schematicStroke(mode)
          })
      }

      if (mode === 2) {
        Column()
          .width(10)
          .height(10)
          .borderRadius(5)
          .border({
            width: 1,
            color: this.schematicStroke(mode)
          })
          .position({ x: 20, y: 70 })
      }
    }
    .width(50)
    .height(90)
  }

  // 选中 = accent，未选中 = icon 色
  private schematicStroke(mode: number): ResourceColor {
    return this.settings.toolbarAutoHide === mode ? $r('app.color.accent') : $r('app.color.icon')
  }

  private autoHideOptionText(value: number): string {
    const keys: string[] = ['auto_hide_always', 'auto_hide_swipe', 'auto_hide_tap']
    const index = Math.max(0, Math.min(keys.length - 1, value))
    return this.resourceText(keys[index], keys[index])
  }

  // 单选对话框：标题 16sp 粗体 + 选项行 14sp，
  // 16dp 圆形单选钮（选中=accent / 未选中=2dp 描边 #30808080）、
  // 行 padV 12 padH 16、图标-文字间距 24dp，点击选中关闭
  @Builder
  OptionDialog(kind: number) {
    if (kind === 1) {
      this.AutoHidePicker()
    } else {
      ViaStandardDialog({ systemBacked: true, title: this.dialogTitle(kind) }) {
        if (kind === 3) {
          Text($r('app.string.tab_bar_need_layout'))
            .fontSize(14)
            .fontColor($r('app.color.dialog_text'))
            .width('100%')
            .padding({ left: 16, right: 16, top: 4, bottom: 4 })
        }

        ForEach(this.dialogOptions(kind), (option: OptionItem) => {
          Row({ space: 24 }) {
            Circle({ width: 16, height: 16 })
              .fill(this.dialogCurrentValue(kind) === option.value ? $r('app.color.accent') : Color.Transparent)
              .stroke(this.dialogCurrentValue(kind) === option.value ? Color.Transparent : $r('app.color.dialog_border'))
              .strokeWidth(2)
            Text(this.optionText(option))
              .fontSize(14)
              .fontColor($r('app.color.dialog_text'))
              .maxLines(1)
              .textOverflow({ overflow: TextOverflow.Ellipsis })
              .layoutWeight(1)
          }
          .width('100%')
          .padding({ left: 16, right: 16, top: 12, bottom: 12 })
          .stateStyles({
            pressed: {
              .backgroundColor('rgba(128,128,128,0.19)')
            },
            normal: {
              .backgroundColor(Color.Transparent)
            }
          })
          .onClick(() => {
            this.applyOption(kind, option.value)
          })
        }, (option: OptionItem) => `${kind}-${option.value}`)
      }
    }
  }

  private optionText(option: OptionItem): string {
    // option.label 本身即 string.json 的资源名（layout_* / content_*），直接按名取。
    return this.resourceText(option.label, option.label)
  }
}

@Builder
export function SettingsToolbarPageBuilder() {
  SettingsToolbarPage()
}
