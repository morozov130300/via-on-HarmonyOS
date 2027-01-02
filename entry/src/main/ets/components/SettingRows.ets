import { UiaIcon } from './UiaIcon'

@ComponentV2
export struct SettingNavRow {
  @Param @Require rowLabel: ResourceStr = ''
  @Param disabled: boolean = false
  @Param rowValue: ResourceStr = ''
  @Param rowDesc: ResourceStr = ''
  @Param secondaryTextSpacing: number = 2
  // 行首图标：22vp 黑色蒙版，与文字间距 12vp，经 UiaIcon 按 fg 色着色
  @Param rowIcon: Resource | null = null
  // 搜索定位行 id（与 SettingsSearchIndex 的 targetId 一致）
  @Param searchId: string = ''
  @Event onTapRow: () => void = () => {}
  // 行背景：按压态 #30808080（两主题同值）
  @Local pressed: boolean = false

  build() {
    // padding 左右 16 / 上下 20vp；标题 14sp 单行；
    // value 12sp 单行省略；desc 12sp 最多 3 行
    // 带图标时：图标 22vp（右侧间距 12vp）+ 文字列，行内垂直居中
    Row() {
      if (this.rowIcon !== null) {
        UiaIcon({ icon: this.rowIcon, iconSize: 22, iconColor: $r('app.color.fg') })
          .margin({ right: 12 })
      }
      Column() {
        Text(this.rowLabel)
          .fontSize(14)
          .fontColor(this.disabled ? $r('app.color.fg_secondary') : $r('app.color.fg'))
          .maxLines(1)
        if (this.rowValue !== '') {
          Text(this.rowValue)
            .fontSize(12)
            .fontColor($r('app.color.fg_secondary'))
            .maxLines(1)
            .margin({ top: this.secondaryTextSpacing })
        }
        if (this.rowDesc !== '') {
          Text(this.rowDesc)
            .fontSize(12)
            .fontColor($r('app.color.fg_secondary'))
            .maxLines(3)
            .margin({ top: this.secondaryTextSpacing })
        }
      }
      .layoutWeight(1)
      .alignItems(HorizontalAlign.Start)
    }
    .width('100%')
    .padding({ left: 16, right: 16, top: 20, bottom: 20 })
    .alignItems(VerticalAlign.Center)
    .backgroundColor(this.pressed ? $r('app.color.dialog_btn_pressed') : Color.Transparent)
    .id(this.searchId !== '' ? this.searchId : `settingNavRow_${this.rowLabel}`)
    .enabled(!this.disabled)
    .opacity(this.disabled ? 0.5 : 1)
    .onTouch((event: TouchEvent) => {
      if (event.type === TouchType.Down) {
        this.pressed = true
      } else if (event.type === TouchType.Up || event.type === TouchType.Cancel) {
        this.pressed = false
      }
    })
    .onClick(() => {
      this.onTapRow()
    })
  }
}

@ComponentV2
export struct SettingRadioRow {
  @Param @Require rowLabel: ResourceStr = ''
  @Param @Require isSelected: boolean = false
  @Param compact: boolean = true
  // 行文字字体族：空 = 跟随界面默认（系统字体）
  @Param rowFontFamily: string = ''
  @Param searchId: string = ''
  @Event onTapRow: () => void = () => {}
  @Event onLongPressRow: () => void = () => {}

  build() {
    // 标准行至少 60vp，紧凑行随文字高度自适应。
    Row({ space: 24 }) {
      Circle({ width: 16, height: 16 })
        .fill(this.isSelected ? $r('app.color.accent') : Color.Transparent)
        .stroke(this.isSelected ? $r('app.color.accent') : $r('app.color.fg_secondary'))
        .strokeWidth(1.5)
      Text(this.rowLabel)
        .fontSize(14)
        .fontColor($r('app.color.fg'))
        .fontFamily(this.rowFontFamily)
        .layoutWeight(1)
        .maxLines(1)
    }
    .width('100%')
    .constraintSize({ minHeight: this.compact ? 0 : 60 })
    .padding({ left: 28, right: 16, top: this.compact ? 4 : 20, bottom: this.compact ? 4 : 20 })
    .id(this.searchId !== '' ? this.searchId : `settingRadioRow_${this.rowLabel}`)
    .onClick(() => {
      this.onTapRow()
    })
    .gesture(LongPressGesture()
      .onAction(() => {
        this.onLongPressRow()
      }))
  }
}

