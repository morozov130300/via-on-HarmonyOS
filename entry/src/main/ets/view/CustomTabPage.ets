import { TabStore } from '../common/TabStore'
import { isStrictHttp } from '../common/DeepLink'
import { hostOf } from '../common/SearchEngines'
import { copyLink, launchLink, shareLink } from '../common/LinkShare'
import { CustomTabAction, CustomTabOptions } from '../common/EntryUrl'
import { AppSettings } from '../common/Settings'
import { scriptPatternMatches } from '../common/ScriptMatch'
import { AppBar, AppBarSpacer } from '../components/AppBar'
import { ContextMenuState, CtxMenuEntry } from '../components/ContextMenuPopup'
import lazy { FindBar } from '../components/FindBar'
import { TabWeb } from '../components/TabWeb'

export interface CustomTabRoute {
  store: TabStore
  options: CustomTabOptions
  onCommand: (command: string) => void
}

@ComponentV2
export struct CustomTabPage {
  @Local private route: CustomTabRoute | undefined = undefined
  @Local private findText: string | undefined = undefined
  private stack: NavPathStack = new NavPathStack()
  private visiblePage: boolean = false

  private pageUrl(): string {
    const tab = this.route?.store.current()
    if (!tab || tab.isClosed()) {
      return ''
    }
    try {
      const url = tab.controller.getUrl()
      if (url !== '') {
        return isStrictHttp(url) ? url : ''
      }
    } catch {
      // 控制器尚未挂载时使用本次请求的地址。
    }
    return isStrictHttp(tab.url) ? tab.url : ''
  }

  private invoke(action?: CustomTabAction): void {
    const route = this.route
    const url = this.pageUrl()
    if (!route || !url || !this.visiblePage) {
      return
    }
    if (action) {
      launchLink(this.getUIContext(), route.options.reply(action, url))
    } else {
      shareLink(() => this.getUIContext(), url)
    }
  }

  private pageAction(run: (url: string) => void): () => void {
    return (): void => {
      const url = this.pageUrl()
      if (this.visiblePage && url) {
        run(url)
      }
    }
  }

  private showMenu(event: ClickEvent): void {
    const route = this.route
    if (!route || !this.visiblePage) {
      return
    }
    const tab = route.store.current()
    const settings = AppSettings.getInstance()
    const items: CtxMenuEntry[] = []
    for (const action of route.options.menu) {
      items.push(new CtxMenuEntry(-items.length - 1, action.label, (): void => this.invoke(action),
        $r('app.media.uia_skin_ic_send')))
    }
    items.push(new CtxMenuEntry(999, $r('app.string.refresh_page'), (): void => {
      try {
        tab.controller.refresh()
      } catch {
        console.error('refresh temporary page failed')
      }
    }, $r('app.media.uia_skin_ic_reload')))
    if (route.options.button) {
      items.push(new CtxMenuEntry(990, $r('app.string.share'), (): void => this.invoke(),
        $r('app.media.uia_skin_ic_share')))
    }
    items.push(new CtxMenuEntry(994, $r('app.string.add_bookmark'), (): void => route.onCommand('addBookmark'),
      $r('app.media.uia_skin_ic_bookmark')))
    items.push(new CtxMenuEntry(993, $r('app.string.find_in_page'), (): void => {
      this.findText = ''
    }, $r('app.media.uia_skin_ic_search')))
    items.push(new CtxMenuEntry(996, $r('app.string.translate'), (): void => route.onCommand('translate'),
      $r('app.media.uia_skin_ic_webpage')))
    if (settings.scriptEnabled && scriptPatternMatches(this.pageUrl(), settings.userScripts)) {
      items.push(new CtxMenuEntry(997, $r('app.string.scripts'), (): void => {
        this.stack.pushPathByName('webScripts', route.store, true)
      }, $r('app.media.uia_skin_ic_resource')))
    }
    items.push(new CtxMenuEntry(992, $r('app.string.copy_link'),
      this.pageAction((url: string): void => copyLink(this.getUIContext(), url)), $r('app.media.uia_skin_ic_copy_link')))
    items.push(new CtxMenuEntry(998, $r('app.string.open_with'),
      this.pageAction((url: string): void => { launchLink(this.getUIContext(), url) }),
      $r('app.media.uia_skin_ic_open_external')))
    items.push(new CtxMenuEntry(995, $r('app.string.custom_tab_open_in_uia'),
      this.pageAction((url: string): void => { route.store.newTabAt(url, false) }), $r('app.media.uia_skin_ic_forward')))
    ContextMenuState.getInstance().show(items, event.windowX, event.windowY, `customTab:${tab.id}`)
  }

