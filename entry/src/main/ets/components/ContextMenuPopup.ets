// 触点锚定卡片菜单条目：
// id = 数字 id（0=后台打开 1=新标签打开 2=查看图片 3=复制链接 6=保存图片
// 7=以图搜图 8=看图模式 14=编辑 15=删除 22=页面信息 23=标记广告 29=复制链接文本
// 31=分享 32=排序 33=分享图片 34=扫描二维码 35=自由复制 36=更多选项 37=定制菜单
// 38=下载图片 39=复制图片 40=二维码）；hiddenctxmenus 过滤与「更多选项」展开均按此 id 匹配。
import { EdgeStretch } from '../common/EdgeStretch'
import { UiaIcon } from './UiaIcon'

export class CtxMenuEntry {
  id: number
  label: ResourceStr
  action: () => void
  icon: Resource | undefined
  destructive: boolean

  constructor(id: number, label: ResourceStr, action: () => void, icon?: Resource, destructive: boolean = false) {
    this.id = id
    this.label = label
    this.action = action
    this.icon = icon
    this.destructive = destructive
  }
}

// 条目 id → 行首图标（96 视图单位的线形蒙版，20vp 显示，随菜单文字色着色）。
// 图标与菜单条目一一对应：0/1 后台与新标签、2/38/6/39/33/7/8 图片类、
// 22/23/29/35/34/3/31/40 页面与链接类、14/15/32 收藏编辑类、36/37 尾项。
export function ctxMenuSkinName(id: number): string {
  switch (id) {
    case 15:
      return 'ic_delete'
    case 31:
      return 'ic_share'
    case 36:
      return 'ic_overflow'
    case 40:
      return 'ic_qrcode'
    default:
      return ''
  }
}

export function ctxMenuIcon(id: number): Resource {
  switch (id) {
    case 0:
      return $r('app.media.uia_ctx_open_background')
    case 1:
      return $r('app.media.uia_ctx_open_newtab')
    case 2:
      return $r('app.media.uia_ctx_view_image')
    case 3:
      return $r('app.media.uia_ctx_copy_link')
    case 6:
      return $r('app.media.uia_ctx_save_image')
    case 7:
      return $r('app.media.uia_ctx_search_image')
    case 8:
      return $r('app.media.uia_ctx_picture_mode')
    case 14:
      return $r('app.media.uia_ctx_edit')
    case 15:
      return $r('app.media.uia_ctx_delete')
    case 22:
      return $r('app.media.uia_ctx_page_info')
    case 23:
      return $r('app.media.uia_ctx_mark_ad')
    case 29:
      return $r('app.media.uia_ctx_copy_link_text')
    case 31:
      return $r('app.media.uia_ctx_share')
    case 32:
      return $r('app.media.uia_ctx_sort')
    case 33:
      return $r('app.media.uia_ctx_share_image')
    case 34:
      return $r('app.media.uia_ctx_scan_qr')
    case 35:
      return $r('app.media.uia_ctx_free_select')
    case 36:
      return $r('app.media.uia_ctx_more')
    case 37:
      return $r('app.media.uia_ctx_customize')
    case 38:
      return $r('app.media.uia_ctx_download_image')
    case 39:
      return $r('app.media.uia_ctx_copy_image')
    case 40:
      return $r('app.media.uia_skin_ic_qrcode')
    default:
      return $r('app.media.uia_ctx_more')
  }
}

// 条目数字 id → 工程定制菜单条目 id（hiddenctxmenus 设置键）。
// 32/14/15/36/37 等主页与尾项不在定制列表，无映射（空串）。
export const CTX_SETTINGS_ID_OF: Record<number, string> = {
  0: 'open_background',
  1: 'open_new_tab',
  2: 'view_image',
  3: 'copy_link',
  6: 'save_image',
  7: 'search_by_image',
  8: 'picture_mode',
  22: 'page_info',
  23: 'mark_ad',
  29: 'copy_link_text',
  31: 'share',
  33: 'share_image',
  34: 'scan_qr',
  35: 'free_select',
  38: 'download_image',
  39: 'copy_image'
}

