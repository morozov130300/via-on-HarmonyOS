import { TOAST_SHORT } from '../common/ToastDuration'
import { showViaConfirm } from '../components/ViaConfirmDialog'
import { RuleSubEntry, RULE_SUB_PRESETS } from '../common/Types'
import { dialogTransition } from '../common/Transitions'
import { AppSettings } from '../common/Settings'
import { RuleSubManager } from '../common/RuleSubscriptions'
import { AdBlocker } from '../common/AdBlock'
import { AppBar, AppBarSpacer } from '../components/AppBar'
import { buildNavSlide } from './PageTransitions'
import { SettingsEdgeBackTracker } from '../common/SettingsEdgeBack'
import { VIEW_DRAG_CURVE } from '../common/SwipeBackGesture'
import { BusinessError, pasteboard } from '@kit.BasicServicesKit'
import { computeDialogWidthVp } from '../components/UiaDialogCard'
import { UiaDialogButton } from '../components/UiaDialogButton'

const AUTO_UPDATE_DAYS: number[] = [0, 1, 3, 7, 15]
const AUTO_UPDATE_LABELS: string[] = ['从不', '每天', '每 3 天', '每周', '每 15 天']

// z8/u3.a：相对时间（<1 分钟「刚刚」，DateUtils.getRelativeTimeSpanString zh 语义）
export function relativeUpdateTime(ts: number): string {
  const now = Date.now()
  if (ts <= 0 || ts > now) {
    return '从未更新'
  }
  const mins = Math.floor((now - ts) / 60000)
  if (mins < 1) {
    return '刚刚'
  }
  if (mins < 60) {
    return `${mins} 分钟前`
  }
  const hours = Math.floor(mins / 60)
  if (hours < 24) {
    return `${hours} 小时前`
  }
  const days = Math.floor(hours / 24)
  if (days === 1) {
    return '昨天'
  }
  if (days < 7) {
    return `${days} 天前`
  }
  const d = new Date(ts)
  return `${d.getMonth() + 1}月${d.getDate()}日`
}

// 原版 z7/q0.java：规则订阅页
// 列表行：名称 + 「%d 条规则，从未更新/已更新」(ib/g.java) + 启用圆点；点击切换、长按菜单 [预览/更新/编辑/复制链接/删除]（G3/t3）
// 工具栏：＋新建（预设单选 + 自定义，z3/u3/m3）、更新（ch→K3）
@ComponentV2
export struct SettingsRuleSubPage {
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()
  // ForEach 数据源必须是本页可观测状态：settings 是普通成员（非 @Param/@Local），
  // 数组整体替换不会触发本页重建。故页面持有一份镜像，所有增删改后同步回写。
  @Local subs: RuleSubEntry[] = []
  // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
  @Local slideOffset: string = '0'
  @Local updating: boolean = false
  @Local newUrl: string = 'https://'
  @Local editUrl: string = ''
  @Local editKey: string = ''
  private addDialogId: number = -1
  private editDialogId: number = -1

  private bindAppBar(): void {
    AppBar.show({
      title: $r('app.string.orig_jf'),
      rightIcon2: $r('sys.symbol.plus'),
      rightText: $r('app.string.update_btn'),
      onBack: () => {
        this.navPathStack.pop()
      },
      onRight: () => {
        this.updateAll()
      },
      onRight2: () => {
        this.pickToAdd()
      }
    }, this)
  }

