import { ViaStandardDialog, ViaStandardDialogAction, dialogActions, dialogSelectionItems } from './ViaStandardDialog'

// 站点例外在确认前只修改临时选项。即时选择模式下，点选直接交给调用方。
@ComponentV2
export struct SiteChoiceDialog {
  @Param @Require title: ResourceStr
  @Param @Require options: ResourceStr[]
  @Param @Require initialIndex: number
  @Param showActions: boolean = true
  @Param deleteLabel: ResourceStr = $r('app.string.delete')
  @Event onPick: (index: number) => void = (_index: number): void => {}
  @Event onCancel: () => void = (): void => {}
  @Event onDelete: () => void = (): void => {}
  @Local selectedIndex: number = -1

  aboutToAppear(): void {
    this.selectedIndex = this.initialIndex
  }

  build() {
    ViaStandardDialog({
      systemBacked: true,
      title: this.title,
      selectable: true,
      items: dialogSelectionItems(this.options, this.selectedIndex, (index: number): void => {
        if (this.showActions) {
          this.selectedIndex = index
        } else {
          this.onPick(index)
        }
      }),
      leadingAction: this.showActions && this.deleteLabel !== '' ?
        new ViaStandardDialogAction(this.deleteLabel, (): void => this.onDelete()) : null,
      actions: this.showActions ? dialogActions((): void => this.onCancel(),
        (): void => this.onPick(this.selectedIndex)) : []
    })
  }
}
