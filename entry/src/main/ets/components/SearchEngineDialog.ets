import { EdgeStretch } from '../common/EdgeStretch'
import { SearchEngineDef } from '../common/SearchEngines'
import { ViaStandardDialog } from './ViaStandardDialog'

@ComponentV2
export struct SearchEngineDialog {
  private readonly edgeStretch: EdgeStretch = new EdgeStretch(this.getUIContext())
  @Param @Require title: ResourceStr
  @Param @Require items: SearchEngineDef[]
  @Param @Require selectedKey: string
  @Event onSelect: (key: string) => void = (_key: string): void => {}

  build() {
    ViaStandardDialog({ systemBacked: true, title: this.title }) {
      Scroll(this.edgeStretch.scroller) {
        Column() {
          ForEach(this.items, (item: SearchEngineDef) => {
            Row({ space: 24 }) {
              Circle({ width: 16, height: 16 })
                .fill(this.selectedKey === item.key ? $r('app.color.accent') : Color.Transparent)
                .stroke(this.selectedKey === item.key ? Color.Transparent : $r('app.color.dialog_border'))
                .strokeWidth(2)
              Text(item.name)
                .fontSize(14)
                .fontColor($r('app.color.fg'))
                .maxLines(1)
                .textOverflow({ overflow: TextOverflow.Ellipsis })
                .layoutWeight(1)
            }
            .width('100%')
            .padding({ left: 16, right: 16, top: 12, bottom: 12 })
            .onClick(() => {
              this.onSelect(item.key)
            })
          }, (item: SearchEngineDef) => item.key)
        }
        .width('100%')
      }
      .attributeModifier(this.edgeStretch)
      .constraintSize({ maxHeight: 384 })
    }
  }
}
