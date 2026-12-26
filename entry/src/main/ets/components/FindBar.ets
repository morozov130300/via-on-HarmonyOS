import { TabItem } from '../common/Types'
import { UiaIcon } from './UiaIcon'
import { AppSettings } from '../common/Settings'
import { curves } from '@kit.ArkUI'

// 查找条：覆写 Fragment 转场动画：
//   ObjectAnimator alpha 0→1（进场）/ 1→0（退场）
//   + ObjectAnimator translationY：z11 = (f5968o0 & 80) == 80
//       进场 fromY = z11 ? 120 : -120 → 0；退场 0 → z11 ? 120 : -120
//   AnimatorSet.play(alpha).with(translationY).setDuration(160L).setInterpolator(new AccelerateInterpolator())
// 注意插值器设在整个 AnimatorSet 上，alpha 段也是 Accelerate。
// 打开时贴底定位（gravity 80），
//   恒贴底（从 +120 升起）；本端 Index.ets 以百分比锚定父容器底沿，不取窗口数值。
const FIND_ACCELERATE_CURVE: ICurve = curves.customCurve((t: number): number => t * t)

@ComponentV2
export struct FindBar {
  @Param @Require tab: TabItem
  // 划词查找预填文本：非空时优先于缓存恢复
  @Param initialText: string = ''
  // 布局 1（顶栏置顶）时查找条贴顶进场，其余贴底
  @Param anchoredTop: boolean = false
  @Event onClose: () => void = () => {}
  @Local query: string = ''
  private settings: AppSettings = AppSettings.getInstance()
  private inputController: TextInputController = new TextInputController()

  aboutToAppear(): void {
    // 预填文本（划词查找）优先；为空则从 FIND_CACHE 恢复上次查找词（TTL 180 秒）
    if (this.initialText !== '') {
      this.query = this.initialText
      this.search(this.initialText)
      return
    }
    this.settings.readFindCache().then((text: string) => {
      if (text !== '') {
        this.query = text
        this.search(text)
      }
    })
  }

  // 查找条在场时再次划词查找：改填新预填文本并立即查找
  @Monitor('initialText')
  onInitialTextChange(): void {
    if (this.initialText !== '') {
      this.query = this.initialText
      this.search(this.initialText)
    }
  }

  aboutToDisappear(): void {
    // 销毁时缓存当前查找词
    this.settings.saveFindCache(this.query)
  }

  build() {
    Row({ space: 8 }) {
      TextInput({ placeholder: $r('app.string.find_in_page'), text: this.query, controller: this.inputController })
        .layoutWeight(1)
        .height(36)
        .fontSize('14fp')
        .backgroundColor(Color.Transparent)
        .border({ width: 1, color: '#30808080' })
        .fontColor($r('app.color.fg'))
        .placeholderColor($r('app.color.fg_secondary'))
        .caretColor($r('app.color.accent'))
        // 获焦全选：预填/恢复文本一次选中，键入即整体替换
        .selectAll(true)
        .id('find_bar_input')
        .onAppear(() => {
          this.getUIContext().getFocusController().requestFocus('find_bar_input')
        })
        .onChange((value: string) => {
          this.query = value
          this.search(value)
        })
      if (this.query.length > 0 && this.tab.matchOrdinal !== -1) {
        // 匹配数>0 时当前匹配序号递增后展示 "i10/i11"，否则 "i10/0"
        Text(`${this.tab.matchCount > 0 ? this.tab.matchOrdinal + 1 : this.tab.matchOrdinal}/${this.tab.matchCount}`)
          .fontSize('13fp')
          .fontColor($r('app.color.fg_secondary'))
          .maxLines(1)
      }
      // 向上=「上一个」、向下=「下一个」、关闭=取消
      UiaIcon({ icon: $r('app.media.uia_skin_ic_prev'), iconName: 'ic_prev', iconSize: 20 })
        .accessibilityText($r('app.string.orig_jj'))
        .onClick(() => {
          this.jump(false)
        })
      UiaIcon({ icon: $r('app.media.uia_skin_ic_next'), iconName: 'ic_next', iconSize: 20 })
        .accessibilityText($r('app.string.orig_ji'))
        .onClick(() => {
          this.jump(true)
        })
      UiaIcon({ icon: $r('app.media.uia_skin_ic_close'), iconName: 'ic_close', iconSize: 20, iconColor: $r('app.color.fg_secondary') })
        .accessibilityText($r('app.string.cancel'))
        .onClick(() => {
          this.resetCounter()
          this.onClose()
        })
    }
    .width('100%')
    .height(48)
    .padding({ left: 12, right: 12 })
    .backgroundColor($r('app.color.page_bg'))
    // 贴底上圆角 50vp、下直角；贴顶反向（内容侧圆角、屏幕缘直角）
    .borderRadius(this.anchoredTop
      ? { topLeft: 0, topRight: 0, bottomLeft: 50, bottomRight: 50 }
      : { topLeft: 50, topRight: 50, bottomLeft: 0, bottomRight: 0 })
    // 160ms Accelerate 的 alpha + translationY 组合转场。
    // 贴底从 +120 升起 / 贴顶从 -120 落下；alpha 与 translate 共用 Accelerate 插值器。
    .transition(TransitionEffect.asymmetric(
      TransitionEffect.OPACITY.animation({ duration: 160, curve: FIND_ACCELERATE_CURVE })
        .combine(TransitionEffect.translate({ y: this.anchoredTop ? -120 : 120 })
          .animation({ duration: 160, curve: FIND_ACCELERATE_CURVE })),
      TransitionEffect.OPACITY.animation({ duration: 160, curve: FIND_ACCELERATE_CURVE })
        .combine(TransitionEffect.translate({ y: this.anchoredTop ? -120 : 120 })
          .animation({ duration: 160, curve: FIND_ACCELERATE_CURVE }))))
  }

  // 空文本/关闭只复位计数显示（ordinal=-1 隐藏），不清除页面高亮——
  // 高亮随页面存在，导航/刷新才消失。
  private resetCounter(): void {
    this.tab.matchOrdinal = -1
    this.tab.matchCount = 0
  }

  private search(text: string): void {
    if (text === '') {
      this.resetCounter()
      return
    }
    try {
      this.tab.controller.searchAllAsync(text)
    } catch (error) {
      console.error('searchAllAsync failed')
    }
  }

  private jump(forward: boolean): void {
    try {
      this.tab.controller.searchNext(forward)
    } catch (error) {
      console.error('searchNext failed')
    }
  }
}
