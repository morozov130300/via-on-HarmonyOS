import { ImmersiveLight } from '../common/ImmersiveLight'
import { EdgeStretch } from '../common/EdgeStretch'
import { showViaToastOptions, ViaToastOptions } from '../components/ViaToast'
import { ContextMenuState, CtxMenuEntry } from '../components/ContextMenuPopup'
import { ViaListDialog } from '../components/ViaListDialog'
import { RuleSubEntry, RULE_SUB_PRESETS } from '../common/Types'
import { relativeTimeLabel } from '../common/DateFormat'
import { AppSettings } from '../common/Settings'
import { RuleSubManager, RuleUpdate } from '../common/RuleSubscriptions'
import { AdBlocker } from '../common/AdBlock'
import { AppBar, AppBarHeader } from '../components/AppBar'
import { SettingsPageMotion } from '../common/SettingsEdgeBack'
import { BusinessError, pasteboard } from '@kit.BasicServicesKit'
import { computeDialogWidthVp } from '../components/UiaDialogCard'
import { dialogActions, ViaDialogInput, ViaStandardDialog } from '../components/ViaStandardDialog'

const AUTO_UPDATE_DAYS: number[] = [0, 1, 3, 7, 15]
const AUTO_UPDATE_LABELS: string[] = ['从不', '每天', '每 3 天', '每周', '每 15 天']

export function relativeUpdateTime(ts: number): string {
  const now = Date.now()
  if (ts <= 0 || ts > now) {
    return '从未更新'
  }
  return relativeTimeLabel(ts, now, '刚刚', false)
}

// 规则订阅页
// 列表行：名称 + 「%d 条规则，从未更新/已更新」+ 启用圆点；点击切换、长按菜单 [预览/更新/编辑/复制链接/删除]
// 工具栏：＋新建（预设单选 + 自定义）、更新
@ComponentV2
export struct SettingsRuleSubPage {
  private readonly edgeStretch: EdgeStretch = new EdgeStretch(this.getUIContext())
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private pageMotion: SettingsPageMotion = new SettingsPageMotion()
  private pageBar: AppBar = new AppBar()
  // ForEach 数据源必须是本页可观测状态：settings 是普通成员（非 @Param/@Local），
  // 数组整体替换不会触发本页重建。故页面持有一份镜像，所有增删改后同步回写。
  @Local subs: RuleSubEntry[] = []
  @Local updating: boolean = false
  @Local editUrl: string = ''
  private menu: ContextMenuState = ContextMenuState.getInstance()

  private bindAppBar(): void {
    this.pageBar.apply({
      title: $r('app.string.orig_jf'),
      rightIcon2: $r('app.media.uia_skin_ic_add'),
      rightIcon2Name: 'ic_add',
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
    })
  }

