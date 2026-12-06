if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import type { TabItem } from '../common/Types';
import { AppIcon } from "@normalized:N&&&entry/src/main/ets/components/AppIcon&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import curves from "@native:ohos.curves";
// 原版 f8/h（查找条）继承 f8/c，f8/c.A1(...) 覆写 Fragment 转场动画：
//   ObjectAnimator alpha 0→1（进场）/ 1→0（退场）
//   + ObjectAnimator translationY：z11 = (f5968o0 & 80) == 80
//       进场 fromY = z11 ? 120 : -120 → 0；退场 0 → z11 ? 120 : -120
//   AnimatorSet.play(alpha).with(translationY).setDuration(160L).setInterpolator(new AccelerateInterpolator())
// 注意插值器设在整个 AnimatorSet 上，alpha 段也是 Accelerate。
// 打开方 k6.ob（c8/k6.java:7887）：gravity = ((W0 == 1 || W0 == 4) ? 48 : 80) | 8388613
//   → 原版恒贴底（gravity 80，从 +120 升起）；本端 Index.ets 同样定位贴底，enter/exit 取 +120。
// 查找条渲染在窗口底部（Index.ets：y = 窗口高 - 条高）。
const FIND_ACCELERATE_CURVE: ICurve = curves.customCurve((t: number): number => t * t);
export class FindBar extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("tab", (params && "tab" in params) ? params.tab : undefined);
        this.onClose = "onClose" in params ? params.onClose : () => { };
        this.query = '';
        this.settings = AppSettings.getInstance();
        this.inputController = new TextInputController();
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("tab", (params && "tab" in params) ? params.tab : undefined);
        this.onClose = "onClose" in params ? params.onClose : () => { };
        this.query = '';
    }
    @Param
    readonly tab: TabItem;
    @Event
    onClose: () => void;
    @Local
    query: string;
    private settings: AppSettings;
    private inputController: TextInputController;
    aboutToAppear(): void {
        // 原版 f8/h.e3()：从 FIND_CACHE 恢复上次查找词（TTL 180 天）
        this.settings.readFindCache().then((text: string) => {
            if (text !== '') {
                this.query = text;
                this.search(text);
            }
        });
    }
    aboutToDisappear(): void {
        // 原版 f8/h.f3()：销毁时缓存当前查找词
        this.settings.saveFindCache(this.query);
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create({ space: 8 });
            Row.width('100%');
            Row.height(48);
            Row.padding({ left: 12, right: 12 });
            Row.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Row.transition(TransitionEffect.asymmetric(TransitionEffect.OPACITY.animation({ duration: 160, curve: FIND_ACCELERATE_CURVE })
                .combine(TransitionEffect.translate({ y: 120 })
                .animation({ duration: 160, curve: FIND_ACCELERATE_CURVE })), TransitionEffect.OPACITY.animation({ duration: 160, curve: FIND_ACCELERATE_CURVE })
                .combine(TransitionEffect.translate({ y: 120 })
                .animation({ duration: 160, curve: FIND_ACCELERATE_CURVE }))));
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ placeholder: { "id": 16777413, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, text: this.query, controller: this.inputController });
            TextInput.layoutWeight(1);
            TextInput.height(36);
            TextInput.fontSize(14);
            TextInput.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.placeholderColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.caretColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.enterKeyType(EnterKeyType.Search);
            TextInput.defaultFocus(true);
            TextInput.onChange((value: string) => {
                this.query = value;
                this.search(value);
            });
            TextInput.onSubmit(() => {
                this.jump(true);
            });
        }, TextInput);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.query.length > 0 && this.tab.matchOrdinal !== -1) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // 原版 f8/h.h3：i11>0 时 i10++ 再展示 "i10/i11"，否则 "i10/0"
                        Text.create(`${this.tab.matchCount > 0 ? this.tab.matchOrdinal + 1 : this.tab.matchOrdinal}/${this.tab.matchCount}`);
                        // 原版 f8/h.h3：i11>0 时 i10++ 再展示 "i10/i11"，否则 "i10/0"
                        Text.fontSize(13);
                        // 原版 f8/h.h3：i11>0 时 i10++ 再展示 "i10/i11"，否则 "i10/0"
                        Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        // 原版 f8/h.h3：i11>0 时 i10++ 再展示 "i10/i11"，否则 "i10/0"
                        Text.maxLines(1);
                    }, Text);
                    // 原版 f8/h.h3：i11>0 时 i10++ 再展示 "i10/i11"，否则 "i10/0"
                    Text.pop();
                });
            }
            // 原版 f8/o.java:50/58/66：向上=jj「上一个」、向下=ji「下一个」、关闭=cancel
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            __Common__.create();
            __Common__.accessibilityText({ "id": 16777598, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            __Common__.onClick(() => {
                this.jump(false);
            });
        }, __Common__);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new 
                    // 原版 f8/o.java:50/58/66：向上=jj「上一个」、向下=ji「下一个」、关闭=cancel
                    AppIcon(this, { icon: { "id": 125832665, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 20 }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/FindBar.ets", line: 67, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            icon: { "id": 125832665, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            iconSize: 20
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        icon: { "id": 125832665, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 20
                    });
                }
            }, { name: "AppIcon" });
        }
        __Common__.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            __Common__.create();
            __Common__.accessibilityText({ "id": 16777597, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            __Common__.onClick(() => {
                this.jump(true);
            });
        }, __Common__);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new AppIcon(this, { icon: { "id": 125832666, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 20 }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/FindBar.ets", line: 72, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            icon: { "id": 125832666, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            iconSize: 20
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        icon: { "id": 125832666, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 20
                    });
                }
            }, { name: "AppIcon" });
        }
        __Common__.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            __Common__.create();
            __Common__.accessibilityText({ "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            __Common__.onClick(() => {
                this.clear();
                this.onClose();
            });
        }, __Common__);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new AppIcon(this, { icon: { "id": 125831487, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 20, iconColor: { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/FindBar.ets", line: 77, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            icon: { "id": 125831487, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            iconSize: 20,
                            iconColor: { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        icon: { "id": 125831487, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 20, iconColor: { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "AppIcon" });
        }
        __Common__.pop();
        Row.pop();
    }
    private search(text: string): void {
        try {
            if (text === '') {
                this.tab.controller.clearMatches();
                this.tab.matchCount = 0;
                this.tab.matchOrdinal = 0;
                return;
            }
            this.tab.controller.searchAllAsync(text);
        }
        catch (error) {
            console.error('searchAllAsync failed');
        }
    }
    private jump(forward: boolean): void {
        try {
            this.tab.controller.searchNext(forward);
        }
        catch (error) {
            console.error('searchNext failed');
        }
    }
    private clear(): void {
        try {
            this.tab.controller.clearMatches();
            this.tab.matchCount = 0;
            this.tab.matchOrdinal = 0;
            this.query = '';
        }
        catch (error) {
            console.error('clearMatches failed');
        }
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("tab" in params) {
            this.updateParam("tab", params.tab);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