  build() {
    NavDestination() {
      Column() {
        AppBarSpacer()
        Scroll() {
          Column() {
            Column() {
              Text($r('app.string.auto_update'))
                .fontSize(15)
                .fontColor($r('app.color.fg'))
                .maxLines(1)
              Text(this.autoUpdateLabel())
                .fontSize(12)
                .fontColor($r('app.color.fg_secondary'))
                .maxLines(1)
                .margin({ top: 2 })
            }
            .width('100%')
            .padding({ left: 16, right: 16, top: 13, bottom: 13 })
            .alignItems(HorizontalAlign.Start)
            .onClick(() => {
              this.pickAutoUpdate()
            })

            Text($r('app.string.orig_jf'))
              .fontSize(14)
              .fontColor($r('app.color.accent'))
              .width('100%')
              .padding({ left: 16, right: 16, top: 12, bottom: 4 })

            ForEach(this.subs, (sub: RuleSubEntry) => {
              Row({ space: 12 }) {
                Column() {
                  // 原版 ib/g：名称 MIDDLE 省略；标题为空时回退 url 去 scheme
                  Text(this.displayName(sub))
                    .fontSize(15)
                    .fontColor($r('app.color.fg'))
                    .maxLines(1)
                    .textOverflow({ overflow: TextOverflow.Ellipsis })
                    // 原版 ib/g：名称 MIDDLE 省略（ellipsisMode 需配合 Ellipsis 生效）
                    .ellipsisMode(EllipsisMode.CENTER)
                  // 原版 ib/g.java:28：「%1$d，%2$s」（规则数 + 相对更新时间 a0t/k7）
                  Text(`${sub.ruleCount}，${relativeUpdateTime(sub.lastUpdate)}`)
                    .fontSize(12)
                    .fontColor($r('app.color.fg_secondary'))
                    .maxLines(1)
                    .margin({ top: 2 })
                }
                .alignItems(HorizontalAlign.Start)
                .layoutWeight(1)
                // 原版 a6.o.c：CheckBox setClickable(false)/setFocusable(false) —— 纯显示。
                // ArkUI Checkbox 无法禁用自身点击（设备 dump 中恒 clickable=true，点击仅切视觉不回写数据），
                // 故同 SettingCheckRow 用纯绘制圆点，与原版 x8.h.d 的 16dp 圆形 drawable 一致；
                // 交互唯一入口为整行 onClick（原版 z7/q0.F3）。
                Circle({ width: 16, height: 16 })
                  .fill(sub.enabled ? $r('app.color.accent') : Color.Transparent)
                  .stroke(sub.enabled ? $r('app.color.accent') : $r('app.color.fg_secondary'))
                  .strokeWidth(2)
              }
              .width('100%')
              // 原版 a6.o.a()：setPadding(16dp, 20dp, 16dp, 20dp)
              .padding({ left: 16, right: 16, top: 20, bottom: 20 })
              .alignItems(VerticalAlign.Center)
              // 原版 z7/q0.F3：整行单击 → cVar.h(!f()) 取反 + notifyItemChanged
              .onClick(() => {
                this.toggleSub(sub)
              })
              .gesture(LongPressGesture()
                .onAction(() => {
                  this.showSubMenu(sub)
                }))
            }, (sub: RuleSubEntry) => `${sub.key}-${sub.enabled}-${sub.ruleCount}-${sub.lastUpdate}`)
          }
          .width('100%')
        }
        .width('100%')
        .layoutWeight(1)
        .align(Alignment.Top)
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
      this.syncFromSettings()
      this.bindAppBar()
    })
    .onWillAppear(() => {
      this.syncFromSettings()
      this.bindAppBar()
    })
    .onShown(() => {
      this.syncFromSettings()
      this.bindAppBar()
    })
    .onWillDisappear(() => {
      AppBar.maybeHide(this)
    })
  }

  // settings 侧数组变更后同步为本页可观测副本（触发 ForEach 重建）
  private syncFromSettings(): void {
    const src = this.settings.ruleSubscriptions
    const next: RuleSubEntry[] = []
    for (let i = 0; i < src.length; i++) {
      const s = src[i]
      next.push(new RuleSubEntry(s.key, s.name, s.url, s.enabled, s.ruleCount, s.lastUpdate, s.isPreset))
    }
    this.subs = next
  }

  // 原版 ib/g.b()：标题为空时取 url 去掉 scheme 的前缀（仅用于展示，不改数据）
  private displayName(sub: RuleSubEntry): string {
    if (sub.name !== '') {
      return sub.name
    }
    const url = sub.url
    const cut = url.indexOf('://')
    return cut >= 0 ? url.substring(cut + 3) : url
  }

  private autoUpdateLabel(): string {
    let index = 0
    for (let i = 0; i < AUTO_UPDATE_DAYS.length; i++) {
      if (this.settings.ruleAutoUpdate >= AUTO_UPDATE_DAYS[i]) {
        index = i
      }
    }
    return AUTO_UPDATE_LABELS[index]
  }

  private lastUpdateLabel(ts: number): string {
    return relativeUpdateTime(ts)
  }

