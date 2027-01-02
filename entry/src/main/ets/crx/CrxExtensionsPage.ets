import { picker } from '@kit.CoreFileKit'
import { AppSettings } from '../common/Settings'
import { CrxArchive, readCrxFile } from './CrxArchive'
import { CrxExtension, CrxPreferences, RegisteredScript } from './CrxExtension'
import { CrxStore } from './CrxStore'
import { EdgeStretch } from '../common/EdgeStretch'
import { SettingsPageMotion } from '../common/SettingsEdgeBack'
import { AppBar, AppBarHeader } from '../components/AppBar'
import { SettingNavRow } from '../components/SettingRows'
import { CrxHost, CrxIcon } from './CrxHost'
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
  @Local selectedExt: CrxExtension | null = null
  @Local inspect: boolean = false
  @Local optionsPage: boolean = false
  @Local input: string = ''
  private disposed: boolean = false

  private bindBar(): void {
    this.pageBar.apply({
      title: this.popup?.name ?? this.selectedExt?.name ?? $r('app.string.crx_extensions'),
      onBack: (): void => {
        if (!this.closePopup()) {
          this.stack.pop()
        }
      }
    })
  }

  private closePopup(): boolean {
    if (this.popup) {
      this.popup = null
    } else if (this.inspect) {
      this.inspect = false
    } else if (this.selectedExt) {
      this.selectedExt = null
      this.input = ''
    } else {
      return false
    }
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

  private change(action: () => void, notifySuccess: boolean = true): void {
    try {
      action()
      if (notifySuccess) {
        this.report($r('app.string.crx_changed'))
      }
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
    this.selectedExt = ext
    this.bindBar()
  }

  private open(ext: CrxExtension, options: boolean): void {
    this.optionsPage = options
    this.popup = ext
    this.bindBar()
  }

  private configure(ext: CrxExtension, update: (prefs: CrxPreferences) => void): void {
    this.change((): void => this.store.configureExtension(ext, update), false)
  }

  private permission(name: string): string {
    const labels: Record<string, Resource> = {
      'history': $r('app.string.crxm_history'),
      'notifications': $r('app.string.crxm_notifications'),
      'cookies': $r('app.string.crxm_cookies'),
      'clipboardWrite': $r('app.string.crxm_clipboardwrite'),
      'clipboardRead': $r('app.string.crxm_clipboardread'),
      'storage': $r('app.string.crxm_storage'),
      'activeTab': $r('app.string.crxm_activetab'),
      'scripting': $r('app.string.crxm_scripting'),
      'alarms': $r('app.string.crxm_alarms'),
      'userScripts': $r('app.string.crxm_userscripts')
    }
    return Object.keys(labels).includes(name) ? this.text(labels[name]) : name
  }

  private addSite(ext: CrxExtension): void {
    const site = this.input.trim().toLowerCase().replace(/^https?:\/\//, '').replace(/\/$/, '')
    if (!/^[a-z0-9-]+(\.[a-z0-9-]+)*(:\d{1,5})?$/.test(site)) {
      this.report($r('app.string.crxm_invalidsite'))
      return
    }
    if (!ext.prefs.sites.includes(site)) {
      this.configure(ext, (prefs: CrxPreferences): void => { prefs.sites.push(site) })
    }
    this.input = ''
  }

  @Builder
  private Power(ext: CrxExtension) {
    Toggle({ type: ToggleType.Switch, isOn: ext.enabled })
      .selectedColor($r('app.color.accent'))
      .accessibilityText(ext.name)
      .onChange((on: boolean): void => this.change((): void => this.store.toggle(ext, on), false))
  }

  @Builder
  private Card(ext: CrxExtension) {
    Column({ space: 10 }) {
      Row({ space: 14 }) {
        CrxIcon({ extension: ext })
        Column({ space: 5 }) {
          Text(ext.name + '  ' + ext.manifest.version)
            .fontWeight(FontWeight.Medium).fontColor($r('app.color.fg')).fontSize(16)
            .maxLines(1).textOverflow({ overflow: TextOverflow.Ellipsis })
          Text(ext.description || this.summary(ext))
            .fontSize(14).fontColor($r('app.color.fg_secondary')).maxLines(2)
            .textOverflow({ overflow: TextOverflow.Ellipsis }).height(40)
        }.layoutWeight(1).alignItems(HorizontalAlign.Start)
      }.width('100%').alignItems(VerticalAlign.Top)
        .onClick((): void => this.showDetails(ext))
      Column({ space: 4 }) {
        Text('ID: ' + ext.id).fontSize(12).fontColor($r('app.color.fg_secondary'))
          .maxLines(1).minFontSize(9).maxFontSize(12).copyOption(CopyOptions.LocalDevice)
        Text(this.text($r('app.string.crxm_inspect')) + ' · ' +
          (ext.running.join(', ') || this.text($r('app.string.crxm_idle'))))
          .fontSize(13).fontColor($r('app.color.accent')).maxLines(1)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
          .decoration({ type: TextDecorationType.Underline })
          .onClick((): void => {
            this.showDetails(ext)
            this.inspect = true
          })
      }.width('100%').alignItems(HorizontalAlign.Start)
      Row({ space: 8 }) {
        Button($r('app.string.crxm_detail')).fontSize(14).height(35)
          .backgroundColor(Color.Transparent).fontColor($r('app.color.accent'))
          .border({ width: 1, color: $r('app.color.accent'), radius: 18 })
          .onClick((): void => this.showDetails(ext))
        Button($r('app.string.remove')).fontSize(14).height(35)
          .backgroundColor(Color.Transparent).fontColor($r('app.color.accent'))
          .border({ width: 1, color: $r('app.color.accent'), radius: 18 })
          .onClick((): void => this.confirmRemove(ext))
        Blank()
        this.Power(ext)
      }.width('100%')
    }.padding(16).borderRadius(12).width('100%').backgroundColor($r('app.color.surface'))
      .shadow({ radius: 5, color: '#18000000', offsetY: 2 })
  }

  @Builder
  private Info(label: ResourceStr, value: string) {
    Column({ space: 5 }) {
      Text(label).fontSize(16).fontColor($r('app.color.fg'))
      Text(value || this.text($r('app.string.crx_none'))).fontSize(14).fontColor($r('app.color.fg_secondary'))
        .copyOption(CopyOptions.LocalDevice)
    }.alignItems(HorizontalAlign.Start).width('100%').padding(16)
    Divider().color($r('app.color.divider'))
  }

  @Builder
  private SwitchRow(label: ResourceStr, checked: boolean, action: (value: boolean) => void, hint: ResourceStr = '') {
    Row({ space: 12 }) {
      Column({ space: 4 }) {
        Text(label).fontSize(16).fontColor($r('app.color.fg'))
        if (hint !== '') {
          Text(hint).fontSize(14).fontColor($r('app.color.fg_secondary'))
        }
      }.layoutWeight(1).alignItems(HorizontalAlign.Start)
      Toggle({ type: ToggleType.Switch, isOn: checked }).onChange(action).accessibilityText(typeof label === 'string' ? label : this.text(label))
    }.padding(16).width('100%')
    Divider().color($r('app.color.divider'))
  }

  @Builder
  private ErrorSwitch(ext: CrxExtension) {
    this.SwitchRow($r('app.string.crxm_errors'), ext.prefs.errors, (value: boolean): void => {
      this.configure(ext, (prefs: CrxPreferences): void => { prefs.errors = value })
    })
  }

  @Builder
  private Inspector(ext: CrxExtension) {
    this.Info($r('app.string.crxm_current'), ext.running.join('\n') || this.text($r('app.string.crxm_idle')))
    if (ext.background) {
      this.Info($r('app.string.crx_background'), ext.background + '\n' +
        (ext.manifest.background?.service_worker ?? ext.manifest.background?.scripts?.join('\n') ?? ''))
    }
    this.ErrorSwitch(ext)
    if (ext.prefs.errors) {
      this.Info($r('app.string.crxm_logs'), ext.logs.join('\n') || this.text($r('app.string.crxm_empty')))
    }
  }

  @Builder
  private Manage(ext: CrxExtension) {
    Row({ space: 12 }) {
      CrxIcon({ extension: ext, iconSize: 30 })
      Text(ext.enabled ? $r('app.string.crxm_enabled') : $r('app.string.crxm_disabled'))
        .fontColor($r('app.color.accent')).layoutWeight(1)
      this.Power(ext)
    }.width('100%').padding(16)
    this.Info($r('app.string.crxm_desc'), ext.description || this.summary(ext))
    this.Info($r('app.string.crxm_version'), ext.manifest.version)
    this.Info($r('app.string.crxm_bytes'), (ext.archive.size / 1048576).toFixed(2) + ' MB')
    this.Info('ID', ext.id)
    SettingNavRow({ rowLabel: $r('app.string.crxm_inspect'),
      rowDesc: ext.running.join(', ') || this.text($r('app.string.crxm_idle')),
      onTapRow: (): void => { this.inspect = true } })
    this.Info($r('app.string.crxm_rights'), (ext.manifest.permissions ?? []).map((p: string): string =>
      this.permission(p)).join('\n'))
    this.Info($r('app.string.crxm_sites'), Array.from(new Set<string>(
      Array.from(ext.access).concat(ext.origins()))).join('\n'))
    Row() {
      Select([{ value: this.text($r('app.string.crxm_all')) }, { value: this.text($r('app.string.crxm_some')) },
        { value: this.text($r('app.string.crxm_click')) }])
        .selected(ext.prefs.mode)
        .value(this.text(ext.prefs.mode === 0 ? $r('app.string.crxm_all') :
          ext.prefs.mode === 1 ? $r('app.string.crxm_some') : $r('app.string.crxm_click')))
        .onSelect((i: number): void => this.configure(ext, (prefs: CrxPreferences): void => { prefs.mode = i }))
    }.width('100%').padding(12)
    if (ext.prefs.mode === 1) {
      Row() {
        TextInput({ text: this.input, placeholder: 'example.org' }).layoutWeight(1)
          .onChange((s: string): void => { this.input = s })
        Button($r('app.string.crxm_add')).onClick((): void => this.addSite(ext))
      }.padding(12)
      ForEach(ext.prefs.sites, (site: string) => {
        Row() {
          Text(site).layoutWeight(1).fontColor($r('app.color.fg'))
          Button($r('app.string.remove')).onClick((): void => this.configure(ext, (prefs: CrxPreferences): void => {
            prefs.sites = prefs.sites.filter((s: string): boolean => s !== site)
          }))
        }.padding(12)
      }, (site: string): string => site)
    }
    Text($r('app.string.crxm_reload')).fontSize(13).fontColor($r('app.color.fg_secondary')).padding(16)
    Text($r('app.string.crxm_optional')).fontColor($r('app.color.fg')).padding(16)
    ForEach((ext.manifest.optional_permissions ?? []).concat(ext.manifest.optional_host_permissions ?? []),
      (p: string) => {
        if (['storage', 'activeTab', 'alarms', 'scripting', 'userScripts'].includes(p) ||
          p.includes('://') || p === '<all_urls>') {
          this.SwitchRow(this.permission(p), ext.prefs.grants.includes(p), (on: boolean): void =>
            this.configure(ext, (prefs: CrxPreferences): void => {
              prefs.grants = prefs.grants.filter((item: string): boolean => item !== p)
              if (on) {
                prefs.grants.push(p)
              }
            }))
        } else {
          this.Info(this.permission(p), this.text($r('app.string.crxm_unsupported')))
        }
      }, (p: string): string => p)
    if (ext.permissions().includes('userScripts')) {
      this.SwitchRow($r('app.string.crxm_users'), ext.prefs.users, (value: boolean): void => {
        this.configure(ext, (prefs: CrxPreferences): void => { prefs.users = value })
      }, $r('app.string.crxm_risk'))
      if (ext.prefs.users) {
        this.Info($r('app.string.crxm_scriptcount'), ext.registered.map((s: RegisteredScript): string => s.id).join('\n'))
      }
    }
    SettingNavRow({ rowLabel: $r('app.string.site_settings'),
      onTapRow: (): void => { this.stack.pushPathByName('siteSettings', '', true) } })
    this.SwitchRow($r('app.string.crxm_pin'), ext.prefs.pinned, (value: boolean): void => {
      this.configure(ext, (prefs: CrxPreferences): void => { prefs.pinned = value })
    })
    this.SwitchRow($r('app.string.crxm_private'), ext.prefs.privateMode, (value: boolean): void => {
      this.configure(ext, (prefs: CrxPreferences): void => { prefs.privateMode = value })
    }, $r('app.string.crxm_warning'))
    this.SwitchRow($r('app.string.crxm_files'), ext.prefs.files, (value: boolean): void => {
      this.configure(ext, (prefs: CrxPreferences): void => { prefs.files = value })
    })
    this.ErrorSwitch(ext)
    if (ext.enabled && ext.popup) {
      SettingNavRow({ rowLabel: $r('app.string.crx_popup'), onTapRow: (): void => this.open(ext, false) })
    }
    if (ext.enabled && ext.options) {
      SettingNavRow({ rowLabel: $r('app.string.crxm_options'), onTapRow: (): void => this.open(ext, true) })
    }
    if (ext.unsupported.size) {
      this.Info($r('app.string.crx_partial'), Array.from(ext.unsupported).join(', '))
    }
    SettingNavRow({ rowLabel: $r('app.string.crxm_uninstall'), onTapRow: (): void => this.confirmRemove(ext) })
  }

  private confirmRemove(ext: CrxExtension): void {
    showViaConfirm(this.getUIContext(), {
      title: $r('app.string.crx_remove'), message: ext.name + '\n' + ext.id,
      primaryButton: { value: $r('app.string.cancel') },
      secondaryButton: {
        value: $r('app.string.remove'),
        action: (): void => this.change((): void => {
          this.store.remove(ext)
          if (this.selectedExt === ext) {
            this.closePopup()
          }
        })
      }
    })
  }

  build() {
    NavDestination() {
      Column() {
        AppBarHeader({ bar: this.pageBar })
        if (this.popup !== null) {
          CrxHost({ extension: this.popup, optionsPage: this.optionsPage, onClose: (): void => { this.closePopup() } })
            .width('100%')
            .layoutWeight(1)
        } else if (this.selectedExt) {
          if (this.inspect) {
            Scroll() {
              Column() {
                this.Inspector(this.selectedExt)
              }.width('100%')
            }.layoutWeight(1).align(Alignment.Top)
          } else {
            Scroll() {
              Column() {
                this.Manage(this.selectedExt)
              }.width('100%').alignItems(HorizontalAlign.Start)
            }.layoutWeight(1).align(Alignment.Top)
          }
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
              GridRow({ columns: { xs: 1, sm: 2, md: 3 }, gutter: 12,
                breakpoints: { value: ['640vp', '1000vp'], reference: BreakpointsReference.ComponentSize } }) {
                ForEach(this.store.items, (ext: CrxExtension) => {
                  GridCol() {
                    this.Card(ext)
                  }
                }, (ext: CrxExtension): string => ext.session)
              }.padding(12).width('100%')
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
    .onShown((): void => {
      this.disposed = false
    })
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