export function ctxMenuIdOfSettings(sid: string): number {
  for (const key of Object.keys(CTX_SETTINGS_ID_OF)) {
    const id = Number(key)
    if (CTX_SETTINGS_ID_OF[id] === sid) {
      return id
    }
  }
  return 36
}

// 尾段（hiddenctxmenus 设置键）：
//   hidden 条目移出主列表 → 主列表尾加「更多选项」(36)；
//   展开态（z10）只显示 hidden 条目 + 「定制菜单」(37)；
//   无 hidden 且条目数 > size2 → 尾加「定制菜单」(37)。
export function filterCtxEntries(candidates: CtxMenuEntry[], hiddenIds: string[], expand: boolean,
  size2: number, moreLabel: ResourceStr, customizeLabel: ResourceStr,
  onMore: () => void, onCustomize: () => void): CtxMenuEntry[] {
  const main: CtxMenuEntry[] = []
  const hiddenList: CtxMenuEntry[] = []
  for (let i = 0; i < candidates.length; i++) {
    const entry = candidates[i]
    const sid = CTX_SETTINGS_ID_OF[entry.id] ?? ''
    if (sid !== '' && hiddenIds.indexOf(sid) >= 0) {
      hiddenList.push(entry)
    } else {
      main.push(entry)
    }
  }
  if (expand) {
    const out: CtxMenuEntry[] = hiddenList.slice()
    if (out.length > 0) {
      out.push(new CtxMenuEntry(37, customizeLabel, onCustomize))
    }
    return out
  }
  if (hiddenList.length > 0) {
    main.push(new CtxMenuEntry(36, moreLabel, onMore))
  } else if (main.length > size2) {
    main.push(new CtxMenuEntry(37, customizeLabel, onCustomize))
  }
  return main
}

// 全局唯一的触点菜单状态。锚点是窗口坐标（vp）：菜单由主页收藏或任意网页发起，
// 且网页区域会随工具栏显隐发生位移，窗口坐标不随宿主位移动。
// owner 为发起菜单的标签标识，标签卸载或切换时按 owner 关闭菜单。
@ObservedV2
export class ContextMenuState {
  static readonly RULE_SUB: string = 'rule-sub'
  static readonly TAB_PANEL: string = 'tab-panel'
  static readonly BOOKMARK: string = 'bookmark'
  private static instance: ContextMenuState | null = null

  static getInstance(): ContextMenuState {
    if (ContextMenuState.instance === null) {
      ContextMenuState.instance = new ContextMenuState()
    }
    return ContextMenuState.instance
  }

  @Trace visible: boolean = false
  @Trace entries: CtxMenuEntry[] = []
  @Trace anchorX: number = 0
  @Trace anchorY: number = 0
  @Trace owner: string = ''

  @Trace message: ResourceStr = ''

  show(entries: CtxMenuEntry[], anchorX: number, anchorY: number, owner: string, message: ResourceStr = ''): void {
    if (entries.length === 0) {
      return
    }
    this.message = message
    this.entries = entries
    this.anchorX = anchorX
    this.anchorY = anchorY
    this.owner = owner
    this.visible = true
  }

  hide(): void {
    this.visible = false
  }

  dismissTabMenu(): boolean {
    if (!this.visible || this.owner !== ContextMenuState.TAB_PANEL) {
      return false
    }
    this.hide()
    return true
  }

  hideIfOwner(owner: string): void {
    if (this.owner === owner) {
      this.visible = false
      this.entries = []
      this.owner = ''
    }
  }
}

