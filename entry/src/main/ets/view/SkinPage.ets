import { EdgeStretch } from '../common/EdgeStretch'
import { showViaToastOptions } from '../components/ViaToast'
import { showViaConfirm } from '../components/ViaConfirmDialog'
import { common } from '@kit.AbilityKit'
import { picker } from '@kit.CoreFileKit'
import { BusinessError } from '@kit.BasicServicesKit'
import { AppSettings } from '../common/Settings'
import { SkinEntry, SkinStore } from '../common/SkinStore'
import { AppBar, AppBarHeader } from '../components/AppBar'
import { SettingsPageMotion } from '../common/SettingsEdgeBack'
import { SettingRadioRow } from '../components/SettingRows'

// 「皮肤」页
// 列表 = 首项默认（u.fd「默认」）+ mb.b 皮肤库（skins 目录，按修改时间降序）；
// 单击：写 skin 键 + 弹「皮肤已变更」确认框 → 确认冷重启；
// 长按非默认 k3 → 删除确认框（u.x「删除」/u.g3「你确定删除 %1$s 吗？」）→ g3：删目录，删中当前则 t3("")；
// appbar 右侧 + 按钮 → 文件选择器（application/zip），失败 toast「加载皮肤失败」
@ComponentV2
export struct SkinPage {
  private readonly edgeStretch: EdgeStretch = new EdgeStretch(this.getUIContext())
  private settings: AppSettings = AppSettings.getInstance()
  private store: SkinStore = SkinStore.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private pageMotion: SettingsPageMotion = new SettingsPageMotion()
  private pageBar: AppBar = new AppBar()

  @Local entries: SkinEntry[] = []
  @Local current: string = ''

  private getContextCtx(): common.Context {
    return this.getUIContext().getHostContext() as common.Context
  }

  private reload(): void {
    this.entries = this.store.list(this.getContextCtx())
    this.current = this.settings.skin
  }

  private bindAppBar(): void {
    this.pageBar.apply({
      title: $r('app.string.orig_uf'),
      rightIcon2: $r('app.media.uia_skin_ic_help'),
      rightIcon2Name: 'ic_help',
      rightIcon2Desc: $r('app.string.orig_k9'),
      onRight2: () => {
        this.navPathStack.pushPathByName('skinHelp', '', true)
      },
      rightIcon: $r('app.media.uia_skin_ic_add'),
      rightIconName: 'ic_add',
      onBack: () => {
        this.navPathStack.pop()
      },
      onRight: () => {
        this.pickSkin()
      }
    })
  }

  // 文件选择器（application/zip）
  private pickSkin(): void {
    try {
      const docPicker = new picker.DocumentViewPicker(this.getContextCtx())
      const options = new picker.DocumentSelectOptions()
      options.maxSelectNumber = 1
      options.fileSuffixFilters = ['.zip']
      docPicker.select(options).then((uris: Array<string>) => {
        if (uris.length > 0) {
          this.importSkin(uris[0])
        }
      }).catch((error: BusinessError) => {
        console.error(`pick skin failed: ${error.message}`)
      })
    } catch (error) {
      console.error('pick skin failed')
    }
  }

  // 导入，失败 toast「导入失败」
  private importSkin(uri: string): void {
    this.store.importFromUri(this.getContextCtx(), uri).then((name: string | null) => {
      if (name === null) {
        this.toast('加载皮肤失败')
        return
      }
      this.reload()
    })
  }

  // 选中皮肤（写 skin 键）+ 弹确认框，确认冷重启
  private selectSkin(entry: SkinEntry): void {
    if (entry.name === this.current) {
      return
    }
    this.settings.setSkin(entry.name)
    this.current = entry.name
    this.showApplyDialog()
  }

  private showApplyDialog(): void {
    showViaConfirm(this.getUIContext(), {
      title: $r('app.string.orig_uc'),
      message: $r('app.string.orig_s2'),
      primaryButton: {
        value: $r('app.string.cancel'),
        action: () => {
        }
      },
      secondaryButton: {
        value: $r('app.string.orig_er'),
        action: () => {
          const context = this.getUIContext().getHostContext() as common.UIAbilityContext
          try {
            this.store.restartApp(context)
          } catch {
            this.toast('请重新启动应用以应用皮肤')
          }
        }
      }
    })
  }

  // 长按删除确认（默认项不响应）：「这将删除 %1$s。」，单按钮「删除」
  private confirmDelete(entry: SkinEntry): void {
    if (entry.name === '') {
      return
    }
    showViaConfirm(this.getUIContext(), {
      message: $r('app.string.delete_confirm_tpl', entry.name),
      confirm: {
        value: $r('app.string.delete'),
        action: () => {
          this.deleteSkin(entry)
        }
      }
    })
  }

  // 删除目录；若删中当前皮肤则重置默认并再次弹「皮肤已变更」
  private deleteSkin(entry: SkinEntry): void {
    if (!this.store.remove(this.getContextCtx(), entry.name)) {
      return
    }
    if (this.current === entry.name) {
      this.settings.setSkin('')
      this.current = ''
      this.showApplyDialog()
    }
    this.reload()
  }

  aboutToAppear(): void {
    this.reload()
  }

  private toast(message: string): void {
    showViaToastOptions(this.getUIContext(), { message: message})
  }

  build() {
    NavDestination() {
      Column() {
        AppBarHeader({ bar: this.pageBar })
        List({ scroller: this.edgeStretch.scroller }) {
          // 首项固定默认
          ListItem() {
            SettingRadioRow({
              rowLabel: $r('app.string.skin_default'),
              isSelected: this.current === '',
              onTapRow: () => {
                this.selectSkin(new SkinEntry('', 0))
              }
            })
          }
          ForEach(this.entries, (entry: SkinEntry) => {
            ListItem() {
              SettingRadioRow({
                rowLabel: entry.name,
                isSelected: this.current === entry.name,
                onTapRow: () => {
                  this.selectSkin(entry)
                },
                onLongPressRow: () => {
                  this.confirmDelete(entry)
                }
              })
            }
          }, (entry: SkinEntry) => entry.name)
        }
        .attributeModifier(this.edgeStretch)
        .width('100%')
        .layoutWeight(1)
        .divider({ strokeWidth: 0.5, color: $r('app.color.appbar_divider'), startMargin: 16, endMargin: 16 })
      }
      .width('100%')
      .height('100%')
    }
    .backgroundColor($r('app.color.page_bg'))
    .gestureModifier(this.pageMotion)
    .hideTitleBar(true)
    .translate({ x: this.pageMotion.x })
    .clipShape(this.pageMotion.clip)
    .customTransition(this.pageMotion.transition)
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.pageMotion.attach(ctx, this.getUIContext())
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
}

@Builder
export function SkinPageBuilder() {
  SkinPage()
}
