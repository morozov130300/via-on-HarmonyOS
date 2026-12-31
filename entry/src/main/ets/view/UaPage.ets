import { ImmersiveLight } from '../common/ImmersiveLight'
import { EdgeStretch } from '../common/EdgeStretch'
import { consumeSearchTarget, SearchTargetHost } from '../common/SettingsSearchLocator'
import { AppSettings } from '../common/Settings'
import { UA_TABLE, UaDef, uaByKey, CustomUaEntry } from '../common/UaTable'
import { SettingNavRow, SettingRadioRow, SettingCheckRow } from '../components/SettingRows'
import { AppBar, AppBarHeader } from '../components/AppBar'
import { BusinessError } from '@kit.BasicServicesKit'
import { computeDialogWidthVp } from '../components/UiaDialogCard'
import { SettingsPageMotion } from '../common/SettingsEdgeBack'
import { ViaStandardDialog, dialogSelectionItems } from '../components/ViaStandardDialog'
import { ViaListDialog } from '../components/ViaListDialog'
import { showViaToast } from '../components/ViaToast'

// 浏览器标识列表支持单选，长按自定义标识可编辑或删除。
@ComponentV2
export struct UaPage {
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private pageMotion: SettingsPageMotion = new SettingsPageMotion()
  private pageBar: AppBar = new AppBar()
  // 电脑模式下的浏览器标识居中单选弹窗（点击即生效并关闭）
  @Local desktopDialogId: number = -1
  @Local desktopOptions: string[] = []
  @Local desktopChecked: number = -1

  private bindAppBar(): void {
    this.pageBar.apply({
      title: $r('app.string.browser_ua'),
      rightIcon: $r('app.media.uia_skin_ic_add'),
      rightIconName: 'ic_add',
      onBack: () => {
        this.navPathStack.pop()
      },
      onRight: () => {
        this.navPathStack.pushPathByName('uaEditPage', 'new', true)
      }
    })
  }

  private scroller: Scroller = new Scroller()
  private readonly edgeStretch: EdgeStretch = new EdgeStretch(this.getUIContext(), { scroller: this.scroller })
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

