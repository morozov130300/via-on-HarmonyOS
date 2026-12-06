if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { consumeSearchTarget, SearchTargetHost } from "@normalized:N&&&entry/src/main/ets/common/SettingsSearchLocator&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { showViaConfirm } from "@normalized:N&&&entry/src/main/ets/components/ViaConfirmDialog&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
import { SettingCheckRow } from "@normalized:N&&&entry/src/main/ets/components/SettingRows&";
// 原版 i8/w.j3()：长按菜单 14 项（顺序与文案逐项对齐，
// id 沿用 TabWeb 已消费的 open_new_tab/open_background/copy_link/share，
// 其余为图片/链接长按动作，见原版 a6.n(id, label) 列表）
class LongPressEntry {
    id: string;
    label: string;
    constructor(id: string, label: string) {
        this.id = id;
        this.label = label;
    }
}
const LONG_PRESS_ENTRIES: LongPressEntry[] = [
    new LongPressEntry('open_background', '后台打开'),
    new LongPressEntry('open_new_tab', '新标签打开'),
    new LongPressEntry('view_image', '查看图片'),
    new LongPressEntry('save_image', '保存图片'),
    new LongPressEntry('download_image', '下载图片'),
    new LongPressEntry('copy_image', '复制图片'),
    new LongPressEntry('share_image', '分享图片'),
    new LongPressEntry('search_by_image', '以图搜图'),
    new LongPressEntry('picture_mode', '看图模式'),
    new LongPressEntry('page_info', '页面信息'),
    new LongPressEntry('mark_ad', '标记广告'),
    new LongPressEntry('copy_link_text', '复制链接文本'),
    new LongPressEntry('scan_qr', '扫描二维码'),
    new LongPressEntry('copy_link', '复制链接'),
    new LongPressEntry('share', '分享')
];
// 原版定制长按菜单行 id（g8/w.i3 targetId）→ 本工程条目 id
const LP_SEARCH_IDS: Record<string, string> = {
    "open_background": "ssi_w_0",
    "open_new_tab": "ssi_w_1",
    "view_image": "ssi_w_2",
    "save_image": "ssi_w_6",
    "download_image": "ssi_w_38",
    "copy_image": "ssi_w_39",
    "share_image": "ssi_w_33",
    "search_by_image": "ssi_w_7",
    "picture_mode": "ssi_w_8",
    "page_info": "ssi_w_22",
    "mark_ad": "ssi_w_23",
    "copy_link_text": "ssi_w_29",
    "scan_qr": "ssi_w_34",
    "copy_link": "ssi_w_3",
    "share": "ssi_w_31"
};
export class SettingsLongPressPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.scroller = new Scroller();
        this.hlX = 0;
        this.hlY = 0;
        this.hlW = 0;
        this.hlH = 0;
        this.hlAlpha = 0;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
        this.hlX = 0;
        this.hlY = 0;
        this.hlW = 0;
        this.hlH = 0;
        this.hlAlpha = 0;
    }
    private settings: AppSettings;
    private navPathStack: NavPathStack;
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777351, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            // 原版 i8/w.a3()：AppBar 右上「重置」，弹确认框后恢复默认（仅隐藏 保存图片）
            rightText: { "id": 16777783, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onRight: () => {
                this.confirmReset();
            },
            onBack: () => {
                this.navPathStack.pop();
            }
        }, this);
    }
    private scroller: Scroller;
    // 搜索定位高亮（页级 overlay，SettingsSearchLocator 触发）
    @Local
    hlX: number;
    @Local
    hlY: number;
    @Local
    hlW: number;
    @Local
    hlH: number;
    @Local
    hlAlpha: number;
    // 原版 ValueAnimator：alpha 85→25→85→0 共 1800ms，四段各 450ms
    showHighlight(x: number, y: number, w: number, h: number): void {
        this.hlX = x;
        this.hlY = y;
        this.hlW = w;
        this.hlH = h;
        this.hlAlpha = 0.333;
        this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
            this.hlAlpha = 0.098;
        });
        setTimeout(() => {
            this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
                this.hlAlpha = 0.333;
            });
        }, 450);
        setTimeout(() => {
            this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
                this.hlAlpha = 0;
            });
        }, 900);
        setTimeout(() => {
            this.hlAlpha = 0;
            this.hlH = 0;
        }, 1800);
    }
    // 原版 ItemDecoration 高亮：18dp 圆角矩形，颜色随主题亮暗（base/dark 双色资源）
    HlBox(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.hlH > 0) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Rect.create();
                        Rect.width(this.hlW);
                        Rect.height(this.hlH);
                        Rect.radius(18);
                        Rect.fill({ "id": 16777925, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Rect.opacity(this.hlAlpha);
                        Rect.position({ x: this.hlX, y: this.hlY });
                    }, Rect);
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
    }
    private consumeTarget(params: string): void {
        const host = new SearchTargetHost(this.scroller, (x: number, y: number, w: number, h: number): void => {
            this.showHighlight(x, y, w, h);
        });
        consumeSearchTarget(this.getUIContext(), params, host);
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            NavDestination.create(() => {
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Column.create();
                    Column.width('100%');
                    Column.height('100%');
                }, Column);
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsLongPressPage.ets", line: 140, col: 9 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {};
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {});
                        }
                    }, { name: "AppBarSpacer" });
                }
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Scroll.create(this.scroller);
                    Scroll.width('100%');
                    Scroll.layoutWeight(1);
                    Scroll.align(Alignment.Top);
                    Scroll.id('searchScroll');
                }, Scroll);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Column.create();
                    Column.width('100%');
                }, Column);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    ForEach.create();
                    const forEachItemGenFunction = _item => {
                        const entry = _item;
                        {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                if (isInitialRender) {
                                    let componentCall = new SettingCheckRow(this, {
                                        rowLabel: entry.label,
                                        searchId: LP_SEARCH_IDS[entry.id] ?? '',
                                        isChecked: !this.isHidden(entry.id),
                                        onCheckRow: (isOn: boolean): void => {
                                            this.setHidden(entry.id, !isOn);
                                        }
                                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsLongPressPage.ets", line: 144, col: 13 });
                                    ViewV2.create(componentCall);
                                    let paramsLambda = () => {
                                        return {
                                            rowLabel: entry.label,
                                            searchId: LP_SEARCH_IDS[entry.id] ?? '',
                                            isChecked: !this.isHidden(entry.id),
                                            onCheckRow: (isOn: boolean): void => {
                                                this.setHidden(entry.id, !isOn);
                                            }
                                        };
                                    };
                                    componentCall.paramsGenerator_ = paramsLambda;
                                }
                                else {
                                    this.updateStateVarsOfChildByElmtId(elmtId, {
                                        rowLabel: entry.label,
                                        searchId: LP_SEARCH_IDS[entry.id] ?? '',
                                        isChecked: !this.isHidden(entry.id)
                                    });
                                }
                            }, { name: "SettingCheckRow" });
                        }
                    };
                    this.forEachUpdateFunction(elmtId, LONG_PRESS_ENTRIES, forEachItemGenFunction, (entry: LongPressEntry) => entry.id, false, false);
                }, ForEach);
                ForEach.pop();
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SettingsLongPressPage" });
            NavDestination.backgroundColor(AppSettings.getInstance().isShowSettingsBackground()
                ? Color.Transparent : { "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            NavDestination.hideTitleBar(true);
            globalThis.Gesture.create(GesturePriority.Low);
            PanGesture.create({ fingers: 1, direction: PanDirection.Horizontal, distance: 44 });
            PanGesture.onActionStart((event: GestureEvent): void => {
                this.settingsEdgeBackTracker.onPanStart(event);
            });
            PanGesture.onActionUpdate((event: GestureEvent): void => {
                const progress: number = this.settingsEdgeBackTracker.onPanUpdate(event);
                if (progress >= 0) {
                    this.slideOffset = `${progress * this.settingsEdgeBackTracker.width()}`;
                }
            });
            PanGesture.onActionEnd((event: GestureEvent): void => {
                const commit: boolean = this.settingsEdgeBackTracker.onPanEnd(event);
                if (commit) {
                    this.navPathStack.pop();
                    return;
                }
                // 未提交：按 b0/d 的结算时长与五次方曲线回弹
                const duration: number = this.settingsEdgeBackTracker.settleDuration(false, event.velocityX);
                this.getUIContext().animateTo({ duration: duration, curve: VIEW_DRAG_CURVE }, () => {
                    this.slideOffset = '0';
                });
            });
            PanGesture.onActionCancel((): void => {
                const duration: number = this.settingsEdgeBackTracker.onPanCancel();
                this.getUIContext().animateTo({ duration: duration, curve: VIEW_DRAG_CURVE }, () => {
                    this.slideOffset = '0';
                });
            });
            PanGesture.pop();
            globalThis.Gesture.pop();
            NavDestination.id('searchRoot');
            NavDestination.overlay({ builder: () => {
                    this.HlBox.call(this);
                } }, { align: Alignment.TopStart });
            NavDestination.translate({ x: this.slideOffset });
            NavDestination.customTransition((operation: NavigationOperation, isEnter: boolean): Array<NavDestinationTransition> | undefined => {
                return buildNavSlide(operation, isEnter, (value: string): void => {
                    this.slideOffset = value;
                });
            });
            NavDestination.onReady((ctx: NavDestinationContext) => {
                this.navPathStack = ctx.pathStack;
                this.consumeTarget(typeof ctx.pathInfo.param === 'string' ? ctx.pathInfo.param : '');
                this.bindAppBar();
            });
            NavDestination.onWillAppear(() => {
                this.bindAppBar();
            });
            NavDestination.onShown(() => {
                this.bindAppBar();
            });
            NavDestination.onWillDisappear(() => {
                AppBar.maybeHide(this);
            });
        }, NavDestination);
        NavDestination.pop();
    }
    private isHidden(id: string): boolean {
        return this.settings.longPressHidden.indexOf(id) >= 0;
    }
    private setHidden(id: string, hidden: boolean): void {
        const next: string[] = [];
        for (let i = 0; i < this.settings.longPressHidden.length; i++) {
            if (this.settings.longPressHidden[i] !== id) {
                next.push(this.settings.longPressHidden[i]);
            }
        }
        if (hidden) {
            next.push(id);
        }
        this.settings.setLongPressHidden(next);
    }
    // 原版 i8/w.a3()：「重置为默认设置」/「你确定继续吗？」→ U1(null) 恢复默认（仅隐藏 保存图片）
    private confirmReset(): void {
        showViaConfirm(this.getUIContext(), {
            title: { "id": 16777786, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            message: { "id": 16777785, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            primaryButton: {
                value: { "id": 16777783, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                    this.settings.setLongPressHidden(['save_image']);
                }
            },
            secondaryButton: {
                value: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                }
            },
            cancel: () => {
            }
        });
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function SettingsLongPressPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new SettingsLongPressPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsLongPressPage.ets", line: 263, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "SettingsLongPressPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("longPressCustom", wrapBuilder(SettingsLongPressPageBuilder));
    }
})();
