import { AppSettings } from '../common/Settings'
import { SettingNavRow } from '../components/SettingRows'
import { AppBar, AppBarSpacer } from '../components/AppBar'
import { buildNavSlide } from './PageTransitions'
import { SettingsEdgeBackTracker, SettingsSwipeRevealState } from '../common/SettingsEdgeBack'
import { VIEW_DRAG_CURVE } from '../common/SwipeBackGesture'
import { SettingsIndexEntry, searchSettingsEntries, resolveText } from '../common/SettingsSearchIndex'

// 设置根页。标题五连点（500ms 内第 5 次）切换 labflag 位1，
// 控制「实验」入口（hb/y1）的显隐；入口位于「关于」之前
// 顶部搜索框：输入关键词过滤全部设置条目（common/SettingsSearchIndex.ets），点击结果跳对应设置页
@ComponentV2
export struct SettingsPage {
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()
  private swipeReveal: SettingsSwipeRevealState = SettingsSwipeRevealState.getInstance()
  private searchController: TextInputController = new TextInputController()
  private settingsScroller: Scroller = new Scroller()
  private lastTitleTap: number = 0
  private titleTapCount: number = 0
  // 左右推入转场：本页横向偏移由转场 delegate 驱动
  @Local slideOffset: string = '0'
  // 设置内搜索
  @Local searchKeyword: string = ''
  @Local searchResults: SettingsIndexEntry[] = []
  @Local homeScrollOffset: number = 0
  @Local searchScrollOffset: number = 0

  private bindAppBar(): void {
    AppBar.show({
      title: $r('app.string.settings'),
      onBack: () => {
        if (!this.clearSearch()) {
          this.navPathStack.pop()
        }
      },
      onTitle: () => {
        this.onTitleTap()
      }
    }, this)
  }

  // 500ms 内连点 5 次标题切换 labflag 位1（实验入口）
  private onTitleTap(): void {
    const now = Date.now()
    if (now - this.lastTitleTap < 500) {
      this.titleTapCount++
    } else {
      this.titleTapCount = 1
    }
    this.lastTitleTap = now
    if (this.titleTapCount === 5) {
      const flags = this.settings.labFlag
      this.settings.setLabFlag((flags & 1) !== 0 ? (flags & ~1) : (flags | 1))
      this.titleTapCount = 0
    }
  }

  // 面包屑展示（" → " 连接）；无面包屑时退回 desc
  private crumbText(entry: SettingsIndexEntry): string {
    const context = this.getUIContext().getHostContext()
    if (context === undefined) {
      return ''
    }
    if (entry.crumbs.length === 0) {
      return entry.desc !== undefined ? resolveText(context, entry.desc) : ''
    }
    const parts: string[] = []
    for (let i = 0; i < entry.crumbs.length; i++) {
      parts.push(resolveText(context, entry.crumbs[i]))
    }
    return parts.join(' → ')
  }

  private onSearchChange(value: string): void {
    if (this.searchKeyword === value) {
      return
    }
    this.saveCurrentScrollOffset()
    this.searchKeyword = value
    if (value.trim() !== '') {
      this.searchScrollOffset = 0
      this.settingsScroller.scrollTo({ xOffset: 0, yOffset: 0 })
    } else {
      this.searchResults = []
      this.restoreScrollOffset()
      return
    }
    const context = this.getUIContext().getHostContext()
    if (context === undefined) {
      this.searchResults = []
      return
    }
    this.searchResults = searchSettingsEntries(context, value)
  }

  private saveCurrentScrollOffset(): void {
    const offset: number = this.settingsScroller.currentOffset().yOffset
    if (this.searchKeyword.trim() === '') {
      this.homeScrollOffset = offset
    } else {
      this.searchScrollOffset = offset
    }
  }

  private restoreScrollOffset(): void {
    const targetOffset: number = this.searchKeyword.trim() === '' ? this.homeScrollOffset : this.searchScrollOffset
    setTimeout(() => {
      this.settingsScroller.scrollTo({ xOffset: 0, yOffset: targetOffset })
    }, 100)
  }