  // 高亮：18dp 圆角矩形，颜色随主题亮暗（base/dark 双色资源）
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
    consumeSearchTarget(this.getUIContext(), params, host, 'searchScroll_UaPage', 'searchRoot_UaPage')
  }

  build() {
    NavDestination() {
      Column() {
        AppBarHeader({ bar: this.pageBar })
        Scroll(this.scroller) {
          Column() {
            ForEach(UA_TABLE, (def: UaDef) => {
              SettingRadioRow({
                rowLabel: def.label,
                isSelected: this.settings.uaKey === def.key,
                compact: false,
                onTapRow: () => {
                  this.settings.setUaKey(def.key)
                  showViaToast(this.getUIContext(), `已设置 浏览器标识 为 ${def.label}`,
                    $r('app.media.uia_skin_ic_menu_useragent'))
                }
              })
            }, (def: UaDef) => def.key)

            ForEach(this.settings.customUaList, (entry: CustomUaEntry) => {
              SettingRadioRow({
                rowLabel: entry.title,
                isSelected: this.isCustomSelected(entry),
                compact: false,
                onTapRow: () => {
                  this.settings.setCustomUa(entry.ua)
                  this.settings.setUaKey('custom')
                  showViaToast(this.getUIContext(), `已设置 浏览器标识 为 ${entry.title}`,
                    $r('app.media.uia_skin_ic_menu_useragent'))
                },
                onLongPressRow: () => {
                  this.showCustomMenu(entry)
                }
              })
            }, (entry: CustomUaEntry) => entry.title)

            Text($r('app.string.advanced'))
              .fontSize(12)
              .fontWeight(FontWeight.Bold)
              .fontColor($r('app.color.fg_secondary'))
              .width('100%')
              .padding({ left: 16, top: 12, right: 16, bottom: 4 })

            SettingNavRow({
              rowLabel: $r('app.string.orig_a12'), searchId: 'ssi_w7_1',
              rowValue: this.desktopUaLabel(),
              secondaryTextSpacing: 0,
              onTapRow: () => {
                this.pickDesktopUa()
              }
            })
            SettingCheckRow({
              rowLabel: $r('app.string.orig_a13'), searchId: 'ssi_w7_2',
              rowDesc: $r('app.string.orig_a14'),
              labelFontSize: 14,
              secondaryTextSpacing: 0,
              isChecked: this.settings.simplifyUa,
              onCheckRow: (isOn: boolean) => {
                this.settings.setSimplifyUa(isOn)
              }
            })
          }
          .width('100%')
        }
        .attributeModifier(this.edgeStretch)
        .width('100%')
        .layoutWeight(1)
        .align(Alignment.Top)
.id('searchScroll_UaPage')
      }
      .width('100%')
      .height('100%')
    }
    .backgroundColor($r('app.color.page_bg'))
    .hideTitleBar(true)
    .gestureModifier(this.pageMotion)
    .id('searchRoot_UaPage')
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

  private isCustomSelected(entry: CustomUaEntry): boolean {
    return this.settings.uaKey === 'custom' && this.settings.customUa === entry.ua
  }

  // 电脑模式可使用默认、Windows、macOS 和自定义标识。
  private desktopCandidates(): Array<UaDef | CustomUaEntry> {
    const subsetKeys: string[] = ['default', 'win_chrome', 'win_ie11', 'mac']
    const list: Array<UaDef | CustomUaEntry> = []
    for (let i = 0; i < UA_TABLE.length; i++) {
      if (subsetKeys.indexOf(UA_TABLE[i].key) >= 0) {
        list.push(UA_TABLE[i])
      }
    }
    for (let i = 0; i < this.settings.customUaList.length; i++) {
      list.push(this.settings.customUaList[i])
    }
    return list
  }

  private desktopUaLabel(): string {
    if (this.settings.desktopUaKey === 'custom') {
      const found = this.settings.customUaList.find((e: CustomUaEntry): boolean => e.ua === this.settings.desktopCustomUa)
      if (found !== undefined) {
        return found.title
      }
      return ''
    }
    const def = uaByKey(this.settings.desktopUaKey)
    if (def !== null) {
      return def.label
    }
    return UA_TABLE[3].label
  }

  // 电脑模式单选弹窗，选中后立即生效。
  private pickDesktopUa(): void {
    const candidates = this.desktopCandidates()
    const options: string[] = []
    let checked = -1
    for (let i = 0; i < candidates.length; i++) {
      const item = candidates[i]
      if (item instanceof CustomUaEntry) {
        options.push(item.title)
      } else {
        options.push((item as UaDef).label)
      }
      if (item instanceof CustomUaEntry) {
        if (this.settings.desktopUaKey === 'custom' && this.settings.desktopCustomUa === item.ua) {
          checked = i
        }
      } else if (this.settings.desktopUaKey === (item as UaDef).key) {
        checked = i
      }
    }
    this.desktopOptions = options
    this.desktopChecked = checked
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.DesktopUaDialog()
      },
      isModal: true,
      backgroundColor: ImmersiveLight.hostColor,
      systemMaterial: ImmersiveLight.current?.dialog,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.desktopDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open desktop ua dialog failed: ${error.message}`)
    })
  }

  @Builder
  DesktopUaDialog() {
    ViaStandardDialog({
      systemBacked: true,
      title: $r('app.string.orig_a12'),
      selectable: true,
      items: dialogSelectionItems(this.desktopOptions, this.desktopChecked, (index: number): void => {
        const candidates = this.desktopCandidates()
        if (index >= 0 && index < candidates.length) {
          const item = candidates[index]
          if (item instanceof CustomUaEntry) {
            this.settings.setDesktopUaKey('custom')
            this.settings.setDesktopCustomUa(item.ua)
          } else {
            this.settings.setDesktopUaKey((item as UaDef).key)
          }
        }
        this.closeDesktopUaDialog()
      })
    })
  }

  private closeDesktopUaDialog(): void {
    if (this.desktopDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.desktopDialogId)
    this.desktopDialogId = -1
  }

  // 长按自定义 UA → [编辑, 删除]（无标题纯文本列表）
  private showCustomMenu(entry: CustomUaEntry): void {
    this.menuItems = [$r('app.string.edit'), $r('app.string.delete')]
    this.menuOnSelect = (index: number): void => {
      this.closeMenuDialog()
      if (index === 0) {
        this.navPathStack.pushPathByName('uaEditPage', entry.title, true)
      } else {
        this.removeCustom(entry)
      }
    }
    this.openMenuDialog()
  }

  // ---- 列表弹窗共享状态（本页仅一处菜单，单实例即可）----
  @Local menuItems: ResourceStr[] = []
  private menuOnSelect: (index: number) => void = (index: number) => {}
  private menuDialogId: number = -1

  private openMenuDialog(): void {
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.MenuDialog()
      },
      isModal: true,
      backgroundColor: ImmersiveLight.hostColor,
      systemMaterial: ImmersiveLight.current?.dialog,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.menuDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open custom ua menu dialog failed: ${error.message}`)
    })
  }

  @Builder
  MenuDialog() {
    ViaListDialog({
      items: this.menuItems,
      onSelect: (index: number): void => {
        this.menuOnSelect(index)
      }
    })
  }

  private closeMenuDialog(): void {
    if (this.menuDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.menuDialogId)
    this.menuDialogId = -1
  }

  // 删除自定义；若为当前选中项则回退到列表首项（默认）
  private removeCustom(entry: CustomUaEntry): void {
    const wasSelected = this.isCustomSelected(entry)
    this.settings.removeCustomUaEntry(entry.title)
    if (wasSelected) {
      this.settings.setCustomUa('')
      this.settings.setUaKey('default')
    }
  }
}

@Builder
export function UaPageBuilder() {
  UaPage()
}
