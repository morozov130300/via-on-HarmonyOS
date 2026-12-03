import { TOAST_SHORT } from '../common/ToastDuration'
import { showViaConfirm } from '../components/ViaConfirmDialog'
import { common } from '@kit.AbilityKit'
import { picker } from '@kit.CoreFileKit'
import { BusinessError } from '@kit.BasicServicesKit'
import { AppSettings } from '../common/Settings'
import { SkinEntry, SkinStore } from '../common/SkinStore'
import { AppBar, AppBarSpacer } from '../components/AppBar'
import { buildNavSlide } from './PageTransitions'
import { SettingsEdgeBackTracker } from '../common/SettingsEdgeBack'
import { VIEW_DRAG_CURVE } from '../common/SwipeBackGesture'
import { SettingRadioRow } from '../components/SettingRows'

// 原版 lb/k.java：「皮肤」页
// 列表 = 首项默认（u.fd「默认」）+ mb.b 皮肤库（skins 目录，按修改时间降序）；
// 单击 i3 → t3：写 skin 键 + 弹「皮肤已变更」确认框（u.uc/u.mb/u.I2 重启应用/R.string.cancel）→ 确认 z8.f.k 冷重启；
// 长按非默认 k3 → 删除确认框（u.x「删除」/u.g3「你确定删除 %1$s 吗？」）→ g3：删目录，删中当前则 t3("")；
// appbar 右侧 + 按钮（drawable ay / uia_ic_add）→ 文件选择器（application/zip），失败 toast u.E7「加载皮肤失败」
@ComponentV2
export struct SkinPage {
  private settings: AppSettings = AppSettings.getInstance()
  private store: SkinStore = SkinStore.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  // 滑动返回（原版 x.a0(fragment, view, U2(), W2()) 给每个 Fragment 包的 d0 容器）
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()

  // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
  @Local slideOffset: string = '0'
  @Local entries: SkinEntry[] = []
  @Local current: string = ''

  private getContextCtx(): common.Context {
    return getContext(this) as common.Context
  }

  private reload(): void {
    this.entries = this.store.list(this.getContextCtx())
    this.current = this.settings.skin
  }

  private bindAppBar(): void {
    AppBar.show({
      title: $r('app.string.orig_uf'),
      rightIcon: $r('app.media.uia_ic_add'),
      onBack: () => {
        this.navPathStack.pop()
      },
      onRight: () => {
        this.pickSkin()
      }
    }, this)
  }

  // 原版 k.r3：文件选择器（application/zip）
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

  // 原版 k.p3 → h3 → n3：导入，失败 toast u.E7（g6.n.s）
  private importSkin(uri: string): void {
    this.store.importFromUri(this.getContextCtx(), uri).then((name: string | null) => {
      if (name === null) {
        this.toast('加载皮肤失败')
        return
      }
      this.reload()
    })
  }

  // 原版 k.t3：选中皮肤（写 skin 键）+ 弹确认框，确认冷重启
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
          this.store.restartApp(context)
        }
      }
    })
  }

  // 原版 k.k3：长按删除确认（默认项不响应）
  private confirmDelete(entry: SkinEntry): void {
    if (entry.name === '') {
      return
    }
    showViaConfirm(this.getUIContext(), {
      title: $r('app.string.delete'),
      message: `你确定删除 ${entry.name} 吗？`,
      primaryButton: {
        value: $r('app.string.cancel'),
        action: () => {
        }
      },
      secondaryButton: {
        value: $r('app.string.confirm'),
        action: () => {
          this.deleteSkin(entry)
        }
      }
    })
  }

  // 原版 k.g3：删除目录；若删中当前皮肤则 t3("")（重置默认并再次弹「皮肤已变更」）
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
    this.getUIContext().getPromptAction().showToast({ message: message, duration: TOAST_SHORT })
  }

  build() {
    NavDestination() {
      Column() {
        AppBarSpacer()
        List() {
          // 原版 s3：首项固定默认（mb.c("", u.fd「默认」, 0)）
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
        .width('100%')
        .layoutWeight(1)
        .divider({ strokeWidth: 0.5, color: $r('app.color.appbar_divider'), startMargin: 16, endMargin: 16 })
      }
      .width('100%')
      .height('100%')
    }
    .backgroundColor($r('app.color.page_bg'))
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
}

@Builder
export function SkinPageBuilder() {
  SkinPage()
}
