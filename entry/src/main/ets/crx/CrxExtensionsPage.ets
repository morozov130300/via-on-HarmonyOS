import { picker } from '@kit.CoreFileKit'
import { AppSettings } from '../common/Settings'
import { CrxArchive, readCrxFile } from './CrxArchive'
import { CrxExtension } from './CrxExtension'
import { CrxStore } from './CrxStore'
import { EdgeStretch } from '../common/EdgeStretch'
import { SettingsPageMotion } from '../common/SettingsEdgeBack'
import { AppBar, AppBarHeader } from '../components/AppBar'
import { SettingCheckRow, SettingNavRow } from '../components/SettingRows'
import { CrxHost } from './CrxHost'
import { showViaConfirm } from '../components/ViaConfirmDialog'
import { showViaToastOptions } from '../components/ViaToast'

@ComponentV2
export struct CrxExtensionsPage {
  private stack: NavPathStack = new NavPathStack()
  private motion: SettingsPageMotion = new SettingsPageMotion()
  private pageBar: AppBar = new AppBar()
  private readonly edge: EdgeStretch = new EdgeStretch(this.getUIContext())
  @Local store: CrxStore = CrxStore.getInstance()
  @Local busy: boolean = false
  @Local popup: CrxExtension | null = null
  private disposed: boolean = false

  private bindBar(): void {
    this.pageBar.apply({
      title: this.popup?.name ?? $r('app.string.crx_extensions'),
      onBack: (): void => {
        if (!this.closePopup()) {
          this.stack.pop()
        }
      }
    })
  }

  private closePopup(): boolean {
    if (this.popup === null) {
      return false
    }
    this.popup = null
    this.bindBar()
    return true
  }

  private text(res: Resource): string {
    return this.getUIContext().getHostContext()?.resourceManager.getStringSync(res.id) ?? ''
  }

  private report(res: Resource): void {
    if (!this.disposed) {
      showViaToastOptions(this.getUIContext(), { message: res })
    }
  }

  private change(action: () => void): void {
    try {
      action()
      this.report($r('app.string.crx_changed'))
    } catch (_) {
      this.report($r('app.string.crx_save_failed'))
    }
  }

  private summary(ext: CrxExtension): string {
    const features: string[] = []
    if (ext.scripts.length) {
      features.push(this.text($r('app.string.crx_content')) + ' × ' + ext.scripts.length.toString())
    }
    if (ext.background) {
      features.push(this.text($r('app.string.crx_background')))
    }
    if (ext.popup) {
      features.push(this.text($r('app.string.crx_popup_label')))
    }
    if (ext.storage) {
      features.push(this.text($r('app.string.crx_storage')))
    }
    if (ext.rules.count) {
      features.push(this.text($r('app.string.crx_rules')) + ' × ' + ext.rules.count.toString())
    }
    return features.join(' · ')
  }

  private details(ext: CrxExtension): string {
    const lines: string[] = [ext.name + '  ' + ext.manifest.version, ext.id, this.summary(ext),
      this.text($r('app.string.crx_permissions')) + '\n' +
        (Array.from(ext.access).join('\n') || this.text($r('app.string.crx_none')))]
    if (ext.unsupported.size) {
      lines.push(this.text($r('app.string.crx_partial')) + '\n' + Array.from(ext.unsupported).join(', '))
    }
    if (ext.rules.skipped > 0) {
      lines.push(this.text($r('app.string.crx_skipped')) + ' × ' + ext.rules.skipped.toString())
    }
    lines.push(this.text($r('app.string.crx_limits')), this.text($r('app.string.crx_notice')))
    return lines.join('\n\n')
  }

