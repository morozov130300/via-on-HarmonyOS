if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { ViaIcon } from "@normalized:N&&&entry/src/main/ets/components/ViaIcon&";
import { UiInsets } from "@normalized:N&&&entry/src/main/ets/common/Immersive&";
export class SettingsHeader extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("headerTitle", (params && "headerTitle" in params) ? params.headerTitle : '');
        this.initParam("rightText", (params && "rightText" in params) ? params.rightText : '');
        this.initParam("rightIcon", (params && "rightIcon" in params) ? params.rightIcon : null);
        this.initParam("rightText2", (params && "rightText2" in params) ? params.rightText2 : '');
        this.initParam("rightIcon2", (params && "rightIcon2" in params) ? params.rightIcon2 : null);
        this.onBack = "onBack" in params ? params.onBack : () => {
        };
        this.onRight = "onRight" in params ? params.onRight : () => {
        };
        this.onRight2 = "onRight2" in params ? params.onRight2 : () => {
        };
        this.insets = UiInsets.getInstance();
        this.dividerHeight = 1;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("headerTitle", (params && "headerTitle" in params) ? params.headerTitle : '');
        this.resetParam("rightText", (params && "rightText" in params) ? params.rightText : '');
        this.resetParam("rightIcon", (params && "rightIcon" in params) ? params.rightIcon : null);
        this.resetParam("rightText2", (params && "rightText2" in params) ? params.rightText2 : '');
        this.resetParam("rightIcon2", (params && "rightIcon2" in params) ? params.rightIcon2 : null);
        this.onBack = "onBack" in params ? params.onBack : () => {
        };
        this.onRight = "onRight" in params ? params.onRight : () => {
        };
        this.onRight2 = "onRight2" in params ? params.onRight2 : () => {
        };
        this.dividerHeight = 1;
    }
    @Param
    readonly headerTitle: ResourceStr;
    @Param
    readonly rightText: ResourceStr;
    @Param
    readonly rightIcon: Resource | null;
    @Param
    readonly rightText2: ResourceStr;
    @Param
    readonly rightIcon2: Resource | null;
    @Event
    onBack: () => void;
    @Event
    onRight: () => void;
    @Event
    onRight2: () => void;
    private insets: UiInsets;
    @Local
    dividerHeight: number;
    aboutToAppear(): void {
        this.dividerHeight = this.getUIContext().px2vp(2);
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ top: this.insets.top });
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
            Stack.onClick(() => {
                this.onBack();
            });
        }, Stack);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new ViaIcon(this, { icon: { "id": 16777974, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 22, iconColor: { "id": 16777880, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/SettingsHeader.ets", line: 28, col: 11 });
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
            Text.create(this.headerTitle);
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777881, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            Text.height('100%');
            Text.alignSelf(ItemAlign.Center);
            Text.layoutWeight(24);
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
            Blank.layoutWeight(1);
        }, Blank);
        Blank.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.rightIcon2 !== null) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Stack.create({ alignContent: Alignment.Center });
                        Stack.width(48);
                        Stack.height(52);
                        Stack.padding({ left: 13, right: 13 });
                        Stack.margin({ top: 1, bottom: 1 });
                        Stack.onClick(() => {
                            this.onRight2();
                        });
                    }, Stack);
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new ViaIcon(this, { icon: this.rightIcon2, iconSize: 22, iconColor: { "id": 16777880, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/SettingsHeader.ets", line: 53, col: 13 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        icon: this.rightIcon2,
                                        iconSize: 22,
                                        iconColor: { "id": 16777880, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    icon: this.rightIcon2, iconSize: 22, iconColor: { "id": 16777880, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                });
                            }
                        }, { name: "ViaIcon" });
                    }
                    Stack.pop();
                });
            }
            else if (this.rightText2 !== '') {
                this.ifElseBranchUpdateFunction(1, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create(this.rightText2);
                        Text.fontSize(14);
                        Text.fontColor({ "id": 16777881, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.maxLines(1);
                        Text.textCase(TextCase.UpperCase);
                        Text.height(52);
                        Text.padding({ left: 13, right: 13 });
                        Text.margin({ top: 1, bottom: 1 });
                        Text.alignSelf(ItemAlign.Center);
                        Text.onClick(() => {
                            this.onRight2();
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
            if (this.rightIcon !== null) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Stack.create({ alignContent: Alignment.Center });
                        Stack.width(48);
                        Stack.height(52);
                        Stack.padding({ left: 13, right: 13 });
                        Stack.margin({ top: 1, bottom: 1 });
                        Stack.onClick(() => {
                            this.onRight();
                        });
                    }, Stack);
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new ViaIcon(this, { icon: this.rightIcon, iconSize: 22, iconColor: { "id": 16777880, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/SettingsHeader.ets", line: 78, col: 13 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        icon: this.rightIcon,
                                        iconSize: 22,
                                        iconColor: { "id": 16777880, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    icon: this.rightIcon, iconSize: 22, iconColor: { "id": 16777880, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                });
                            }
                        }, { name: "ViaIcon" });
                    }
                    Stack.pop();
                });
            }
            else if (this.rightText !== '') {
                this.ifElseBranchUpdateFunction(1, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create(this.rightText);
                        Text.fontSize(14);
                        Text.fontColor({ "id": 16777881, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.maxLines(1);
                        Text.textCase(TextCase.UpperCase);
                        Text.height(52);
                        Text.padding({ left: 13, right: 13 });
                        Text.margin({ top: 1, bottom: 1 });
                        Text.alignSelf(ItemAlign.Center);
                        Text.onClick(() => {
                            this.onRight();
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
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("headerTitle" in params) {
            this.updateParam("headerTitle", params.headerTitle);
        }
        if ("rightText" in params) {
            this.updateParam("rightText", params.rightText);
        }
        if ("rightIcon" in params) {
            this.updateParam("rightIcon", params.rightIcon);
        }
        if ("rightText2" in params) {
            this.updateParam("rightText2", params.rightText2);
        }
        if ("rightIcon2" in params) {
            this.updateParam("rightIcon2", params.rightIcon2);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
