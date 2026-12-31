import { UiaIcon } from './UiaIcon'

@ComponentV2
export struct HomeFavRemoveIcon {
  @Param hitSize: number = 20

  build() {
    Stack() {
      Stack() {
        UiaIcon({ icon: $r('app.media.uia_skin_ic_close'), iconSize: 14,
          iconColor: $r('app.color.feedback_bubble_fg'), imageDraggable: false })
      }
      .width(20)
      .height(20)
      .borderRadius(10)
      .backgroundColor($r('app.color.feedback_bubble_bg'))
    }
    .width(this.hitSize)
    .height(this.hitSize)
  }
}
