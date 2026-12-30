import { TabItem } from '../common/Types'
import { TabStore } from '../common/TabStore'
import { AppSettings } from '../common/Settings'
import { chromeForeground } from '../common/ChromeColors'
import { faviconHost, pageIconByBase } from '../common/FavIcons'
import { isRtlLanguage } from '../common/HomePageDoc'
import { EdgeStretch } from '../common/EdgeStretch'
import { toolbarColumnCount } from './Toolbar'
import { UiaIcon } from './UiaIcon'

export function tabLabel(tab: TabItem): ResourceStr {
  if (tab.isHomePage()) {
    return AppSettings.getInstance().homepageMode === 2 ? $r('app.string.orig_g') : $r('app.string.home_page')
  }
  return tab.title || tab.url
}

@ComponentV2
export struct TabSiteIcon {
  @Param @Require tab: TabItem
  @Param @Require tint: ResourceColor
  @Local failedPath: string = ''

  @Computed
  get hostKey(): string {
    return faviconHost(this.tab.url)
  }

  @Computed
  get cachedIcon(): string {
    return pageIconByBase(this.hostKey, this.getUIContext().getHostContext()?.filesDir ?? '')
  }

  build() {
    Stack() {
      if (!this.tab.isHomePage() && this.tab.icon !== null && this.tab.iconHost === this.hostKey) {
        Image(this.tab.icon).width(22).height(22).objectFit(ImageFit.Contain).draggable(false)
      } else if (this.cachedIcon !== '' && this.failedPath !== this.cachedIcon) {
        Image(this.cachedIcon).width(22).height(22).objectFit(ImageFit.Contain).draggable(false)
          .syncLoad(true)
          .onError(() => { this.failedPath = this.cachedIcon })
      } else {
        UiaIcon({ icon: $r('app.media.uia_skin_ic_webpage'), iconName: 'ic_webpage', syncSkin: true,
          imageDraggable: false, iconSize: 22, iconColor: this.tint })
      }
    }
    .width(48)
    .height('100%')
    .accessibilityLevel('no')
  }
}

@ComponentV2
export struct TabStrip {
  @Param preview: boolean = false
  @Event onRemove: (index: number) => void = (_index: number): void => {}
  @Event onMenu: (tab: TabItem) => void = (_tab: TabItem): void => {}
  @Event onSelect: () => void = (): void => {}
  @Local private store: TabStore = TabStore.getInstance()
  private settings: AppSettings = AppSettings.getInstance()
  private readonly stretch: EdgeStretch = new EdgeStretch(this.getUIContext(), { horizontal: true })
  @Local stripWidth: number = 0
  @Local draggedId: number = -1
  @Local dragOffset: number = 0
  @Local addPressed: boolean = false
  private dragOrigin: number = 0
  private startScroll: number = 0
  private dragDistance: number = 0
  private edgeTimer: number = -1
  private edgeStep: number = 0
  private iconDown: boolean = false
  private suppressTap: boolean = false
  private readonly rtl: boolean = isRtlLanguage()

  @Computed
  get columns(): number {
    return toolbarColumnCount(this.stripWidth)
  }

  @Computed
  get previewWeight(): number {
    return Math.max(3, Math.floor((this.columns - 1) / 2) - 1)
  }

  @Computed
  get itemWidth(): number {
    const available = this.stripWidth * (this.columns - 1) / this.columns
    return Math.min(180, Math.max(100, (available - 2) / 2))
  }

  @Computed
  get iconTint(): ResourceColor {
    return this.preview ? $r('app.color.custom_panel_icon') : chromeForeground(this.store.current(), this.settings, true)
  }

  @Computed
  get titleTint(): ResourceColor {
    return this.preview ? $r('app.color.custom_panel_text') : chromeForeground(this.store.current(), this.settings, false)
  }

  @Monitor('store.activeTabId', 'store.currentIndex', 'stripWidth')
  revealCurrent(): void {
    if (!this.preview && this.stripWidth > 0 && this.draggedId < 0) {
      this.stretch.scroller.scrollToIndex(this.store.currentIndex, false, ScrollAlign.AUTO)
    }
  }

