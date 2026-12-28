import { EdgeStretch } from '../common/EdgeStretch'
import { UserScriptRec } from '../common/Types'
import { SettingCheckControl } from '../components/SettingRows'
import { AppSettings } from '../common/Settings'
import { TabStore } from '../common/TabStore'
import { hostOf } from '../common/SearchEngines'
import { AppBar, AppBarHeader } from '../components/AppBar'
import { ScriptEditOverlay } from './UserScriptsPage'
import { SettingsPageMotion } from '../common/SettingsEdgeBack'
import { scriptMatchesUrl } from '../common/ScriptMatch'
import { gmSecret, gmMenusJs, gmMenuInvokeJs } from '../common/GmRuntime'

// 「网页脚本」页：标题「作用于 %s 的脚本」/「脚本」；
// 列出匹配当前网址的脚本与启用开关；
// 行点击 → 该脚本的 GM 菜单命令（window[uuid]['gm_menus'][id][cmd]()）；
// 右上 + → 为该网址新建脚本编辑器
@ComponentV2
export struct WebScriptsPage {
  private readonly edgeStretch: EdgeStretch = new EdgeStretch(this.getUIContext())
  @Local private source: TabStore = TabStore.getInstance()
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private pageMotion: SettingsPageMotion = new SettingsPageMotion()
  private pageBar: AppBar = new AppBar()

  @Local adding: boolean = false
  @Local refreshTick: number = 0
  @Local saveRequested: number = 0
  @Local helpRequested: number = 0
  @Local pageTitleText: string = ''

  private updatePageTitle(): void {
    const host = hostOf(this.pageUrl())
    try {
      const ctx = this.getUIContext().getHostContext()
      if (ctx !== undefined) {
        if (host === '') {
          this.pageTitleText = ctx.resourceManager.getStringSync($r('app.string.scripts').id)
        } else {
          const tpl = ctx.resourceManager.getStringSync($r('app.string.scripts_for_host').id)
          this.pageTitleText = tpl.replace('%1$s', host).replace('%s', host)
        }
      }
    } catch (error) {
      // 资源读取异常时保留空标题，不使用中文硬编码，避免英文环境下回退中文
    }
  }

  private pageUrl(): string {
    return this.source.current().url
  }

  private pageTitle(): string {
    return this.pageTitleText
  }

  // 匹配当前网址的脚本列表（id>=0，不筛启用位）
  private matchedScripts(): UserScriptRec[] {
    const url = this.pageUrl()
    const matched: UserScriptRec[] = []
    const scripts = this.settings.userScripts
    for (let i = 0; i < scripts.length; i++) {
      const script = scripts[i]
      if (script.id >= 0 && scriptMatchesUrl(script, url)) {
        matched.push(script)
      }
    }
    return matched
  }

  private bindAppBar(): void {
    if (this.adding) {
      this.pageBar.apply({
        title: $r('app.string.add_script'),
        rightText2: $r('app.string.orig_k9'),
        rightText: $r('app.string.save'),
        onBack: () => {
          this.adding = false
          this.bindAppBar()
        },
        onRight2: () => {
          this.helpRequested++
        },
        onRight: () => {
          this.saveRequested++
        }
      })
      return
    }
    this.pageBar.apply({
      title: this.pageTitle(),
      rightIcon2: $r('app.media.uia_skin_ic_add'),
      rightIcon2Name: 'ic_add',
      onBack: () => {
        this.navPathStack.pop()
      },
      onRight2: () => {
        this.adding = true
        this.saveRequested = 0
        this.helpRequested = 0
        this.bindAppBar()
      }
    })
  }

  build() {
    NavDestination() {
      Column() {
        if (this.adding) {
          ScriptEditOverlay({
            pageBar: this.pageBar,
            script: null,
            initUrl: this.pageUrl(),
            onClose: () => {
              this.adding = false
              this.bindAppBar()
            },
            onSaved: () => {
              this.adding = false
              this.refreshTick++
              this.saveRequested = 0
              this.helpRequested = 0
              this.bindAppBar()
            },
            onDirtyChange: (dirty: boolean): void => {},
            saveRequest: this.saveRequested,
            helpRequest: this.helpRequested
          })
        } else {
          AppBarHeader({ bar: this.pageBar })
          Scroll(this.edgeStretch.scroller) {
            Column() {
            ForEach(this.matchedScripts(), (script: UserScriptRec) => {
              Row() {
                Text(script.name)
                  .fontSize(15)
                  .fontColor($r('app.color.fg'))
                  .maxLines(1)
                  .textOverflow({ overflow: TextOverflow.Ellipsis })
                  .layoutWeight(1)
                  .onClick(() => {
                    this.showGmCommands(script)
                  })
                SettingCheckControl({
                  isChecked: script.enabled,
                  onChange: (isOn: boolean): void => {
                    script.enabled = isOn
                    this.settings.saveScript(script)
                    this.refreshTick++
                  }
                })
              }
              .width('100%')
              .height(48)
              .padding({ left: 16, right: 16 })
            }, (script: UserScriptRec) => `${script.id}_${script.enabled}_${script.name}_${this.refreshTick}`)
          }
            .width('100%')
          }
          .attributeModifier(this.edgeStretch)
          .layoutWeight(1)
          .align(Alignment.Top)
          .width('100%')
        }
      }
      .width('100%')
      .height('100%')
    }
    .gestureModifier(this.pageMotion)
    .hideTitleBar(true)
    .translate({ x: this.pageMotion.x })
    .clipShape(this.pageMotion.clip)
    .customTransition(this.pageMotion.transition)
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.pageMotion.attach(ctx, this.getUIContext())
      if (ctx.pathInfo.param instanceof TabStore) {
        this.source = ctx.pathInfo.param
      }
      this.updatePageTitle()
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

  // 该脚本 GM_registerMenuCommand 注册的命令列表，点击执行
  private showGmCommands(script: UserScriptRec): void {
    const scriptId = String(script.id)
    const controller = this.source.current().controller
    controller.runJavaScript(gmMenusJs(gmSecret())).then((raw: string) => {
      const commands = this.parseGmMenusResult(raw, scriptId)
      if (commands.length === 0) {
        return
      }
      const sheets: SheetInfo[] = []
      for (let i = 0; i < commands.length; i++) {
        const command = commands[i]
        sheets.push({
          title: command,
          action: (): void => {
            controller.runJavaScript(gmMenuInvokeJs(gmSecret(), scriptId, command)).catch(() => {
              })
          }
        })
      }
      this.getUIContext().showActionSheet({
        title: script.name,
        message: '',
        sheets: sheets
      })
    }).catch(() => {
    })
  }

  // runJavaScript 结果可能是 JSON 编码字符串（带引号），两层容错解析后取命令名列表
  private parseGmMenusResult(raw: string, scriptId: string): string[] {
    let json: string = raw
    try {
      const first = JSON.parse(raw) as Object
      if (typeof first === 'string') {
        json = first
      }
    } catch (error) {
    }
    try {
      const menus = JSON.parse(json) as Record<string, Object>
      const list = menus[scriptId]
      if (list instanceof Array) {
        const names: string[] = []
        for (let i = 0; i < list.length; i++) {
          if (typeof list[i] === 'string') {
            names.push(list[i] as string)
          }
        }
        return names
      }
    } catch (error) {
    }
    return []
  }
}

@Builder
export function WebScriptsPageBuilder() {
  WebScriptsPage()
}