// 触点锚定卡片菜单（挂在页面根 Stack 最上方的窗口级覆盖层）：
//   · 菜单在根层绘制，位于顶栏/底栏之上，不受 Web 视口边界裁剪；
//   · 卡片宽 min(240vp, min(根区宽,根区高)/7*4)，高 ≤ 根区高 3/5（超出内部滚动）；
//   · 18vp 圆角、上下 12vp 内边距、1vp 描边、menu_text/ctx_menu_bg 配色；
//   · 条目行：左 16vp、右 16vp、上 12vp、下 12vp；行首 20vp 图标（与文字间距 12vp，
//     随文字色着色、垂直居中），文字 14fp、行高 22vp、单行省略；
//   · 定位（锚点为窗口坐标，触点为锚点）：
//       横向：锚点过根区半宽 → 卡片右缘贴触点左侧，否则左缘贴触点右侧；
//             卡片整体钳在 [12vp, 根区宽 - 卡片宽 - 12vp]；
//       纵向：锚点过根区半高 → 向上展开，卡片底缘贴触点，底缘距根区底 ≥ 12vp；
//             否则向下展开，卡片顶缘贴触点，顶缘距根区顶 ≥ 12vp。
//       向上时由固定高度的底对齐容器把卡片底缘钉在触点上，不用卡片高度反推顶边。
//   · 透明触摸层点空白关闭并拦截下层触摸；切换标签或宿主卸载时关闭。
@ComponentV2
export struct ContextMenuPopup {
  private readonly edgeStretch: EdgeStretch = new EdgeStretch(this.getUIContext())
  private menu: ContextMenuState = ContextMenuState.getInstance()
  // 根层覆盖区的实测尺寸与窗口原点（vp）；覆盖区常驻，先于菜单完成测量
  @Local areaW: number = 0
  @Local areaH: number = 0
  @Local originX: number = 0
  @Local originY: number = 0

  private isPanelMenu(): boolean {
    return this.menu.owner === ContextMenuState.TAB_PANEL || this.menu.owner === ContextMenuState.BOOKMARK
  }

  private cardW(): number {
    const short = Math.min(this.areaW, this.areaH)
    if (this.isPanelMenu() || this.menu.owner === ContextMenuState.RULE_SUB) {
      return Math.min(288, short * 3 / 5)
    }
    return Math.min(240, short > 0 ? short / 7 * 4 : 240)
  }

  private itemColor(entry: CtxMenuEntry, icon: boolean): ResourceColor {
    if (entry.destructive) {
      return $r('app.color.tab_menu_close')
    }
    if (this.isPanelMenu()) {
      return icon ? $r('app.color.custom_panel_icon') : $r('app.color.custom_panel_text')
    }
    return $r('app.color.menu_text')
  }

  private cardMaxH(): number {
    return this.areaH > 0 ? this.areaH * 3 / 5 : 400
  }

  private anchorLocalX(): number {
    return this.menu.anchorX - this.originX
  }

  private anchorLocalY(): number {
    return this.menu.anchorY - this.originY
  }

  // 触点位于根区下半 → 向上展开
  private opensUp(): boolean {
    return this.anchorLocalY() > this.areaH / 2
  }

  // 横向：过半宽翻到触点左侧，再按 12vp 边距钳回根区
  private cardLeft(): number {
    const w = this.cardW()
    const x = this.anchorLocalX() > this.areaW / 2 ? this.anchorLocalX() - w : this.anchorLocalX()
    const lo = 12
    const hi = this.areaW - w - 12
    if (hi < lo) {
      return lo
    }
    return Math.min(Math.max(x, lo), hi)
  }

  // 向下展开：卡片顶缘贴触点，距根区顶不少于 12vp
  private downTopEdge(): number {
    return Math.max(12, this.anchorLocalY())
  }

  // 向上展开：卡片底缘贴触点，距根区底不少于 12vp（即底对齐容器的高度）
  private upBottomEdge(): number {
    return Math.max(0, Math.min(this.anchorLocalY(), this.areaH - 12))
  }