  private moveActions(tab: TabItem): AccessibilityCustomAction[] {
    const actions: AccessibilityCustomAction[] = []
    const index = this.store.tabs.indexOf(tab)
    if (index > 0) {
      actions.push({ name: $r('app.string.move_tab_earlier'), onAction: (): void => this.moveOne(tab, -1) })
    }
    if (index < this.store.tabs.length - 1) {
      actions.push({ name: $r('app.string.move_tab_later'), onAction: (): void => this.moveOne(tab, 1) })
    }
    return actions
  }

  private moveOne(tab: TabItem, step: number): void {
    const index = this.store.tabs.indexOf(tab)
    this.store.moveTab(index, index + step)
    this.stretch.scroller.scrollToIndex(index + step, false, ScrollAlign.AUTO)
  }

  private startDrag(tab: TabItem): void {
    if (this.store.tabs.length < 2) {
      return
    }
    this.suppressTap = true
    this.dragOrigin = this.store.tabs.indexOf(tab)
    this.startScroll = this.stretch.scroller.currentOffset().xOffset
    this.draggedId = tab.id
  }

  // 指尖停在列表边缘时继续滚动，重排依据内容坐标，始终保留当前标签。
  private updateDrag(tab: TabItem, offset: number): void {
    if (tab.id !== this.draggedId) {
      return
    }
    this.dragDistance = this.rtl ? -offset : offset
    this.positionDrag(tab)
    const handle = this.dragOrigin * (this.itemWidth + 1) + 24 - this.startScroll + this.dragDistance
    const end = this.stripWidth * (this.columns - 1) / this.columns
    this.edgeStep = handle < 20 ? -6 : handle > end - 20 ? 6 : 0
    if (this.edgeStep === 0) {
      this.stopEdgeScroll()
    } else if (this.edgeTimer < 0) {
      this.edgeTimer = setInterval((): void => {
        this.stretch.scroller.scrollBy(this.edgeStep, 0)
        this.positionDrag(tab)
      }, 16)
    }
  }

  private positionDrag(tab: TabItem): void {
    const index = this.store.tabs.indexOf(tab)
    if (index < 0) {
      this.finishDrag()
      return
    }
    const step = this.itemWidth + 1
    const x = this.dragDistance + this.stretch.scroller.currentOffset().xOffset - this.startScroll
    const end = this.store.tabs.length - 1
    const pos = Math.min(end * step, Math.max(0, this.dragOrigin * step + x))
    const target = Math.round(pos / step)
    if (index !== target) {
      this.store.moveTab(index, target)
    }
    this.dragOffset = (pos - target * step) * (this.rtl ? -1 : 1)
  }

  private stopEdgeScroll(): void {
    if (this.edgeTimer >= 0) {
      clearInterval(this.edgeTimer)
      this.edgeTimer = -1
    }
  }

  private finishDrag(): void {
    this.stopEdgeScroll()
    this.iconDown = false
    this.draggedId = -1
    this.dragOffset = 0
  }

  aboutToDisappear(): void {
    this.finishDrag()
    this.addPressed = false
  }

  @Builder
  CloseIcon() {
    UiaIcon({ icon: $r('app.media.uia_skin_ic_close'), iconName: 'ic_close',
      iconColor: this.iconTint, iconSize: 22, imageDraggable: false })
  }

