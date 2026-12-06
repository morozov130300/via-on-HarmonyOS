if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { ViaIcon } from "@normalized:N&&&entry/src/main/ets/components/ViaIcon&";
import { AppIcon } from "@normalized:N&&&entry/src/main/ets/components/AppIcon&";
import { UiInsets } from "@normalized:N&&&entry/src/main/ets/common/Immersive&";
// 全局唯一标题栏：页面不再各自叠加头部，只在 onReady/onWillAppear 时改写
// 单例 AppBar 的标题与右侧动作；标题栏实体由 Index 根 Stack 渲染一次。
export interface AppBarSlots {
    title: ResourceStr;
    rightText?: ResourceStr;
    rightIcon?: Resource | null;
    rightText2?: ResourceStr;
    rightIcon2?: Resource | null;
    // 原版各页面为右上动作键设置 contentDescription（如 ua/t:103 加号键=ba「添加脚本」）
    rightIconDesc?: Resource;
    rightIcon2Desc?: Resource;
    onBack?: () => void;
    onRight?: () => void;
    onRight2?: () => void;
    onTitle?: () => void;
}
// sys.symbol.* 是 SymbolGlyph 专用资源，Image（ViaIcon 内部）加载不出来 → 槽位空图不可见；
// app.media.* 是 PNG 位图，必须走 ViaIcon 的 SRC_IN 着色。按资源名分流渲染。
function isSymbolResource(icon: Resource): boolean {
    const rec = icon as object as Record<string, Object>;
    const bundle = rec['bundleName'];
    if (typeof bundle === 'string' && bundle === 'sys') {
        return true;
    }
    const id = rec['id'];
    return typeof id === 'number' && id >= 125830000 && id < 126000000;
}
@ObservedV2
export class AppBar {
    private static instance: AppBar | null = null;
    @Trace
    visible: boolean = false;
    @Trace
    title: ResourceStr = '';
    @Trace
    rightText: ResourceStr = '';
    @Trace
    rightIcon: Resource | null = null;
    @Trace
    rightText2: ResourceStr = '';
    @Trace
    rightIcon2: Resource | null = null;
    @Trace
    rightIconDesc: Resource | null = null;
    @Trace
    rightIcon2Desc: Resource | null = null;
    private owner: object | null = null;
    private backAction: (() => void) | null = null;
    private rightAction: (() => void) | null = null;
    private rightAction2: (() => void) | null = null;
    private titleAction: (() => void) | null = null;
    private constructor() {
    }
    static getInstance(): AppBar {
        if (AppBar.instance === null) {
            AppBar.instance = new AppBar();
        }
        return AppBar.instance;
    }
    // 页面在 onReady / onWillAppear 时调用：改写当前显示的标题栏内容（静态网关）
    static show(slots: AppBarSlots, owner: object): void {
        AppBar.getInstance().apply(slots, owner);
    }
    // 页面在 onWillDisappear 时调用：只有自己仍是当前标题栏持有者时才收起
    static maybeHide(owner: object): void {
        AppBar.getInstance().clear(owner);
    }
    private apply(slots: AppBarSlots, owner: object): void {
        this.owner = owner;
        this.title = slots.title;
        this.rightText = slots.rightText ?? '';
        this.rightIcon = slots.rightIcon ?? null;
        this.rightText2 = slots.rightText2 ?? '';
        this.rightIcon2 = slots.rightIcon2 ?? null;
        this.rightIconDesc = slots.rightIconDesc ?? null;
        this.rightIcon2Desc = slots.rightIcon2Desc ?? null;
        this.backAction = slots.onBack ?? null;
        this.rightAction = slots.onRight ?? null;
        this.rightAction2 = slots.onRight2 ?? null;
        this.titleAction = slots.onTitle ?? null;
        this.visible = true;
    }
    private clear(owner: object): void {
        if (this.owner !== owner) {
            return;
        }
        this.owner = null;
        this.backAction = null;
        this.rightAction = null;
        this.rightAction2 = null;
        this.rightIconDesc = null;
        this.rightIcon2Desc = null;
        this.visible = false;
    }
    fireBack(): void {
        if (this.backAction !== null) {
            this.backAction();
        }
    }
    fireRight(): void {
        if (this.rightAction !== null) {
            this.rightAction();
        }
    }
    fireRight2(): void {
        if (this.rightAction2 !== null) {
            this.rightAction2();
        }
    }
    fireTitle(): void {
        if (this.titleAction !== null) {
            this.titleAction();
        }
    }
}
export class AppBarSpacer extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.insets = UiInsets.getInstance();
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
    }
    private insets: UiInsets;
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.height(54 + this.insets.top);
            Column.padding({ top: this.insets.top });
        }, Column);
        Column.pop();
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export class AppBarHeader extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("transparentBackground", (params && "transparentBackground" in params) ? params.transparentBackground : false);
        this.bar = AppBar.getInstance();
        this.insets = UiInsets.getInstance();
        this.dividerHeight = 1;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("transparentBackground", (params && "transparentBackground" in params) ? params.transparentBackground : false);
        this.dividerHeight = 1;
    }
    @Param
    readonly transparentBackground: boolean;
    private bar: AppBar;
    private insets: UiInsets;
    @Local
    dividerHeight: number;
    BarIcon(icon: Resource, size: number, fallbackColor: ResourceColor, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (isSymbolResource(icon)) {
                this.ifElseBranchUpdateFunction(0, () => {
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new AppIcon(this, { icon: icon, iconSize: size, iconColor: fallbackColor }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/AppBar.ets", line: 153, col: 7 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        icon: icon,
                                        iconSize: size,
                                        iconColor: fallbackColor
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    icon: icon, iconSize: size, iconColor: fallbackColor
                                });
                            }
                        }, { name: "AppIcon" });
                    }
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new ViaIcon(this, { icon: icon, iconSize: size, iconColor: fallbackColor }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/AppBar.ets", line: 155, col: 7 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        icon: icon,
                                        iconSize: size,
                                        iconColor: fallbackColor
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    icon: icon, iconSize: size, iconColor: fallbackColor
                                });
                            }
                        }, { name: "ViaIcon" });
                    }
                });
            }
        }, If);
        If.pop();
    }
    aboutToAppear(): void {
        this.dividerHeight = this.getUIContext().px2vp(2);
    }
    // 右侧动作键描述（Resource → string；accessibilityText 重载不接受联合类型）
    private descText(desc: Resource | null): string {
        if (desc === null) {
            return '';
        }
        try {
            return this.getUIContext().getHostContext()!.resourceManager.getStringSync(desc);
        }
        catch (error) {
            return '';
        }
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.bar.visible) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width('100%');
                        Column.padding({ top: this.insets.top });
                        Column.backgroundColor(this.transparentBackground ? Color.Transparent : { "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    }, Column);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Row.create();
                        Row.width('100%');
                        Row.height(54);
                    }, Row);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Stack.create({ alignContent: Alignment.Center });
                        Stack.width(48);
                        Stack.height(52);
                        Stack.padding({ left: 13, right: 13 });
                        Stack.margin({ top: 1, bottom: 1 });
                        Stack.accessibilityText({ "id": 16777626, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Stack.onClick(() => {
                            this.bar.fireBack();
                        });
                    }, Stack);
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new ViaIcon(this, { icon: { "id": 16777974, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 22, iconColor: { "id": 16777880, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/AppBar.ets", line: 180, col: 13 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        icon: { "id": 16777974, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                        iconSize: 22,
                                        iconColor: { "id": 16777880, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    icon: { "id": 16777974, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 22, iconColor: { "id": 16777880, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                });
                            }
                        }, { name: "ViaIcon" });
                    }
                    Stack.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create(this.bar.title);
                        Text.fontSize(16);
                        Text.fontWeight(FontWeight.Bold);
                        Text.fontColor({ "id": 16777881, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.maxLines(1);
                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                        Text.layoutWeight(24);
                        Text.onClick(() => {
                            this.bar.fireTitle();
                        });
                    }, Text);
                    Text.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Blank.create();
                        Blank.layoutWeight(1);
                    }, Blank);
                    Blank.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        If.create();
                        if (this.bar.rightIcon2 !== null) {
                            this.ifElseBranchUpdateFunction(0, () => {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    Stack.create({ alignContent: Alignment.Center });
                                    Stack.width(48);
                                    Stack.height(52);
                                    Stack.padding({ left: 13, right: 13 });
                                    Stack.margin({ top: 1, bottom: 1 });
                                    Stack.accessibilityText(this.descText(this.bar.rightIcon2Desc));
                                    Stack.onClick(() => {
                                        this.bar.fireRight2();
                                    });
                                }, Stack);
                                this.BarIcon.bind(this)(this.bar.rightIcon2, 22, { "id": 16777880, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Stack.pop();
                            });
                        }
                        else if (this.bar.rightText2 !== '') {
                            this.ifElseBranchUpdateFunction(1, () => {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    Text.create(this.bar.rightText2);
                                    Text.fontSize(14);
                                    Text.fontColor({ "id": 16777881, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                    Text.maxLines(1);
                                    Text.textCase(TextCase.UpperCase);
                                    Text.height(52);
                                    Text.padding({ left: 13, right: 13 });
                                    Text.margin({ top: 1, bottom: 1 });
                                    Text.alignSelf(ItemAlign.Center);
                                    Text.onClick(() => {
                                        this.bar.fireRight2();
                                    });
                                }, Text);
                                Text.pop();
                            });
                        }
                        else {
                            this.ifElseBranchUpdateFunction(2, () => {
                            });
                        }
                    }, If);
                    If.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        If.create();
                        if (this.bar.rightIcon !== null) {
                            this.ifElseBranchUpdateFunction(0, () => {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    Stack.create({ alignContent: Alignment.Center });
                                    Stack.width(48);
                                    Stack.height(52);
                                    Stack.padding({ left: 13, right: 13 });
                                    Stack.margin({ top: 1, bottom: 1 });
                                    Stack.accessibilityText(this.descText(this.bar.rightIconDesc));
                                    Stack.onClick(() => {
                                        this.bar.fireRight();
                                    });
                                }, Stack);
                                this.BarIcon.bind(this)(this.bar.rightIcon, 22, { "id": 16777880, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Stack.pop();
                            });
                        }
                        else if (this.bar.rightText !== '') {
                            this.ifElseBranchUpdateFunction(1, () => {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    Text.create(this.bar.rightText);
                                    Text.fontSize(14);
                                    Text.fontColor({ "id": 16777881, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                    Text.maxLines(1);
                                    Text.textCase(TextCase.UpperCase);
                                    Text.height(52);
                                    Text.padding({ left: 13, right: 13 });
                                    Text.margin({ top: 1, bottom: 1 });
                                    Text.alignSelf(ItemAlign.Center);
                                    Text.onClick(() => {
                                        this.bar.fireRight();
                                    });
                                }, Text);
                                Text.pop();
                            });
                        }
                        else {
                            this.ifElseBranchUpdateFunction(2, () => {
                            });
                        }
                    }, If);
                    If.pop();
                    Row.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Divider.create();
                        Divider.vertical(false);
                        Divider.strokeWidth(this.dividerHeight);
                        Divider.color({ "id": 16777879, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    }, Divider);
                    Column.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("transparentBackground" in params) {
            this.updateParam("transparentBackground", params.transparentBackground);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