  private pickAutoUpdate(): void {
    const sheets: SheetInfo[] = []
    for (let i = 0; i < AUTO_UPDATE_DAYS.length; i++) {
      const days = AUTO_UPDATE_DAYS[i]
      sheets.push({
        title: AUTO_UPDATE_LABELS[i],
        action: (): void => {
          this.settings.setRuleAutoUpdate(days)
        }
      })
    }
    ActionSheet.show({
      title: $r('app.string.auto_update'),
      message: '',
      sheets: sheets
    })
  }

  // 原版 G3/t3：长按菜单 [预览(W)/更新(ch)/编辑(D)/复制链接(s)/删除(x)]
  private showSubMenu(sub: RuleSubEntry): void {
    ActionSheet.show({
      title: sub.name,
      message: '',
      sheets: [
        {
          title: $r('app.string.ai_preview'),
          action: (): void => {
            this.previewSub(sub)
          }
        },
        {
          title: $r('app.string.update_btn'),
          action: (): void => {
            this.updateOne(sub)
          }
        },
        {
          title: $r('app.string.edit'),
          action: (): void => {
            this.openEditDialog(sub)
          }
        },
        {
          title: $r('app.string.copy_link'),
          action: (): void => {
            this.copyLink(sub)
          }
        },
        {
          title: $r('app.string.delete'),
          action: (): void => {
            this.confirmRemove(sub)
          }
        }
      ]
    })
  }

  // 原版 t3:0：预览 → 独立预览页（z7/v0，参数 path/title）
  private previewSub(sub: RuleSubEntry): void {
    this.navPathStack.pushPathByName('rulePreview', { 'key': sub.key, 'title': sub.name } as Record<string, string>)
  }

  // 原版 t3:1：更新单条（a0q 开始更新…）
  private updateOne(sub: RuleSubEntry): void {
    const context = this.getUIContext().getHostContext()
    if (context === undefined || this.updating) {
      return
    }
    this.getUIContext().getPromptAction().showToast({ message: $r('app.string.orig_a0q'), duration: TOAST_SHORT })
    this.updating = true
    RuleSubManager.getInstance().updateSubscription(context, sub).then((count: number) => {
      this.settings.updateRuleSubEntry(sub.key, count, Date.now())
      this.syncFromSettings()
      this.reloadBlocker()
      this.getUIContext().getPromptAction().showToast({ message: $r('app.string.orig_a0k'), duration: TOAST_SHORT })
    }).catch((error: BusinessError) => {
      console.error(`update sub failed: ${error.message}`)
      this.getUIContext().getPromptAction().showToast({ message: `规则更新失败：${error.message}`, duration: TOAST_SHORT })
    }).finally(() => {
      this.updating = false
    })
  }

  // 原版 K3：更新全部已启用（h3 正在开始下载… → a0k 订阅规则更新完成。）
  private updateAll(): void {
    const context = this.getUIContext().getHostContext()
    if (context === undefined || this.updating) {
      return
    }
    const targets: RuleSubEntry[] = []
    for (let i = 0; i < this.settings.ruleSubscriptions.length; i++) {
      if (this.settings.ruleSubscriptions[i].enabled) {
        targets.push(this.settings.ruleSubscriptions[i])
      }
    }
    if (targets.length === 0) {
      return
    }
    this.updating = true
    this.getUIContext().getPromptAction().showToast({ message: $r('app.string.orig_h3'), duration: TOAST_SHORT })
    const manager = RuleSubManager.getInstance()
    let done = 0
    let succeeded = 0
    for (let i = 0; i < targets.length; i++) {
      const sub = targets[i]
      manager.updateSubscription(context, sub).then((count: number) => {
        this.settings.updateRuleSubEntry(sub.key, count, Date.now())
        this.syncFromSettings()
        succeeded++
      }).catch((error: BusinessError) => {
        console.error(`update sub failed: ${sub.key}, ${error.message}`)
      }).finally(() => {
        done = done + 1
        if (done === targets.length) {
          this.updating = false
          this.reloadBlocker()
          const message = succeeded === targets.length
            ? $r('app.string.orig_a0k')
            : `规则更新完成：成功 ${succeeded}/${targets.length}，失败 ${targets.length - succeeded}`
          this.getUIContext().getPromptAction().showToast({ message: message, duration: TOAST_SHORT })
        }
      })
    }
  }

