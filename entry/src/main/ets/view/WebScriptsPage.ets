import { UserScriptRec } from '../common/Types'
import { SettingCheckControl } from '../components/SettingRows'
import { AppSettings } from '../common/Settings'
import { TabStore } from '../common/TabStore'
import { hostOf } from '../common/SearchEngines'
import { AppBar, AppBarSpacer } from '../components/AppBar'
import { ScriptEditOverlay } from './UserScriptsPage'
import { buildNavSlide } from './PageTransitions'
import { SettingsEdgeBackTracker } from '../common/SettingsEdgeBack'
import { VIEW_DRAG_CURVE } from '../common/SwipeBackGesture'
import { scriptMatchesUrl } from '../common/ScriptMatch'
import { gmSecret, gmMenusJs, gmMenuInvokeJs } from '../common/GmRuntime'

// 原版 ua/y.java「网页脚本」页（k6.yb(url) 进入）：标题 z4「作用于 %s 的脚本」/uc「脚本」；
// 列表 = c0.C(url)（p5.G）匹配当前网址的脚本 + 启用开关（ua.t，c0.B → p5.l）；
// 行点击 → ua.i 该脚本的 GM 菜单命令（sa.i1.b → k6.j5 window[uuid]['gm_menus'][id][cmd]()）；
// 右上 + → sa.o 为该网址新建脚本编辑器
@ComponentV2
export struct WebScriptsPage {
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  // 滑动返回（原版 x.a0(fragment, view, U2(), W2()) 给每个 Fragment 包的 d0 容器）
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()

  // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
  @Local slideOffset: string = '0'
  @Local adding: boolean = false
  @Local refreshTick: number = 0
  @Local saveRequested: number = 0
  @Local helpRequested: number = 0
  // ua.t:202-203：标题 z4「作用于 %1$s 的脚本」/ uc「脚本」，走资源以支持语言切换
  @Local pageTitleText: string = ''

  aboutToAppear(): void {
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
    return TabStore.getInstance().current().url
  }

  // ua.t:202-203：标题 = i0.f(url) 非空 ? z4「作用于 %1$s 的脚本」 : uc「脚本」
  // 走资源 + getStringSync 保证英文切换生效（原版 R.string 占位符语义）
  private pageTitle(): string {
    return this.pageTitleText
  }

  // ua.y c0.C(url)（p5.G）：匹配当前网址的脚本列表（id>=0，不筛启用位）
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
      AppBar.show({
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
      }, this)
      return
    }
    AppBar.show({
      title: this.pageTitle(),
      rightIcon2: $r('sys.symbol.plus'),
      onBack: () => {
        this.navPathStack.pop()
      },
      onRight2: () => {
        this.adding = true
        this.saveRequested = 0
        this.helpRequested = 0
        this.bindAppBar()
      }
    }, this)
  }

  build() {
    NavDestination() {
      Column() {
        if (this.adding) {
          ScriptEditOverlay({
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
          AppBarSpacer()
          Scroll() {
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
          .layoutWeight(1)
          .align(Alignment.Top)
          .width('100%')
        }
      }
      .width('100%')
      .height('100%')
    }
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
    .hideTitleBar(true)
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

  // ua.i：该脚本 GM_registerMenuCommand 注册的命令列表（sa.i1.b），点击执行（k6.j5）
  private showGmCommands(script: UserScriptRec): void {
    const scriptId = String(script.id)
    const controller = TabStore.getInstance().current().controller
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
            TabStore.getInstance().current().controller
              .runJavaScript(gmMenuInvokeJs(gmSecret(), scriptId, command)).catch(() => {
              })
          }
        })
      }
      ActionSheet.show({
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