  private bindAppBar(): void {
    const route = this.route
    if (!this.visiblePage || !route) {
      return
    }
    const button = route.options.button
    AppBar.show({
      title: hostOf(this.pageUrl() || route.store.current().url),
      closeButton: true,
      colorMode: route.options.colorMode,
      onBack: (): void => route.store.closeCustomTab?.(false),
      rightText2: button?.label ?? '',
      rightIcon2: button ? null : $r('app.media.uia_skin_ic_share'),
      rightIcon2Name: 'ic_share',
      rightIcon2Desc: $r('app.string.share'),
      onRight2: (): void => this.invoke(button),
      rightIcon: $r('app.media.uia_skin_ic_overflow'),
      rightIconName: 'ic_overflow',
      rightIconDesc: $r('app.string.more'),
      onRight: (event: ClickEvent): void => this.showMenu(event)
    }, this)
  }

  private closeFind(): void {
    this.findText = undefined
    const tab = this.route?.store.current()
    if (tab) {
      tab.matchOrdinal = -1
      tab.matchCount = 0
    }
  }

  build() {
    NavDestination() {
      WithTheme({ colorMode: this.route?.options.colorMode ?? ThemeColorMode.SYSTEM }) {
        Column() {
          AppBarSpacer()
          if (this.route) {
            Stack({ alignContent: Alignment.Bottom }) {
              TabWeb({
                tabStore: this.route.store,
                tab: this.route.store.current(),
                isPageVisible: (): boolean => this.visiblePage,
                onFindInPage: (text: string): void => { this.findText = text },
                onPageSettle: (): void => this.bindAppBar()
              })
              if (this.findText !== undefined) {
                FindBar({ tab: this.route.store.current(), initialText: this.findText,
                  onClose: (): void => this.closeFind() })
              }
            }
            .width('100%')
            .layoutWeight(1)
          }
        }
        .width('100%')
        .height('100%')
        .backgroundColor($r('app.color.page_bg'))
      }
    }
    .hideTitleBar(true)
    .onReady((ctx: NavDestinationContext): void => {
      this.stack = ctx.pathStack
      this.route = ctx.pathInfo.param as CustomTabRoute
      this.visiblePage = true
      this.bindAppBar()
    })
    .onShown((): void => {
      this.visiblePage = true
      this.bindAppBar()
    })
    .onBackPressed((): boolean => {
      const menu = ContextMenuState.getInstance()
      if (menu.visible) {
        menu.hide()
        return true
      }
      if (this.findText !== undefined) {
        this.closeFind()
        return true
      }
      const store = this.route?.store
      if (!store) {
        return false
      }
      if (!store.goBack(store.current())) {
        store.closeCustomTab?.(false)
      }
      return true
    })
    .onWillHide((): void => {
      this.visiblePage = false
      ContextMenuState.getInstance().hideIfOwner(`customTab:${this.route?.store.current().id}`)
      AppBar.maybeHide(this)
    })
    .onWillDisappear((): void => {
      this.route?.store.current().close()
    })
  }
}

@Builder
export function CustomTabPageBuilder() {
  CustomTabPage()
}