  @Builder
  TabRow(tab: TabItem) {
    Row() {
      TabSiteIcon({ tab: tab, tint: this.iconTint })
        .opacity(tab === this.store.current() ? 1 : 0.45)
        .onTouch((event: TouchEvent) => {
          this.iconDown = event.type !== TouchType.Up && event.type !== TouchType.Cancel && this.store.tabs.length > 1
        })
        .priorityGesture(PanGesture({ fingers: 1, direction: PanDirection.Horizontal, distance: 5 })
          .onActionStart(() => this.startDrag(tab))
          .onActionUpdate((event: GestureEvent) => this.updateDrag(tab, event.offsetX))
          .onActionEnd(() => this.finishDrag())
          .onActionCancel(() => this.finishDrag()))
      Text(tabLabel(tab))
        .fontSize(12)
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .layoutWeight(1)
        .fontColor(tab !== this.store.current() && this.settings.isNightActive() ? '#aaaaaa' : this.titleTint)
        .opacity(tab === this.store.current() || this.settings.isNightActive() ? 1 : 0.45)
      Row() {
        this.CloseIcon()
      }
      .width(48)
      .height('100%')
      .justifyContent(FlexAlign.Center)
      .opacity(tab === this.store.current() ? 1 : 0.45)
      .accessibilityText($r('app.string.delete_tab'))
      .onClick(() => {
        this.suppressTap = true
        this.onRemove(this.store.tabs.indexOf(tab))
      })
    }
    .id(`tab-strip-row-${tab.id}`)
    .width(this.itemWidth)
    .height('100%')
    .backgroundColor(this.draggedId === tab.id ? '#30808080' : Color.Transparent)
    .stateStyles({
      pressed: {
        .backgroundColor('#30808080')
      }
    })
    .accessibilityCustomActions(this.moveActions(tab))
    .onTouch((event: TouchEvent) => {
      if (event.type === TouchType.Down) {
        this.suppressTap = false
      }
    })
    .onClick(() => {
      if (!this.suppressTap) {
        this.store.switchTo(this.store.tabs.indexOf(tab))
        this.onSelect()
      }
    })
    .parallelGesture(LongPressGesture({ duration: 500, repeat: false }).onAction(() => {
      if (!this.iconDown && this.draggedId < 0) {
        this.suppressTap = true
        this.onMenu(tab)
      }
    }))
  }

  build() {
    Row() {
      if (this.preview) {
        Row() {
          UiaIcon({ icon: $r('app.media.uia_skin_ic_webpage'), iconName: 'ic_webpage',
            iconSize: 22, iconColor: this.iconTint }).margin({ left: 13, right: 13 })
          Text($r('app.string.webpage')).fontSize(12).fontColor(this.titleTint)
            .layoutWeight(1).maxLines(1).textOverflow({ overflow: TextOverflow.Ellipsis })
          Row() {
            this.CloseIcon()
          }.width(48).justifyContent(FlexAlign.Center)
        }
        .layoutWeight(this.previewWeight)
        Blank().layoutWeight(Math.max(1, this.columns - this.previewWeight - 1))
      } else {
        List({ scroller: this.stretch.scroller, initialIndex: this.store.currentIndex }) {
          ForEach(this.store.tabs, (tab: TabItem) => {
            ListItem() {
              this.TabRow(tab)
            }
            .translate({ x: this.draggedId === tab.id ? this.dragOffset : 0 })
            .zIndex(this.draggedId === tab.id ? 1 : 0)
          }, (tab: TabItem): string => tab.pageId.toString())
        }
        .listDirection(Axis.Horizontal)
        .scrollBar(BarState.Off)
        .divider({ strokeWidth: 1, color: '#30808080' })
        .attributeModifier(this.stretch)
        .layoutWeight(this.columns - 1)
        .height('100%')
      }
      Row() {
        UiaIcon({ icon: $r('app.media.uia_skin_ic_add'), iconName: 'ic_add',
          iconColor: this.iconTint, iconSize: 22, imageDraggable: false })
      }
      .layoutWeight(1)
      .height('100%')
      .justifyContent(FlexAlign.Center)
      .accessibilityText($r('app.string.orig_ad'))
      .backgroundColor(this.addPressed ? '#30808080' : Color.Transparent)
      .onTouch((event: TouchEvent) => {
        if (event.type === TouchType.Down) {
          this.addPressed = true
        } else if (event.type === TouchType.Up || event.type === TouchType.Cancel) {
          this.addPressed = false
        }
      })
      .onClick(() => {
        this.addPressed = false
        if (!this.preview) {
          this.store.newTab(this.store.sessionIncognito)
          this.onSelect()
        }
      })
    }
    .width('100%')
    .height(36)
    .onAreaChange((_old: Area, area: Area) => { this.stripWidth = Number(area.width) })
  }
}