  build() {
    Stack() {
      if (this.menu.visible) {
        // 透明触摸层：点空白关闭，并阻断触摸落到下层工具栏/网页
        Column()
          .width('100%')
          .height('100%')
          .backgroundColor(Color.Transparent)
          .onClick(() => {
            this.menu.hide()
          })
        // 展开方向容器：横向占卡片宽，纵向从根区一边贴到卡片贴触点的一边
        Column() {
          Scroll(this.edgeStretch.scroller) {
            Column() {
              if (this.menu.message !== '') {
                Text(this.menu.message)
                  .fontSize(14)
                  .fontColor($r('app.color.menu_text'))
                  .width('100%')
                  .padding({ left: 16, right: 16, top: 8, bottom: 8 })
              }
              ForEach(this.menu.entries, (entry: CtxMenuEntry) => {
                Row() {
                  if (this.menu.message === '') {
                    UiaIcon({ icon: entry.icon ?? ctxMenuIcon(entry.id), iconSize: 20,
                      iconName: entry.icon ? '' : ctxMenuSkinName(entry.id), iconColor: this.itemColor(entry, true) })
                      .margin({ right: 12 })
                  }
                  Text(entry.label)
                    .fontSize(14)
                    .fontColor(this.itemColor(entry, false))
                    .lineHeight(22)
                    .layoutWeight(1)
                    .maxLines(1)
                    .textOverflow({ overflow: TextOverflow.Ellipsis })
                    .textAlign(this.menu.message === '' ? TextAlign.Start : TextAlign.Center)
                }
                  .width('100%')
                  .padding({ left: 16, right: 16, top: 12, bottom: 12 })
                  .alignItems(VerticalAlign.Center)
                  .onClick(() => {
                    this.menu.hide()
                    entry.action()
                  })
              }, (entry: CtxMenuEntry) => `${entry.id}`)
            }
            .width('100%')
          }
          .attributeModifier(this.edgeStretch)
          .scrollBar(BarState.Off)
          .width('100%')
          .constraintSize({ maxHeight: this.cardMaxH() })
          .padding({ top: 12, bottom: 12 })
          .backgroundColor($r('app.color.ctx_menu_bg'))
          .borderRadius(18)
          .border({ width: 1, color: $r('app.color.dialog_border') })
          .clip(true)
          // 240ms alpha + scale(0.9→1) + translateY(10%→0)
          .transition(TransitionEffect.asymmetric(
            TransitionEffect.OPACITY.animation({ duration: 240, curve: Curve.Linear })
              .combine(TransitionEffect.scale({ x: 0.9, y: 0.9 })
                .animation({ duration: 240, curve: Curve.EaseOut }))
              .combine(TransitionEffect.translate({ y: this.cardMaxH() * 0.1 })
                .animation({ duration: 240, curve: Curve.EaseOut })),
            TransitionEffect.OPACITY.animation({ duration: 240, curve: Curve.Linear })
              .combine(TransitionEffect.scale({ x: 0.9, y: 0.9 })
                .animation({ duration: 240, curve: Curve.EaseOut }))
              .combine(TransitionEffect.translate({ y: this.cardMaxH() * 0.1 })
                .animation({ duration: 240, curve: Curve.EaseOut }))
          ))
        }
        .width(this.cardW())
        .height(this.opensUp() ? this.upBottomEdge() : Math.max(0, this.areaH - this.downTopEdge()))
        .justifyContent(this.opensUp() ? FlexAlign.End : FlexAlign.Start)
        .alignItems(HorizontalAlign.Start)
        .position({ x: this.cardLeft(), y: this.opensUp() ? 0 : this.downTopEdge() })
        // 容器只负责把卡片钉在触点上；空白部分不拦截触摸，交给下层透明触摸层关闭菜单
        .hitTestBehavior(HitTestMode.None)
      }
    }
    .width('100%')
    .height('100%')
    // 隐藏时常驻根层但不拦截触摸；显示时整层拦截触摸
    .hitTestBehavior(this.menu.visible ? HitTestMode.Default : HitTestMode.None)
    .onAreaChange((_old: Area, area: Area) => {
      this.areaW = Number(area.width)
      this.areaH = Number(area.height)
      this.originX = Number(area.globalPosition.x)
      this.originY = Number(area.globalPosition.y)
    })
  }
}
