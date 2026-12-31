import { iconTintMatrix } from '../../common/ColorHex'

// 深色实心搜索卡片使用固定反差配色。
@Entry
@ComponentV2
struct DarkSearchWidgetCard {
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
            .colorFilter(iconTintMatrix(0xDEFFFFFF))
        }
        .width('100%')
        .height(48)
        .borderRadius(24)
        .backgroundColor('#1C1B1D')
        .alignItems(VerticalAlign.Center)
      }
      .width('100%')
    }
    .width('100%')
    .height('100%')
    .justifyContent(FlexAlign.Center)
  }
}