  private clearSearch(): boolean {
    if (this.searchKeyword.trim() === '') {
      return false
    }
    this.saveCurrentScrollOffset()
    this.searchKeyword = ''
    this.searchResults = []
    this.restoreScrollOffset()
    this.searchController.stopEditing()
    return true
  }

  private openEntry(entry: SettingsIndexEntry): void {
    this.searchController.stopEditing()
    // 跳转参数合并：既有 params（kind/section/syncMode）+ 本条目行定位 target
    let params = ''
    try {
      const obj: Record<string, string> = entry.params !== undefined && entry.params !== ''
        ? (JSON.parse(entry.params) as Record<string, string>) : {}
      obj.target = entry.targetId
      params = JSON.stringify(obj)
    } catch (e) {
      params = ''
    }
    this.navPathStack.pushPathByName(entry.route, params, true)
  }

  build() {
    NavDestination() {
      Column() {
        AppBarSpacer()
        // 顶部搜索框（文案：搜索/Search）
        Row() {
          TextInput({ placeholder: $r('app.string.search'), text: this.searchKeyword,
            controller: this.searchController })
            .layoutWeight(1)
            .height(48)
            .fontSize(14)
            .backgroundColor($r('app.color.surface'))
            .padding({ left: 10, right: 10 })
            .borderRadius(24)
            .onChange((value: string) => {
              this.onSearchChange(value)
            })
        }
        .width('100%')
        .padding({ left: 16, right: 16, top: 8, bottom: 8 })
        Scroll(this.settingsScroller) {
          if (this.searchKeyword.trim() === '') {
            Column() {
              // 一级菜单行首图标：22vp 蒙版、fg 着色，深浅色随主题
              SettingNavRow({ rowLabel: $r('app.string.general'), rowIcon: $r('app.media.uia_set_general'), onTapRow: () => {
                this.navPathStack.pushPathByName('settingsGeneral', '', true)
              } })
              SettingNavRow({ rowLabel: $r('app.string.customize'), rowIcon: $r('app.media.uia_set_customize'), onTapRow: () => {
                this.navPathStack.pushPathByName('settingsCustom', '', true)
              } })
              SettingNavRow({ rowLabel: $r('app.string.privacy'), rowIcon: $r('app.media.uia_set_privacy'), onTapRow: () => {
                this.navPathStack.pushPathByName('settingsPrivacy', '', true)
              } })
              SettingNavRow({ rowLabel: $r('app.string.advanced'), rowIcon: $r('app.media.uia_set_advanced'), onTapRow: () => {
                this.navPathStack.pushPathByName('settingsAdvanced', '', true)
              } })
              SettingNavRow({ rowLabel: $r('app.string.scripts'), rowIcon: $r('app.media.uia_set_script'), onTapRow: () => {
                this.navPathStack.pushPathByName('userScripts', '', true)
              } })
              if (this.settings.isLabEntryVisible()) {
                SettingNavRow({ rowLabel: $r('app.string.orig_ic'), rowIcon: $r('app.media.uia_set_lab'), onTapRow: () => {
                  this.navPathStack.pushPathByName('settingsExperimental', '', true)
                } })
              }
              SettingNavRow({ rowLabel: $r('app.string.about'), rowIcon: $r('app.media.uia_set_about'), onTapRow: () => {
                this.navPathStack.pushPathByName('settingsAbout', '', true)
              } })
            }
            .width('100%')
          } else if (this.searchResults.length === 0) {
            Column() {
              // 空态与列表空态一致
              Text('¯\\_(ツ)_/¯')
                .fontSize(15)
                .fontColor($r('app.color.fg_secondary'))
                .margin({ top: 32 })
            }
            .width('100%')
            .alignItems(HorizontalAlign.Center)
          } else {
            Column() {
              ForEach(this.searchResults, (entry: SettingsIndexEntry, index: number) => {
                SettingNavRow({
                  rowLabel: entry.label,
                  rowDesc: this.crumbText(entry),
                  onTapRow: () => {
                    this.openEntry(entry)
                  }
                })
              }, (entry: SettingsIndexEntry, index: number) => `${entry.route}_${index}`)
            }
            .width('100%')
          }
        }
        .width('100%')
        .layoutWeight(1)
        .align(Alignment.Top)
        .id('settingsRootScroll')
        .onScrollStart(() => {
          this.searchController.stopEditing()
        })
        .width('100%')
        .height('100%')
      }
      .width('100%')
      .height('100%')
    }
    .backgroundColor(this.settings.isShowSettingsBackground()
      ? Color.Transparent : $r('app.color.page_bg'))
    .hideTitleBar(true)
    .gesture(PanGesture({ fingers: 1, direction: PanDirection.Horizontal, distance: 44 })
      .onActionStart((event: GestureEvent): void => {
        this.settingsEdgeBackTracker.onPanStart(event)
      })
      .onActionUpdate((event: GestureEvent): void => {
        const progress: number = this.settingsEdgeBackTracker.onPanUpdate(event)
        if (progress >= 0) {
          if (!this.swipeReveal.active) {
            this.swipeReveal.start()
          }
          this.swipeReveal.update(progress)
          this.slideOffset = `${progress * this.settingsEdgeBackTracker.width()}`
        }
      })
      .onActionEnd((event: GestureEvent): void => {
        const commit: boolean = this.settingsEdgeBackTracker.onPanEnd(event)
        if (commit) {
          this.swipeReveal.beginCommit()
          const duration: number = this.settingsEdgeBackTracker.settleDuration(true, event.velocityX)
          this.getUIContext().animateTo({
            duration: duration,
            curve: VIEW_DRAG_CURVE,
            onFinish: (): void => {
              this.navPathStack.pop()
              this.swipeReveal.finishCommit()
            }
          }, () => {
            this.slideOffset = `${this.settingsEdgeBackTracker.width()}`
            this.swipeReveal.update(1)
          })
          return
        }
        if (!this.swipeReveal.active) {
          return
        }
        // 未提交：内容与露出页按同一进度回弹
        const duration: number = this.settingsEdgeBackTracker.settleDuration(false, event.velocityX)
        this.getUIContext().animateTo({
          duration: duration,
          curve: VIEW_DRAG_CURVE,
          onFinish: (): void => {
            this.swipeReveal.finishCancel()
          }
        }, () => {
          this.slideOffset = '0'
          this.swipeReveal.update(0)
        })
      })
      .onActionCancel((): void => {
        const duration: number = this.settingsEdgeBackTracker.onPanCancel()
        if (!this.swipeReveal.active) {
          return
        }
        this.getUIContext().animateTo({
          duration: duration,
          curve: VIEW_DRAG_CURVE,
          onFinish: (): void => {
            this.swipeReveal.finishCancel()
          }
        }, () => {
          this.slideOffset = '0'
          this.swipeReveal.update(0)
        })
      }))
    .translate({ x: this.slideOffset })
    // 转场动画：页面推入自右滑入、返回自左滑出，
    // 时长 220ms、先加速后减速曲线，使用 NavDestination 原生转场接口
    .customTransition((operation: NavigationOperation, isEnter: boolean):
      Array<NavDestinationTransition> | undefined => {
      if (operation === NavigationOperation.POP && !isEnter && this.swipeReveal.committing) {
        return [{
          duration: 1,
          delay: 0,
          curve: Curve.Linear,
          event: (): void => {
          }
        }]
      }
      return buildNavSlide(this.getUIContext(), operation, isEnter, (value: string): void => {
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
    // 返回键优先清空搜索词
    .onBackPressed(() => {
      return this.clearSearch()
    })
  }
}

@Builder
export function SettingsPageBuilder() {
  SettingsPage()
}
