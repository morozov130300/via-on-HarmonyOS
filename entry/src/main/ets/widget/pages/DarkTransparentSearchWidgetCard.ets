// 透明底搭配黑色图标和边框，供浅色壁纸使用。
@Entry
@ComponentV2
struct DarkTransparentSearchWidgetCard {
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
            .colorFilter([
              0, 0, 0, 0, 0,
              0, 0, 0, 0, 0,
              0, 0, 0, 0, 0,
              0, 0, 0, 1, 0
            ])
        }
        .width('100%')
        .height(48)
        .borderRadius(24)
        .border({ width: 2, color: '#000000' })
        .backgroundColor(Color.Transparent)
        .alignItems(VerticalAlign.Center)
      }
      .width('100%')
    }
    .width('100%')
    .height('100%')
    .backgroundColor(Color.Transparent)
    .justifyContent(FlexAlign.Center)
  }
}
