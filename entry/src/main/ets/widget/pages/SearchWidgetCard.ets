import { iconTintMatrix } from '../../common/ColorHex'

// 白色实心搜索卡片使用固定反差配色。
@Entry
@ComponentV2
struct SearchWidgetCard {
  build() {
    Column() {
      FormLink({
        action: 'router',
        abilityName: 'EntryAbility',
        params: { 'uiaCmd': 'uia://search' }
      }) {
        Row() {
          Image($r('app.media.uia_skin_ic_search'))
            .width(24)
            .height(24)
            .margin({ left: 16, right: 16 })
            .colorFilter(iconTintMatrix(0xDE000000))
        }
        .width('100%')
        .height(48)
        .borderRadius(24)
        .backgroundColor('#FFFFFF')
        .alignItems(VerticalAlign.Center)
      }
      .width('100%')
    }
    .width('100%')
    .height('100%')
    .justifyContent(FlexAlign.Center)
  }
}