  // 原版 z7/q0.F3：点击仅切换启用（无自动下载超集行为）
  // 原版 cVar.h(!f()) + notifyItemChanged：按 key 回查当前值再取反，避免闭包持有过期套接字
  private toggleSub(sub: RuleSubEntry): void {
    const current = this.settings.ruleSubscriptions.find((s: RuleSubEntry): boolean => s.key === sub.key)
    const enabled = current !== undefined ? current.enabled : sub.enabled
    this.settings.setRuleSubEnabled(sub.key, !enabled)
    this.syncFromSettings()
    this.reloadBlocker()
  }

  // 原版 l3：删除（fl 你确定删除 %s 吗？）
  private confirmRemove(sub: RuleSubEntry): void {
    showViaConfirm(this.getUIContext(), {
      message: `你确定删除 ${sub.name} 吗？`,
      primaryButton: {
        value: $r('app.string.cancel'),
        action: (): void => {
        }
      },
      secondaryButton: {
        value: $r('app.string.delete'),
        fontColor: $r('app.color.accent'),
        action: (): void => {
          this.removeSub(sub)
        }
      }
    })
  }

  private removeSub(sub: RuleSubEntry): void {
    const context = this.getUIContext().getHostContext()
    if (context === undefined) {
      return
    }
    this.settings.removeRuleSub(sub.key)
    this.syncFromSettings()
    RuleSubManager.getInstance().removeSubFiles(context, sub.key)
    this.reloadBlocker()
  }

  private reloadBlocker(): void {
    const context = this.getUIContext().getHostContext()
    if (context === undefined) {
      return
    }
    RuleSubManager.getInstance().loadEnabledInto(context, this.settings.ruleSubscriptions, AdBlocker.getInstance())
  }