  build() {
    NavDestination() {
      Column() {
        AppBarHeader({ bar: this.pageBar })
        Scroll(this.edgeStretch.scroller) {
          Column() {
            Column() {
              Text($r('app.string.auto_update'))
                .fontSize(15)
                .fontColor($r('app.color.fg'))
                .maxLines(1)
              Text(AUTO_UPDATE_LABELS[this.autoUpdateIndex()])
                .fontSize(12)
                .fontColor($r('app.color.fg_secondary'))
                .maxLines(1)
                .margin({ top: 2 })
            }
            .width('100%')
            .padding({ left: 16, right: 16, top: 20, bottom: 20 })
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
                  // 名称居中省略；标题为空时回退 url 去 scheme
                  Text(this.displayName(sub))
                    .fontSize(15)
                    .fontColor($r('app.color.fg'))
                    .maxLines(1)
                    .textOverflow({ overflow: TextOverflow.Ellipsis })
                    // 名称居中省略（ellipsisMode 需配合 Ellipsis 生效）
                    .ellipsisMode(EllipsisMode.CENTER)
                  // 副标题：「%1$d，%2$s」（规则数 + 相对更新时间）
                  Text(`${sub.ruleCount}，${relativeUpdateTime(sub.lastUpdate)}`)
                    .fontSize(12)
                    .fontColor($r('app.color.fg_secondary'))
                    .maxLines(1)
                    .margin({ top: 2 })
                }
                .alignItems(HorizontalAlign.Start)
                .layoutWeight(1)
                // CheckBox 为纯显示（不可点击/不可聚焦）。
                // ArkUI Checkbox 无法禁用自身点击（设备 dump 中恒 clickable=true，点击仅切视觉不回写数据），
                // 故同 SettingCheckRow 用纯绘制圆点（16dp 圆形）；
                // 交互唯一入口为整行 onClick。
                Circle({ width: 16, height: 16 })
                  .fill(sub.enabled ? $r('app.color.accent') : Color.Transparent)
                  .stroke(sub.enabled ? $r('app.color.accent') : $r('app.color.fg_secondary'))
                  .strokeWidth(2)
              }
              .width('100%')
              // 行内边距 16dp/20dp
              .padding({ left: 16, right: 16, top: 13, bottom: 13 })
              .alignItems(VerticalAlign.Center)
              // 整行单击 → 启用状态取反 + 单项刷新
              .onClick(() => {
                this.toggleSub(sub)
              })
              .id('rule-sub-' + sub.key)
              .gesture(LongPressGesture()
                .onAction(() => {
                  this.showSubMenu(sub)
                }))
            }, (sub: RuleSubEntry) => `${sub.key}-${sub.enabled}-${sub.ruleCount}-${sub.lastUpdate}`)
          }
          .width('100%')
        }
        .attributeModifier(this.edgeStretch)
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
    .gestureModifier(this.pageMotion)
    .translate({ x: this.pageMotion.x })
    .clipShape(this.pageMotion.clip)
    .customTransition(this.pageMotion.transition)
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.pageMotion.attach(ctx, this.getUIContext())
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
    .onBackPressed((): boolean => {
      if (this.menu.visible && this.menu.owner === ContextMenuState.RULE_SUB) {
        this.menu.hideIfOwner(ContextMenuState.RULE_SUB)
        return true
      }
      return false
    })
    .onHidden(() => {
      this.menu.hideIfOwner(ContextMenuState.RULE_SUB)
    })
    .onDisAppear(() => {
      this.pageMotion.detach()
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

  // 标题为空时取 url 去掉 scheme 的前缀（仅用于展示，不改数据）
  private displayName(sub: RuleSubEntry): string {
    if (sub.name !== '') {
      return sub.name
    }
    const url = sub.url
    const cut = url.indexOf('://')
    return cut >= 0 ? url.substring(cut + 3) : url
  }

  private autoUpdateIndex(): number {
    let index = 0
    for (let i = 0; i < AUTO_UPDATE_DAYS.length; i++) {
      if (this.settings.ruleAutoUpdate >= AUTO_UPDATE_DAYS[i]) {
        index = i
      }
    }
    return index
  }

  private pickAutoUpdate(): void {
    this.openList($r('app.string.auto_update'), AUTO_UPDATE_LABELS, (index: number) => {
      this.settings.setRuleAutoUpdate(AUTO_UPDATE_DAYS[index])
    }, this.autoUpdateIndex())
  }

  private showSubMenu(sub: RuleSubEntry): void {
    const ui = this.getUIContext()
    const rect = ui.getComponentUtils().getRectangleById('rule-sub-' + sub.key)
    const x = ui.px2vp(rect.windowOffset.x + rect.size.width)
    const y = ui.px2vp(rect.windowOffset.y + rect.size.height / 2)
    this.menu.show([
      new CtxMenuEntry(0, $r('app.string.ai_preview'), () => this.previewSub(sub), $r('app.media.uia_rule_preview')),
      new CtxMenuEntry(1, $r('app.string.update_btn'), () => this.updateOne(sub), $r('app.media.uia_rule_update')),
      new CtxMenuEntry(2, $r('app.string.edit'), () => this.openUrlDialog(sub), $r('app.media.uia_rule_edit')),
      new CtxMenuEntry(3, $r('app.string.copy_link'), () => this.copyLink(sub), $r('app.media.uia_rule_copy_link')),
      new CtxMenuEntry(4, $r('app.string.delete'), () => {
        const remove = new CtxMenuEntry(5, $r('app.string.delete'), () => this.removeSub(sub), undefined, true)
        this.menu.show([remove], x, y, ContextMenuState.RULE_SUB,
          $r('app.string.delete_confirm_tpl', sub.name || this.hostOf(sub.url)))
      }, $r('app.media.uia_rule_delete'), true)
    ], x, y, ContextMenuState.RULE_SUB)
  }

  // 预览 → 独立预览页（参数 path/title）
  private previewSub(sub: RuleSubEntry): void {
    this.navPathStack.pushPathByName('rulePreview', { 'key': sub.key, 'title': sub.name } as Record<string, string>)
  }

  // 更新单条（toast：开始更新…）
  private updateOne(sub: RuleSubEntry): void {
    const context = this.getUIContext().getHostContext()
    if (context === undefined || this.updating) {
      return
    }
    showViaToastOptions(this.getUIContext(), { message: $r('app.string.orig_a0q')})
    this.updating = true
    RuleSubManager.getInstance().updateSubscription(context, sub).then((result: RuleUpdate) => {
      this.syncFromSettings()
      if (result.changed) {
        this.reloadBlocker()
      }
      showViaToastOptions(this.getUIContext(), { message: $r('app.string.orig_a0k')})
    }).catch((error: BusinessError) => {
      console.error(`update sub failed: ${error.message}`)
      const toastOptions: ViaToastOptions = { message: `规则更新失败：${error.message}` }
      showViaToastOptions(this.getUIContext(), toastOptions)
    }).finally(() => {
      this.updating = false
    })
  }

  // 更新全部已启用（toast：正在开始下载… → 订阅规则更新完成。）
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
    showViaToastOptions(this.getUIContext(), { message: $r('app.string.orig_h3')})
    const manager = RuleSubManager.getInstance()
    let done = 0
    let succeeded = 0
    let changed = false
    for (let i = 0; i < targets.length; i++) {
      const sub = targets[i]
      manager.updateSubscription(context, sub).then((result: RuleUpdate) => {
        changed = result.changed || changed
        this.syncFromSettings()
        succeeded++
      }).catch((error: BusinessError) => {
        console.error(`update sub failed: ${sub.key}, ${error.message}`)
      }).finally(() => {
        done = done + 1
        if (done === targets.length) {
          this.updating = false
          if (changed) {
            this.reloadBlocker()
          }
          const message = succeeded === targets.length
            ? $r('app.string.orig_a0k')
            : `规则更新完成：成功 ${succeeded}/${targets.length}，失败 ${targets.length - succeeded}`
          showViaToastOptions(this.getUIContext(), { message: message})
        }
      })
    }
  }

  // 点击仅切换启用（无自动下载超集行为）
  // 按 key 回查当前值再取反 + 单项刷新，避免闭包持有过期套接字
  private toggleSub(sub: RuleSubEntry): void {
    const current = this.settings.ruleSubscriptions.find((s: RuleSubEntry): boolean => s.key === sub.key)
    const enabled = current !== undefined ? current.enabled : sub.enabled
    this.settings.setRuleSubEnabled(sub.key, !enabled)
    this.syncFromSettings()
    this.reloadBlocker()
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

  // 复制链接（toast：已复制链接）
  private copyLink(sub: RuleSubEntry): void {
    const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, sub.url)
    pasteboard.getSystemPasteboard().setData(data).then(() => {
      showViaToastOptions(this.getUIContext(), { message: $r('app.string.copied_link')})
    })
  }

  private pickToAdd(): void {
    const candidates = RULE_SUB_PRESETS.filter((preset: RuleSubEntry) =>
      !this.settings.ruleSubscriptions.some((sub: RuleSubEntry) => sub.url.toLowerCase() === preset.url.toLowerCase()))
    if (candidates.length === 0) {
      this.openUrlDialog()
      return
    }
    const labels: ResourceStr[] = candidates.map((preset: RuleSubEntry) => preset.name)
    labels.push($r('app.string.ai_custom_label'))
    this.openList($r('app.string.orig_b8'), labels, (index: number) => {
      if (index === candidates.length) {
        this.openUrlDialog()
        return
      }
      const preset = candidates[index]
      this.settings.addRuleSub(preset.name, preset.url)
      this.syncFromSettings()
    })
  }

  private openDialog(content: (close: () => void) => void): void {
    const prompt = this.getUIContext().getPromptAction()
    let id = -1
    const close = (): void => {
      if (id >= 0) {
        prompt.closeCustomDialog(id)
        id = -1
      }
    }
    prompt.openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => content(close),
      isModal: true,
      backgroundColor: ImmersiveLight.hostColor,
      systemMaterial: ImmersiveLight.current?.dialog,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.2)'
    }).then((dialogId: number) => {
      id = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open subscription dialog failed: ${error.message}`)
    })
  }

  private openList(title: ResourceStr, items: ResourceStr[], select: (index: number) => void,
    checked: number = -1): void {
    this.openDialog((close: () => void) => {
      this.ListDialog(title, items, checked, (index: number) => {
        close()
        select(index)
      })
    })
  }

  @Builder
  ListDialog(title: ResourceStr, items: ResourceStr[], checked: number, select: (index: number) => void) {
    ViaListDialog({ title: title, items: items, isRadio: checked >= 0, checkedIndex: checked, onSelect: select })
  }

  private openUrlDialog(sub?: RuleSubEntry): void {
    this.editUrl = sub?.url ?? 'https://'
    this.openDialog((close: () => void) => {
      this.UrlDialog(sub === undefined ? $r('app.string.orig_b8') : $r('app.string.orig_hd'), close, () => {
        const url = this.editUrl.trim()
        if (!/^https?:\/\/[^\s/?#]+(?:[/?#]\S*)?$/i.test(url)) {
          showViaToastOptions(this.getUIContext(), { message: $r('app.string.orig_a0z') })
          return
        }
        const subs = this.settings.ruleSubscriptions
        if (subs.some((entry: RuleSubEntry) => entry.url.toLowerCase() === url.toLowerCase())) {
          showViaToastOptions(this.getUIContext(), { message: $r('app.string.orig_jd') })
          return
        }
        if (sub === undefined) {
          this.settings.addRuleSub(this.hostOf(url), url)
        } else {
          const current = subs.find((entry: RuleSubEntry) => entry.key === sub.key)
          if (current !== undefined) {
            current.url = url
            this.settings.saveRuleSubs()
            this.reloadBlocker()
          }
        }
        this.syncFromSettings()
        close()
      })
    })
  }

  private hostOf(url: string): string {
    return url.substring(url.indexOf('://') + 3).split(/[/?#]/)[0]
  }

  @Builder
  UrlDialog(title: ResourceStr, close: () => void, confirm: () => void) {
    ViaStandardDialog({ systemBacked: true, title: title, actions: dialogActions(close, confirm) }) {
      ViaDialogInput({
        inputText: this.editUrl,
        placeholderText: $r('app.string.bookmark_url_hint'),
        onInput: (value: string): void => {
          this.editUrl = value
        }
      })
    }
  }
}

@Builder
export function SettingsRuleSubPageBuilder() {
  SettingsRuleSubPage()
}