@ComponentV2
export struct SettingCheckControl {
  @Param @Require isChecked: boolean = false
  @Param disabled: boolean = false
  @Event onChange: (isOn: boolean) => void = (isOn: boolean) => {}

  build() {
    Circle({ width: 16, height: 16 })
      .fill(this.isChecked ? $r('app.color.accent') : Color.Transparent)
      .stroke(this.isChecked ? $r('app.color.accent') : $r('app.color.fg_secondary'))
      .strokeWidth(2)
      .opacity(this.disabled ? 0.4 : 1)
      .onClick(() => {
        if (!this.disabled) {
          this.onChange(!this.isChecked)
        }
      })
  }
}

// 整行点击切换，右侧使用圆形复选框。
@ComponentV2
export struct SettingCheckRow {
  @Param rowIconName: string = ''
  @Param @Require rowLabel: ResourceStr = ''
  @Param rowDesc: ResourceStr = ''
  @Param secondaryTextSpacing: number = 2
  @Param labelFontSize: number = 15
  // 可选行首图标使用主题图标色，与文字间距 12vp。
  @Param rowIcon: Resource | null = null
  @Param @Require isChecked: boolean = false
  @Param labelMaxLines: number = 1
  @Param searchId: string = ''
  @Event onCheckRow: (isOn: boolean) => void = (isOn: boolean) => {}
  @Param disabled: boolean = false
  @Local pressed: boolean = false

  private setPressed(on: boolean): void {
    // 行高亮由按压态驱动
    // 直接切换，无过渡时长、无插值器；故这里同步赋值，不引入补间动画。
    this.pressed = on
  }

  build() {
    Row() {
      if (this.rowIcon !== null) {
        UiaIcon({ icon: this.rowIcon, iconName: this.rowIconName, iconSize: 24, iconColor: $r('app.color.icon') })
          .margin({ right: 12 })
      }
      Column() {
        Text(this.rowLabel)
          .fontSize(this.labelFontSize)
          .fontColor(this.disabled ? $r('app.color.fg_secondary') : $r('app.color.fg'))
          .maxLines(this.labelMaxLines)
        if (this.rowDesc !== '') {
          Text(this.rowDesc)
            .fontSize(12)
            .fontColor($r('app.color.fg_secondary'))
            .maxLines(3)
            .margin({ top: this.secondaryTextSpacing })
        }
      }
      .alignItems(HorizontalAlign.Start)
      .layoutWeight(1)

      SettingCheckControl({
        isChecked: this.isChecked,
        disabled: this.disabled,
        onChange: (isOn: boolean): void => {
          this.onCheckRow(isOn)
        }
      })
    }
    .width('100%')
    .alignItems(VerticalAlign.Center)
    .padding({ left: 16, right: 16, top: 20, bottom: 20 })
    .backgroundColor(this.pressed ? $r('app.color.dialog_btn_pressed') : Color.Transparent)
    .id(this.searchId !== '' ? this.searchId : `settingCheckRow_${this.rowLabel}`)
    .onTouch((event: TouchEvent) => {
      if (event.type === TouchType.Down) {
        this.setPressed(true)
      } else if (event.type === TouchType.Up || event.type === TouchType.Cancel) {
        this.setPressed(false)
      }
    })
    .onClick(() => {
      this.onCheckRow(!this.isChecked)
    })
  }
}