  // 原版 t3:3：复制链接（zd 已复制链接）
  private copyLink(sub: RuleSubEntry): void {
    const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, sub.url)
    pasteboard.getSystemPasteboard().setData(data).then(() => {
      this.getUIContext().getPromptAction().showToast({ message: $r('app.string.copied_link'), duration: TOAST_SHORT })
    })
  }

  // 原版 z3/u3/m3：＋新建 → 未添加预设单选 + 自定义(ey)
  private pickToAdd(): void {
    const existing: string[] = []
    for (let i = 0; i < this.settings.ruleSubscriptions.length; i++) {
      existing.push(this.settings.ruleSubscriptions[i].url)
    }
    const candidates: RuleSubEntry[] = []
    for (let i = 0; i < RULE_SUB_PRESETS.length; i++) {
      if (existing.indexOf(RULE_SUB_PRESETS[i].url) < 0) {
        candidates.push(RULE_SUB_PRESETS[i])
      }
    }
    const sheets: SheetInfo[] = []
    for (let i = 0; i < candidates.length; i++) {
      const preset = candidates[i]
      sheets.push({
        title: preset.name,
        action: (): void => {
          this.settings.addRuleSub(preset.name, preset.url)
          this.syncFromSettings()
        }
      })
    }
    sheets.push({
      title: $r('app.string.ai_custom_label'),
      action: (): void => {
        this.openAddDialog()
      }
    })
    ActionSheet.show({
      title: $r('app.string.orig_b8'),
      message: '',
      sheets: sheets
    })
  }

  // 原版 B3(-1,null)：自定义添加对话框（b8 添加规则订阅，输入预填 https://，hint kh 地址）
  private openAddDialog(): void {
    this.newUrl = 'https://'
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.AddSubDialog()
      },
      isModal: true,
      backgroundColor: Color.Transparent,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.addDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open add sub dialog failed: ${error.message}`)
    })
  }

  private closeAddDialog(): void {
    if (this.addDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.addDialogId)
    this.addDialogId = -1
  }

  // 原版 y3：校验 URL（a0z 链接无效。）+ 去重（jd 此规则订阅已存在。），名称取 host
  private applyUrl(newUrl: string): boolean {
    const url = newUrl.trim()
    if (!url.startsWith('http://') && !url.startsWith('https://')) {
      this.getUIContext().getPromptAction().showToast({ message: $r('app.string.orig_a0z'), duration: TOAST_SHORT })
      return false
    }
    // 原版 D3：equalsIgnoreCase 比较 url
    for (let i = 0; i < this.settings.ruleSubscriptions.length; i++) {
      if (this.settings.ruleSubscriptions[i].url.toLowerCase() === url.toLowerCase()) {
        this.getUIContext().getPromptAction().showToast({ message: $r('app.string.orig_jd'), duration: TOAST_SHORT })
        return false
      }
    }
    return true
  }

  private hostOf(url: string): string {
    const rest = url.indexOf('://') >= 0 ? url.substring(url.indexOf('://') + 3) : url
    const cut = rest.indexOf('/')
    return cut > 0 ? rest.substring(0, cut) : rest
  }

  // 原版 B3(i10, cVar)：编辑对话框（hd 编辑规则订阅，输入预填当前 URL，hint kh 地址）
  private openEditDialog(sub: RuleSubEntry): void {
    this.editKey = sub.key
    this.editUrl = sub.url
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.EditSubDialog()
      },
      isModal: true,
      backgroundColor: Color.Transparent,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.editDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open edit sub dialog failed: ${error.message}`)
    })
  }

  private closeEditDialog(): void {
    if (this.editDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.editDialogId)
    this.editDialogId = -1
  }

  @Builder
  AddSubDialog() {
    Column({ space: 14 }) {
      Text($r('app.string.orig_b8'))
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .width('100%')
      TextInput({ text: this.newUrl })
        .width('100%')
        .height(44)
        .fontSize(14)
        .placeholderColor($r('app.color.fg_secondary'))
        .onChange((value: string) => {
          this.newUrl = value
        })
      Row() {
        Blank().layoutWeight(1)
        UiaDialogButton({ label: $r('app.string.cancel'), onAction: () => {
          this.closeAddDialog()
        } })
        UiaDialogButton({ label: $r('app.string.confirm'), onAction: () => {
          const url = this.newUrl.trim()
          if (this.applyUrl(url)) {
            this.settings.addRuleSub(this.hostOf(url), url)
            this.syncFromSettings()
            this.closeAddDialog()
          }
        } })
      }
      .width('100%')
    }
    .width('100%')
    .padding(24)
    .backgroundColor($r('app.color.dialog_bg'))
    .borderRadius(18)
    .border({ width: 1, color: $r('app.color.dialog_border') })
    .transition(dialogTransition())
  }

  @Builder
  EditSubDialog() {
    Column({ space: 14 }) {
      Text($r('app.string.orig_hd'))
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .width('100%')
      TextInput({ text: this.editUrl })
        .width('100%')
        .height(44)
        .fontSize(14)
        .placeholderColor($r('app.color.fg_secondary'))
        .onChange((value: string) => {
          this.editUrl = value
        })
      Row() {
        Blank().layoutWeight(1)
        UiaDialogButton({ label: $r('app.string.cancel'), onAction: () => {
          this.closeEditDialog()
        } })
        UiaDialogButton({ label: $r('app.string.confirm'), onAction: () => {
          const url = this.editUrl.trim()
          const sub = this.settings.ruleSubscriptions.find((s: RuleSubEntry): boolean => s.key === this.editKey)
          const others: RuleSubEntry[] = this.settings.ruleSubscriptions.filter((s: RuleSubEntry): boolean => s.key !== this.editKey)
          let dup = false
          for (let i = 0; i < others.length; i++) {
            // 原版 D3：equalsIgnoreCase
            if (others[i].url.toLowerCase() === url.toLowerCase()) {
              dup = true
            }
          }
          if (!url.startsWith('http://') && !url.startsWith('https://')) {
            this.getUIContext().getPromptAction().showToast({ message: $r('app.string.orig_a0z'), duration: TOAST_SHORT })
            return
          }
          if (dup) {
            this.getUIContext().getPromptAction().showToast({ message: $r('app.string.orig_jd'), duration: TOAST_SHORT })
            return
          }
          if (sub !== undefined) {
            sub.url = url
            this.settings.saveRuleSubs()
            this.syncFromSettings()
            this.reloadBlocker()
          }
          this.closeEditDialog()
        } })
      }
      .width('100%')
    }
      .width('100%')
      .padding(24)
      .backgroundColor($r('app.color.dialog_bg'))
      .borderRadius(18)
      .border({ width: 1, color: $r('app.color.dialog_border') })
      .transition(dialogTransition())
  }
}

@Builder
export function SettingsRuleSubPageBuilder() {
  SettingsRuleSubPage()
}
