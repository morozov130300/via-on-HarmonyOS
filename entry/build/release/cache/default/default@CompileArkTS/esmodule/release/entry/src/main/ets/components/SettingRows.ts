if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
function hasText(value: ResourceStr): boolean {
    return typeof value === 'string' && (value as string) !== '';
}
export class SettingNavRow extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("rowLabel", (params && "rowLabel" in params) ? params.rowLabel : '');
        this.initParam("rowValue", (params && "rowValue" in params) ? params.rowValue : '');
        this.initParam("rowDesc", (params && "rowDesc" in params) ? params.rowDesc : '');
        this.initParam("searchId", (params && "searchId" in params) ? params.searchId : '');
        this.onTapRow = "onTapRow" in params ? params.onTapRow : () => { };
        this.pressed = false;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("rowLabel", (params && "rowLabel" in params) ? params.rowLabel : '');
        this.resetParam("rowValue", (params && "rowValue" in params) ? params.rowValue : '');
        this.resetParam("rowDesc", (params && "rowDesc" in params) ? params.rowDesc : '');
        this.resetParam("searchId", (params && "searchId" in params) ? params.searchId : '');
        this.onTapRow = "onTapRow" in params ? params.onTapRow : () => { };
        this.pressed = false;
    }
    @Param
    readonly rowLabel: ResourceStr;
    @Param
    readonly rowValue: ResourceStr;
    @Param
    readonly rowDesc: ResourceStr;
    // 搜索定位行 id（与 SettingsSearchIndex 的 targetId 一致）
    @Param
    readonly searchId: string;
    @Event
    onTapRow: () => void;
    // 原版 a6/r 行背景 = drawable/p（state_pressed → @color/l=#30808080，两主题同值）
    @Local
    pressed: boolean;
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 原版 a6/o.java：padding 左右 16 / 上下 20dp；标题 14sp（dimen a_）单行；
            // value 12sp（dimen aa）单行省略；desc 12sp 最多 3 行（o.java b() setMaxLines(3)）
            Column.create();
            // 原版 a6/o.java：padding 左右 16 / 上下 20dp；标题 14sp（dimen a_）单行；
            // value 12sp（dimen aa）单行省略；desc 12sp 最多 3 行（o.java b() setMaxLines(3)）
            Column.width('100%');
            // 原版 a6/o.java：padding 左右 16 / 上下 20dp；标题 14sp（dimen a_）单行；
            // value 12sp（dimen aa）单行省略；desc 12sp 最多 3 行（o.java b() setMaxLines(3)）
            Column.padding({ left: 16, right: 16, top: 20, bottom: 20 });
            // 原版 a6/o.java：padding 左右 16 / 上下 20dp；标题 14sp（dimen a_）单行；
            // value 12sp（dimen aa）单行省略；desc 12sp 最多 3 行（o.java b() setMaxLines(3)）
            Column.alignItems(HorizontalAlign.Start);
            // 原版 a6/o.java：padding 左右 16 / 上下 20dp；标题 14sp（dimen a_）单行；
            // value 12sp（dimen aa）单行省略；desc 12sp 最多 3 行（o.java b() setMaxLines(3)）
            Column.backgroundColor(this.pressed ? { "id": 16777889, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
            // 原版 a6/o.java：padding 左右 16 / 上下 20dp；标题 14sp（dimen a_）单行；
            // value 12sp（dimen aa）单行省略；desc 12sp 最多 3 行（o.java b() setMaxLines(3)）
            Column.id(this.searchId !== '' ? this.searchId : `settingNavRow_${this.rowLabel}`);
            // 原版 a6/o.java：padding 左右 16 / 上下 20dp；标题 14sp（dimen a_）单行；
            // value 12sp（dimen aa）单行省略；desc 12sp 最多 3 行（o.java b() setMaxLines(3)）
            Column.onTouch((event: TouchEvent) => {
                if (event.type === TouchType.Down) {
                    this.pressed = true;
                }
                else if (event.type === TouchType.Up || event.type === TouchType.Cancel) {
                    this.pressed = false;
                }
            });
            // 原版 a6/o.java：padding 左右 16 / 上下 20dp；标题 14sp（dimen a_）单行；
            // value 12sp（dimen aa）单行省略；desc 12sp 最多 3 行（o.java b() setMaxLines(3)）
            Column.onClick(() => {
                this.onTapRow();
            });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.rowLabel);
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (hasText(this.rowValue)) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create(this.rowValue);
                        Text.fontSize(12);
                        Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.maxLines(1);
                        Text.margin({ top: 2 });
                    }, Text);
                    Text.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (hasText(this.rowDesc)) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create(this.rowDesc);
                        Text.fontSize(12);
                        Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.maxLines(3);
                        Text.margin({ top: 2 });
                    }, Text);
                    Text.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        // 原版 a6/o.java：padding 左右 16 / 上下 20dp；标题 14sp（dimen a_）单行；
        // value 12sp（dimen aa）单行省略；desc 12sp 最多 3 行（o.java b() setMaxLines(3)）
        Column.pop();
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("rowLabel" in params) {
            this.updateParam("rowLabel", params.rowLabel);
        }
        if ("rowValue" in params) {
            this.updateParam("rowValue", params.rowValue);
        }
        if ("rowDesc" in params) {
            this.updateParam("rowDesc", params.rowDesc);
        }
        if ("searchId" in params) {
            this.updateParam("searchId", params.searchId);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export class SettingRadioRow extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("rowLabel", (params && "rowLabel" in params) ? params.rowLabel : '');
        this.initParam("isSelected", (params && "isSelected" in params) ? params.isSelected : false);
        this.initParam("searchId", (params && "searchId" in params) ? params.searchId : '');
        this.onTapRow = "onTapRow" in params ? params.onTapRow : () => { };
        this.onLongPressRow = "onLongPressRow" in params ? params.onLongPressRow : () => { };
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("rowLabel", (params && "rowLabel" in params) ? params.rowLabel : '');
        this.resetParam("isSelected", (params && "isSelected" in params) ? params.isSelected : false);
        this.resetParam("searchId", (params && "searchId" in params) ? params.searchId : '');
        this.onTapRow = "onTapRow" in params ? params.onTapRow : () => { };
        this.onLongPressRow = "onLongPressRow" in params ? params.onLongPressRow : () => { };
    }
    @Param
    readonly rowLabel: ResourceStr;
    @Param
    readonly isSelected: boolean;
    @Param
    readonly searchId: string;
    @Event
    onTapRow: () => void;
    @Event
    onLongPressRow: () => void;
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 原版 v.xml + w5.d：16dp 圆形复选框 + drawablePadding 24 + 文字 14sp（dimen a_）；
            // CheckBox padding 上下 12dp（a3）→ 行高自适应约 40dp，非固定高
            Row.create({ space: 24 });
            // 原版 v.xml + w5.d：16dp 圆形复选框 + drawablePadding 24 + 文字 14sp（dimen a_）；
            // CheckBox padding 上下 12dp（a3）→ 行高自适应约 40dp，非固定高
            Row.width('100%');
            // 原版 v.xml + w5.d：16dp 圆形复选框 + drawablePadding 24 + 文字 14sp（dimen a_）；
            // CheckBox padding 上下 12dp（a3）→ 行高自适应约 40dp，非固定高
            Row.padding({ left: 28, right: 16, top: 12, bottom: 12 });
            // 原版 v.xml + w5.d：16dp 圆形复选框 + drawablePadding 24 + 文字 14sp（dimen a_）；
            // CheckBox padding 上下 12dp（a3）→ 行高自适应约 40dp，非固定高
            Row.id(this.searchId !== '' ? this.searchId : `settingRadioRow_${this.rowLabel}`);
            // 原版 v.xml + w5.d：16dp 圆形复选框 + drawablePadding 24 + 文字 14sp（dimen a_）；
            // CheckBox padding 上下 12dp（a3）→ 行高自适应约 40dp，非固定高
            Row.onClick(() => {
                this.onTapRow();
            });
            globalThis.Gesture.create(GesturePriority.Low);
            LongPressGesture.create();
            LongPressGesture.onAction(() => {
                this.onLongPressRow();
            });
            LongPressGesture.pop();
            globalThis.Gesture.pop();
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Circle.create({ width: 16, height: 16 });
            Circle.fill(this.isSelected ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
            Circle.stroke(this.isSelected ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Circle.strokeWidth(1.5);
        }, Circle);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.rowLabel);
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.layoutWeight(1);
            Text.maxLines(1);
        }, Text);
        Text.pop();
        // 原版 v.xml + w5.d：16dp 圆形复选框 + drawablePadding 24 + 文字 14sp（dimen a_）；
        // CheckBox padding 上下 12dp（a3）→ 行高自适应约 40dp，非固定高
        Row.pop();
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("rowLabel" in params) {
            this.updateParam("rowLabel", params.rowLabel);
        }
        if ("isSelected" in params) {
            this.updateParam("isSelected", params.isSelected);
        }
        if ("searchId" in params) {
            this.updateParam("searchId", params.searchId);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export class SettingCheckControl extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("isChecked", (params && "isChecked" in params) ? params.isChecked : false);
        this.initParam("disabled", (params && "disabled" in params) ? params.disabled : false);
        this.onChange = "onChange" in params ? params.onChange : (isOn: boolean) => { };
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("isChecked", (params && "isChecked" in params) ? params.isChecked : false);
        this.resetParam("disabled", (params && "disabled" in params) ? params.disabled : false);
        this.onChange = "onChange" in params ? params.onChange : (isOn: boolean) => { };
    }
    @Param
    readonly isChecked: boolean;
    @Param
    readonly disabled: boolean;
    @Event
    onChange: (isOn: boolean) => void;
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Circle.create({ width: 16, height: 16 });
            Circle.fill(this.isChecked ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
            Circle.stroke(this.isChecked ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Circle.strokeWidth(2);
            Circle.opacity(this.disabled ? 0.4 : 1);
            Circle.onClick(() => {
                if (!this.disabled) {
                    this.onChange(!this.isChecked);
                }
            });
        }, Circle);
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("isChecked" in params) {
            this.updateParam("isChecked", params.isChecked);
        }
        if ("disabled" in params) {
            this.updateParam("disabled", params.disabled);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export class SettingCheckRow extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("rowLabel", (params && "rowLabel" in params) ? params.rowLabel : '');
        this.initParam("rowDesc", (params && "rowDesc" in params) ? params.rowDesc : '');
        this.initParam("isChecked", (params && "isChecked" in params) ? params.isChecked : false);
        this.initParam("labelMaxLines", (params && "labelMaxLines" in params) ? params.labelMaxLines : 1);
        this.initParam("searchId", (params && "searchId" in params) ? params.searchId : '');
        this.onCheckRow = "onCheckRow" in params ? params.onCheckRow : (isOn: boolean) => { };
        this.initParam("disabled", (params && "disabled" in params) ? params.disabled : false);
        this.pressed = false;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("rowLabel", (params && "rowLabel" in params) ? params.rowLabel : '');
        this.resetParam("rowDesc", (params && "rowDesc" in params) ? params.rowDesc : '');
        this.resetParam("isChecked", (params && "isChecked" in params) ? params.isChecked : false);
        this.resetParam("labelMaxLines", (params && "labelMaxLines" in params) ? params.labelMaxLines : 1);
        this.resetParam("searchId", (params && "searchId" in params) ? params.searchId : '');
        this.onCheckRow = "onCheckRow" in params ? params.onCheckRow : (isOn: boolean) => { };
        this.resetParam("disabled", (params && "disabled" in params) ? params.disabled : false);
        this.pressed = false;
    }
    @Param
    readonly rowLabel: ResourceStr;
    @Param
    readonly rowDesc: ResourceStr;
    @Param
    readonly isChecked: boolean;
    @Param
    readonly labelMaxLines: number;
    @Param
    readonly searchId: string;
    @Event
    onCheckRow: (isOn: boolean) => void;
    @Param
    readonly disabled: boolean;
    @Local
    pressed: boolean;
    private setPressed(on: boolean): void {
        // 原版 a6/o.java 的行是高亮由 drawable 状态选择器（android:background 的 state_pressed）
        // 直接切换，无过渡时长、无插值器；故这里同步赋值，不引入补间动画。
        this.pressed = on;
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 原版 a6/o.java：padding 左右 16 / 上下 20dp；标题 14sp；desc 12sp 最多 3 行；
            // CheckBox 容器高 20dp（o.java:110 y.h(context, 20.0f)），但 buttonDrawable
            // （x8.h.d → drawable/s|r）是 16dp 圆形：未选中描边 2dp #30808080、选中实心 accent。
            Row.create();
            // 原版 a6/o.java：padding 左右 16 / 上下 20dp；标题 14sp；desc 12sp 最多 3 行；
            // CheckBox 容器高 20dp（o.java:110 y.h(context, 20.0f)），但 buttonDrawable
            // （x8.h.d → drawable/s|r）是 16dp 圆形：未选中描边 2dp #30808080、选中实心 accent。
            Row.width('100%');
            // 原版 a6/o.java：padding 左右 16 / 上下 20dp；标题 14sp；desc 12sp 最多 3 行；
            // CheckBox 容器高 20dp（o.java:110 y.h(context, 20.0f)），但 buttonDrawable
            // （x8.h.d → drawable/s|r）是 16dp 圆形：未选中描边 2dp #30808080、选中实心 accent。
            Row.alignItems(VerticalAlign.Center);
            // 原版 a6/o.java：padding 左右 16 / 上下 20dp；标题 14sp；desc 12sp 最多 3 行；
            // CheckBox 容器高 20dp（o.java:110 y.h(context, 20.0f)），但 buttonDrawable
            // （x8.h.d → drawable/s|r）是 16dp 圆形：未选中描边 2dp #30808080、选中实心 accent。
            Row.padding({ left: 16, right: 16, top: 13, bottom: 13 });
            // 原版 a6/o.java：padding 左右 16 / 上下 20dp；标题 14sp；desc 12sp 最多 3 行；
            // CheckBox 容器高 20dp（o.java:110 y.h(context, 20.0f)），但 buttonDrawable
            // （x8.h.d → drawable/s|r）是 16dp 圆形：未选中描边 2dp #30808080、选中实心 accent。
            Row.backgroundColor(this.pressed ? { "id": 16777889, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
            // 原版 a6/o.java：padding 左右 16 / 上下 20dp；标题 14sp；desc 12sp 最多 3 行；
            // CheckBox 容器高 20dp（o.java:110 y.h(context, 20.0f)），但 buttonDrawable
            // （x8.h.d → drawable/s|r）是 16dp 圆形：未选中描边 2dp #30808080、选中实心 accent。
            Row.id(this.searchId !== '' ? this.searchId : `settingCheckRow_${this.rowLabel}`);
            // 原版 a6/o.java：padding 左右 16 / 上下 20dp；标题 14sp；desc 12sp 最多 3 行；
            // CheckBox 容器高 20dp（o.java:110 y.h(context, 20.0f)），但 buttonDrawable
            // （x8.h.d → drawable/s|r）是 16dp 圆形：未选中描边 2dp #30808080、选中实心 accent。
            Row.onTouch((event: TouchEvent) => {
                if (event.type === TouchType.Down) {
                    this.setPressed(true);
                }
                else if (event.type === TouchType.Up || event.type === TouchType.Cancel) {
                    this.setPressed(false);
                }
            });
            // 原版 a6/o.java：padding 左右 16 / 上下 20dp；标题 14sp；desc 12sp 最多 3 行；
            // CheckBox 容器高 20dp（o.java:110 y.h(context, 20.0f)），但 buttonDrawable
            // （x8.h.d → drawable/s|r）是 16dp 圆形：未选中描边 2dp #30808080、选中实心 accent。
            Row.onClick(() => {
                this.onCheckRow(!this.isChecked);
            });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.alignItems(HorizontalAlign.Start);
            Column.layoutWeight(1);
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.rowLabel);
            Text.fontSize(15);
            Text.fontColor(this.disabled ? { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(this.labelMaxLines);
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (hasText(this.rowDesc)) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create(this.rowDesc);
                        Text.fontSize(12);
                        Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.maxLines(3);
                        Text.margin({ top: 2 });
                    }, Text);
                    Text.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        Column.pop();
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new SettingCheckControl(this, {
                        isChecked: this.isChecked,
                        disabled: this.disabled,
                        onChange: (isOn: boolean): void => {
                            this.onCheckRow(isOn);
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/SettingRows.ets", line: 151, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            isChecked: this.isChecked,
                            disabled: this.disabled,
                            onChange: (isOn: boolean): void => {
                                this.onCheckRow(isOn);
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        isChecked: this.isChecked,
                        disabled: this.disabled
                    });
                }
            }, { name: "SettingCheckControl" });
        }
        // 原版 a6/o.java：padding 左右 16 / 上下 20dp；标题 14sp；desc 12sp 最多 3 行；
        // CheckBox 容器高 20dp（o.java:110 y.h(context, 20.0f)），但 buttonDrawable
        // （x8.h.d → drawable/s|r）是 16dp 圆形：未选中描边 2dp #30808080、选中实心 accent。
        Row.pop();
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("rowLabel" in params) {
            this.updateParam("rowLabel", params.rowLabel);
        }
        if ("rowDesc" in params) {
            this.updateParam("rowDesc", params.rowDesc);
        }
        if ("isChecked" in params) {
            this.updateParam("isChecked", params.isChecked);
        }
        if ("labelMaxLines" in params) {
            this.updateParam("labelMaxLines", params.labelMaxLines);
        }
        if ("searchId" in params) {
            this.updateParam("searchId", params.searchId);
        }
        if ("disabled" in params) {
            this.updateParam("disabled", params.disabled);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
