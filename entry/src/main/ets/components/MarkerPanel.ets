import { MarkerState } from '../common/MarkerState'
import { dialogTransition } from '../common/Transitions'

@ComponentV2
export struct MarkerPanel {
  @Param @Require state: MarkerState

  build() {
    Stack({ alignContent: Alignment.Bottom }) {
      if (this.state.visible) {
        Column() {
          Text('标记阅读')
            .fontSize(16)
            .fontWeight(FontWeight.Medium)
            .fontColor($r('app.color.fg'))
            .width('100%')
            .padding({ left: 16, right: 16, top: 14, bottom: 6 })
          Text(this.state.selector === '' ? '点击网页元素以选择' : this.state.selector)
            .fontSize(13)
            .fontColor($r('app.color.fg_secondary'))
            .maxLines(2)
            .textOverflow({ overflow: TextOverflow.Ellipsis })
            .width('100%')
            .padding({ left: 16, right: 16, bottom: 8 })
          Row() {
            MarkerAction({ label: '父级', action: (): void => this.state.parent() })
            MarkerAction({ label: '子级', action: (): void => this.state.child() })
            MarkerAction({ label: this.state.paused ? '继续' : '暂停', action: (): void => {
              this.state.setPaused(!this.state.paused)
            } })
            MarkerAction({ label: '隐藏', action: (): void => this.state.hide() })
          }
          .width('100%')
          .justifyContent(FlexAlign.SpaceEvenly)
          Row() {
            MarkerAction({ label: '清除', action: (): void => this.state.clearSelection() })
            MarkerAction({ label: this.state.preview ? '显示' : '预览', action: (): void => {
              this.state.setPreview(!this.state.preview)
            } })
            MarkerAction({ label: '关闭', action: (): void => this.state.stop() })
          }
          .width('100%')
          .justifyContent(FlexAlign.SpaceEvenly)
          .padding({ bottom: 10 })
        }
        .width('100%')
        .borderRadius({ topLeft: 20, topRight: 20 })
        .backgroundColor($r('app.color.menu_bg'))
        .transition(dialogTransition())
        .hitTestBehavior(HitTestMode.BLOCK_HIERARCHY)
      }
    }
    .width('100%')
    .height('100%')
    .hitTestBehavior(HitTestMode.None)
  }
}

@ComponentV2
struct MarkerAction {
  @Param label: string = ''
  @Event action: () => void = () => {}

  build() {
    Text(this.label)
      .fontSize(14)
      .fontColor($r('app.color.accent'))
      .padding({ left: 10, right: 10, top: 9, bottom: 9 })
      .onClick(() => {
        this.action()
      })
  }
}
