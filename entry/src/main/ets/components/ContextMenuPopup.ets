// 触点锚定卡片菜单条目：
// id = 数字 id（0=后台打开 1=新标签打开 2=查看图片 3=复制链接 6=保存图片
// 7=以图搜图 8=看图模式 14=编辑 15=删除 22=页面信息 23=标记广告 29=复制链接文本
// 31=分享 32=排序 33=分享图片 34=扫描二维码 35=自由复制 36=更多选项 37=定制菜单
// 38=下载图片 39=复制图片）；hiddenctxmenus 过滤与「更多选项」展开均按此 id 匹配。
export class CtxMenuEntry {
  id: number
  label: ResourceStr
  action: () => void

  constructor(id: number, label: ResourceStr, action: () => void) {
    this.id = id
    this.label = label
    this.action = action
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
    return main
  }
  if (main.length > size2) {
    main.push(new CtxMenuEntry(37, customizeLabel, onCustomize))
  }
  return main
}

// 触点锚定卡片菜单：
//   · 40% 黑遮罩（style n backgroundDimAmount=0.4），点遮罩关闭
//   · 卡片宽 min(240dp, min(屏宽,屏高)/7*4)，高 ≤ 屏高 3/5（超出内部滚动）
//   · 18dp 圆角、上下 12dp 内边距、1dp #30808080 描边
//   · 底色 drawable u/v：浅色 #ffffff、深色 #1c1b1d（本工程 ctx_menu_bg）
//   · 条目 layout/v.xml + style a6：14sp、行距+4dp、左右 16dp/上下 12dp 内边距
//   · 定位 i0()：x>半宽翻到触点左侧、y>半高向上展开，边距 12dp
//   · 进出场：240ms alpha + scale(0.9→1, pivot 50%/100%) +
//     translateY(10%→0)（bounce 插值）
// 触点坐标相对宿主 Stack 左上角（vp）；viewport 传 0 时用本组件实测尺寸。
@ComponentV2
export struct ContextMenuPopup {
  @Param visible: boolean = false
  @Param entries: CtxMenuEntry[] = []
  @Param anchorX: number = 0
  @Param anchorY: number = 0
  @Param viewportW: number = 0
  @Param viewportH: number = 0
  @Param screenW: number = 0
  @Param screenH: number = 0
  @Param screenAnchorY: number = -1
  @Event onClose: () => void = () => {}
  @Local selfW: number = 0
  @Local selfH: number = 0
  @Local cardH: number = 0

  private vw(): number {
    return this.viewportW > 0 ? this.viewportW : this.selfW
  }

  private vh(): number {
    return this.viewportH > 0 ? this.viewportH : this.selfH
  }

  // 卡片宽 = min(240, min(视口宽, 视口高)/7*4)
  private cardW(): number {
    const short = Math.min(this.vw(), this.vh())
    return Math.min(240, short > 0 ? short / 7 * 4 : 240)
  }

  // 高上限 = 视口高 3/5
  private cardMaxH(): number {
    return this.vh() > 0 ? this.vh() * 3 / 5 : 400
  }

  // x>半宽翻到触点左侧（卡片右缘贴触点），边距 12dp，越界钳回
  private cardX(): number {
    const w = this.cardW()
    const x = this.anchorX > (this.screenW > 0 ? this.screenW : this.vw()) / 2
      ? this.anchorX - w : this.anchorX
    const lo = 12
    const hi = this.vw() - w - 12
    if (hi < lo) {
      return lo
    }
    return Math.min(Math.max(x, lo), hi)
  }

  // y>半高向上展开（卡片底缘贴触点），否则向下；12dp 钳制
  private cardY(): number {
    const h = Math.min(this.cardH > 0 ? this.cardH : this.estimateH(), this.cardMaxH())
    const flipY = this.screenAnchorY >= 0 ? this.screenAnchorY : this.anchorY
    const y = flipY > (this.screenH > 0 ? this.screenH : this.vh()) / 2
      ? this.anchorY - h : this.anchorY
    const lo = 12
    const hi = this.vh() - h - 12
    if (hi < lo) {
      return lo
    }
    return Math.min(Math.max(y, lo), hi)
  }

  // 测量前的高度估算：条目高 ≈ 14sp 行高(18) + 上下 12 padding = 42，另加卡片上下 12
  private estimateH(): number {
    return this.entries.length * 42 + 24
  }

  build() {
    if (this.visible) {
      Stack() {
        // 清除 FLAG_DIM_BEHIND：背景不压暗，但空白区域仍可点击关闭
        Column()
          .width('100%')
          .height('100%')
          .backgroundColor(Color.Transparent)
          .onClick(() => {
            this.onClose()
          })
        // 卡片（超出 3/5 屏高时内部滚动）
        Scroll() {
          Column() {
            ForEach(this.entries, (entry: CtxMenuEntry) => {
              Text(entry.label)
                .fontSize(14)
                .fontColor($r('app.color.menu_text'))
                .lineHeight(18)
                .width('100%')
                .padding({ left: 16, right: 16, top: 12, bottom: 12 })
                .maxLines(1)
                .textOverflow({ overflow: TextOverflow.Ellipsis })
                .textAlign(TextAlign.Start)
                .onClick(() => {
                  this.onClose()
                  entry.action()
                })
            }, (entry: CtxMenuEntry) => `${entry.id}`)
          }
          .width('100%')
          .onAreaChange((_old: Area, area: Area) => {
            this.cardH = Number(area.height)
          })
        }
        .scrollBar(BarState.Off)
        .width(this.cardW())
        .constraintSize({ maxHeight: this.cardMaxH() })
        .padding({ top: 12, bottom: 12 })
        .backgroundColor($r('app.color.ctx_menu_bg'))
        .borderRadius(18)
        .border({ width: 1, color: $r('app.color.dialog_border') })
        .position({ x: this.cardX(), y: this.cardY() })
        .clip(true)
        // 240ms alpha + scale(0.9→1, 底部中心轴点) + translateY(10%→0)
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
      .width('100%')
      .height('100%')
      .hitTestBehavior(HitTestMode.Transparent)
      .onAreaChange((_old: Area, area: Area) => {
        this.selfW = Number(area.width)
        this.selfH = Number(area.height)
      })
    }
  }
}