  private async importFile(): Promise<void> {
    if (this.busy || this.store.loading || !AppSettings.getInstance().crxEnabled) {
      return
    }
    this.busy = true
    try {
      const files = await new picker.DocumentViewPicker().select({ fileSuffixFilters: ['.crx'], maxSelectNumber: 1 })
      if (!files.length || this.disposed) {
        return
      }
      const data = await readCrxFile(files[0])
      const ext = new CrxExtension(await CrxArchive.open(data))
      if (this.disposed || !AppSettings.getInstance().crxEnabled) {
        return
      }
      const old = this.store.get(ext.id)
      const title = old ? $r('app.string.crx_update') : $r('app.string.crx_install')
      const previous = old ? old.name + '  ' + old.manifest.version + ' →\n' : ''
      showViaConfirm(this.getUIContext(), {
        title: title, message: previous + this.details(ext),
        primaryButton: { value: $r('app.string.cancel') },
        secondaryButton: {
          value: title,
          action: (): void => this.change((): void => this.store.install(ext, data))
        }
      })
    } catch (err) {
      const reason = (err as Error).message
      const errors: Record<string, Resource> = {
        'signature': $r('app.string.crx_signature'), 'size': $r('app.string.crx_size'),
        'format': $r('app.string.crx_format'), 'unsupported': $r('app.string.crx_unsupported')
      }
      this.report(errors[reason] ?? $r('app.string.crx_invalid'))
    } finally {
      this.busy = false
    }
  }

  private showDetails(ext: CrxExtension): void {
    showViaConfirm(this.getUIContext(), {
      title: $r('app.string.crx_details'), message: this.details(ext),
      primaryButton: { value: $r('app.string.remove'), action: (): void => this.confirmRemove(ext) },
      secondaryButton: { value: $r('app.string.confirm') }
    })
  }

  private confirmRemove(ext: CrxExtension): void {
    showViaConfirm(this.getUIContext(), {
      title: $r('app.string.crx_remove'), message: ext.name + '\n' + ext.id,
      primaryButton: { value: $r('app.string.cancel') },
      secondaryButton: {
        value: $r('app.string.remove'),
        action: (): void => this.change((): void => this.store.remove(ext))
      }
    })
  }

  build() {
    NavDestination() {
      Column() {
        AppBarHeader({ bar: this.pageBar })
        if (this.popup !== null) {
          CrxHost({ extension: this.popup, onClose: (): void => { this.closePopup() } })
            .width('100%')
            .layoutWeight(1)
        } else {
          Scroll(this.edge.scroller) {
            Column() {
              SettingNavRow({
                rowLabel: (this.busy || this.store.loading) ? $r('app.string.crx_busy') : $r('app.string.crx_import'),
                rowIcon: $r('app.media.uia_skin_ic_folder_open'),
                rowDesc: $r('app.string.crx_hint'),
                onTapRow: (): void => { this.importFile() }
              })
              if (this.store.failed > 0) {
                SettingNavRow({ rowLabel: $r('app.string.crx_restore_failed'),
                  onTapRow: (): void => { this.importFile() } })
              }
              ForEach(this.store.items, (ext: CrxExtension) => {
                SettingCheckRow({
                  rowLabel: ext.name, rowDesc: ext.manifest.version + ' · MV' + ext.manifest.manifest_version.toString(),
                  isChecked: ext.enabled, onCheckRow: (on: boolean): void => {
                    this.change((): void => this.store.toggle(ext, on))
                  }
                })
                if (ext.enabled && ext.popup !== '') {
                  SettingNavRow({
                    rowLabel: $r('app.string.crx_popup'),
                    onTapRow: (): void => {
                      this.popup = ext
                      this.bindBar()
                    }
                  })
                }
                SettingNavRow({
                  rowLabel: $r('app.string.crx_details'), rowDesc: this.summary(ext),
                  onTapRow: (): void => this.showDetails(ext)
                })
              }, (ext: CrxExtension): string => ext.session)
            }
            .width('100%')
          }
          .attributeModifier(this.edge)
          .align(Alignment.Top)
          .width('100%')
          .layoutWeight(1)
        }
      }
      .width('100%')
      .height('100%')
    }
    .backgroundColor(AppSettings.getInstance().isShowSettingsBackground() ? Color.Transparent : $r('app.color.page_bg'))
    .hideTitleBar(true)
    .gestureModifier(this.motion)
    .translate({ x: this.motion.x })
    .clipShape(this.motion.clip)
    .customTransition(this.motion.transition)
    .onReady((ctx: NavDestinationContext): void => {
      this.stack = ctx.pathStack
      this.motion.attach(ctx, this.getUIContext())
      this.bindBar()
    })
    .onBackPressed((): boolean => this.closePopup())
    .onDisAppear((): void => {
      this.disposed = true
      this.motion.detach()
    })
  }
}

@Builder
export function CrxExtensionsPageBuilder() {
  CrxExtensionsPage()
}
