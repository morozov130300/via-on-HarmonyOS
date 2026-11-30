function hasText(value: ResourceStr): boolean {
  return typeof value === 'string' && (value as string) !== ''
}

@ComponentV2
export struct SettingNavRow {
  @Param @Require rowLabel: ResourceStr = ''
  @Param rowValue: ResourceStr = ''
  @Param rowDesc: ResourceStr = ''
  @Param searchId: string = ''
  @Event onTapRow: () => void = () => {}
  // 原版 a6/r 行背景 = drawable/p（state_pressed → @color/l=#30808080，两主题同值）
  @Local pressed: boolean = false

  @Monitor('highlighted')
  onHighlightChange(): void {
    if (!this.highlighted) {
      return
    }
    // 原版 ValueAnimator：alpha 85→25→85→0 共 1800ms，四段各 450ms
    this.hlAlpha = 0.333
    this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
      this.hlAlpha = 0.098
    })
    setTimeout(() => {
      this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
        this.hlAlpha = 0.333
      })
    }, 450)
    setTimeout(() => {
      this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
        this.hlAlpha = 0
      })
    }, 900)
    setTimeout(() => {
      this.onHighlightDone()
    }, 1800)
  }

  // 原版 ItemDecoration 高亮：18dp 圆角矩形，颜色随主题亮暗（base/dark 双色资源）
  @Builder
  HlRect() {
    Rect()
      .width('100%')
      .height('100%')
      .radius(18)
      .fill($r('app.color.search_highlight'))
      .opacity(this.hlAlpha)
  }

  build() {
    // 原版 a6/o.java：padding 左右 16 / 上下 20dp；标题 14sp（dimen a_）单行；
    // value 12sp（dimen aa）单行省略；desc 12sp 最多 3 行（o.java b() setMaxLines(3)）
    Column() {
      Text(this.rowLabel)
        .fontSize(14)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
      if (hasText(this.rowValue)) {
        Text(this.rowValue)
          .fontSize(12)
          .fontColor($r('app.color.fg_secondary'))
          .maxLines(1)
          .margin({ top: 2 })
      }
      if (hasText(this.rowDesc)) {
        Text(this.rowDesc)
          .fontSize(12)
          .fontColor($r('app.color.fg_secondary'))
          .maxLines(3)
          .margin({ top: 2 })
      }
    }
    .width('100%')
    .padding({ left: 16, right: 16, top: 20, bottom: 20 })
    .alignItems(HorizontalAlign.Start)
    .backgroundColor(this.pressed ? $r('app.color.dialog_btn_pressed') : Color.Transparent)
    .id(this.searchId !== '' ? this.searchId : `settingNavRow_${this.rowLabel}`)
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
  @Param searchId: string = ''
  @Event onTapRow: () => void = () => {}
  @Event onLongPressRow: () => void = () => {}

  @Monitor('highlighted')
  onHighlightChange(): void {
    if (!this.highlighted) {
      return
    }
    // 原版 ValueAnimator：alpha 85→25→85→0 共 1800ms，四段各 450ms
    this.hlAlpha = 0.333
    this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
      this.hlAlpha = 0.098
    })
    setTimeout(() => {
      this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
        this.hlAlpha = 0.333
      })
    }, 450)
    setTimeout(() => {
      this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
        this.hlAlpha = 0
      })
    }, 900)
    setTimeout(() => {
      this.onHighlightDone()
    }, 1800)
  }

  // 原版 ItemDecoration 高亮：18dp 圆角矩形，颜色随主题亮暗（base/dark 双色资源）
  @Builder
  HlRect() {
    Rect()
      .width('100%')
      .height('100%')
      .radius(18)
      .fill($r('app.color.search_highlight'))
      .opacity(this.hlAlpha)
  }

  build() {
    // 原版 v.xml + w5.d：16dp 圆形复选框 + drawablePadding 24 + 文字 14sp（dimen a_）；
    // CheckBox padding 上下 12dp（a3）→ 行高自适应约 40dp，非固定高
    Row({ space: 24 }) {
      Circle({ width: 16, height: 16 })
        .fill(this.isSelected ? $r('app.color.accent') : Color.Transparent)
        .stroke(this.isSelected ? $r('app.color.accent') : $r('app.color.fg_secondary'))
        .strokeWidth(1.5)
      Text(this.rowLabel)
        .fontSize(14)
        .fontColor($r('app.color.fg'))
        .layoutWeight(1)
        .maxLines(1)
    }
    .width('100%')
    .padding({ left: 28, right: 16, top: 12, bottom: 12 })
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

// 原版 a6.o：整行点击切换，右侧使用 CheckBox 圆形 buttonDrawable。
@ComponentV2
export struct SettingCheckRow {
  @Param @Require rowLabel: ResourceStr = ''
  @Param rowDesc: ResourceStr = ''
  @Param @Require isChecked: boolean = false
  @Param labelMaxLines: number = 1
  @Param searchId: string = ''
  @Event onCheckRow: (isOn: boolean) => void = (isOn: boolean) => {}
  @Param disabled: boolean = false
  @Local pressed: boolean = false

  private setPressed(on: boolean): void {
    // 原版 a6/o.java 的行是高亮由 drawable 状态选择器（android:background 的 state_pressed）
    // 直接切换，无过渡时长、无插值器；故这里同步赋值，不引入补间动画。
    this.pressed = on
  }

  @Monitor('highlighted')
  onHighlightChange(): void {
    if (!this.highlighted) {
      return
    }
    // 原版 ValueAnimator：alpha 85→25→85→0 共 1800ms，四段各 450ms
    this.hlAlpha = 0.333
    this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
      this.hlAlpha = 0.098
    })
    setTimeout(() => {
      this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
        this.hlAlpha = 0.333
      })
    }, 450)
    setTimeout(() => {
      this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
        this.hlAlpha = 0
      })
    }, 900)
    setTimeout(() => {
      this.onHighlightDone()
    }, 1800)
  }

  // 原版 ItemDecoration 高亮：18dp 圆角矩形，颜色随主题亮暗（base/dark 双色资源）
  @Builder
  HlRect() {
    Rect()
      .width('100%')
      .height('100%')
      .radius(18)
      .fill($r('app.color.search_highlight'))
      .opacity(this.hlAlpha)
  }

  build() {
    // 原版 a6/o.java：padding 左右 16 / 上下 20dp；标题 14sp；desc 12sp 最多 3 行；
    // CheckBox 容器高 20dp（o.java:110 y.h(context, 20.0f)），但 buttonDrawable
    // （x8.h.d → drawable/s|r）是 16dp 圆形：未选中描边 2dp #30808080、选中实心 accent。
    Row() {
      Column() {
        Text(this.rowLabel)
          .fontSize(15)
          .fontColor(this.disabled ? $r('app.color.fg_secondary') : $r('app.color.fg'))
          .maxLines(this.labelMaxLines)
        if (hasText(this.rowDesc)) {
          Text(this.rowDesc)
            .fontSize(12)
            .fontColor($r('app.color.fg_secondary'))
            .maxLines(3)
            .margin({ top: 2 })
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
    .padding({ left: 16, right: 16, top: 13, bottom: 13 })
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
