if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { consumeSearchTarget, SearchTargetHost } from "@normalized:N&&&entry/src/main/ets/common/SettingsSearchLocator&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { uaByKey } from "@normalized:N&&&entry/src/main/ets/common/UaTable&";
import { SettingNavRow } from "@normalized:N&&&entry/src/main/ets/components/SettingRows&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
export class SiteSettingsPage extends ViewV2 {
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
            title: { "id": 16777821, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSettingsPage.ets", line: 89, col: 9 });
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
                    Column.padding({ bottom: 20 });
                }, Column);
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // q(1, c0 所有网站) → hb/w6
                            SettingNavRow(this, {
                                rowLabel: { "id": 16777289, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_y4_1',
                                onTapRow: () => {
                                    this.navPathStack.pushPathByName('siteAll', '', true);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSettingsPage.ets", line: 93, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777289, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_y4_1',
                                    onTapRow: () => {
                                        this.navPathStack.pushPathByName('siteAll', '', true);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777289, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_y4_1'
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // l(R1 内容)
                    Text.create({ "id": 16777242, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // l(R1 内容)
                    Text.fontSize(13);
                    // l(R1 内容)
                    Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // l(R1 内容)
                    Text.width('100%');
                    // l(R1 内容)
                    Text.padding({ left: 16, top: 14, bottom: 4 });
                }, Text);
                // l(R1 内容)
                Text.pop();
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // q(14, ua 字体大小, "%d%%") → jb/k5
                            SettingNavRow(this, {
                                rowLabel: { "id": 16777833, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_settings_site_TextSizeSettingsFragment_1',
                                rowValue: `${this.settings.textZoom}%`,
                                onTapRow: () => {
                                    this.navPathStack.pushPathByName('fontSettings', '', true);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSettingsPage.ets", line: 106, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777833, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'mark_via_settings_site_TextSizeSettingsFragment_1',
                                    rowValue: `${this.settings.textZoom}%`,
                                    onTapRow: () => {
                                        this.navPathStack.pushPathByName('fontSettings', '', true);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777833, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_settings_site_TextSizeSettingsFragment_1',
                                rowValue: `${this.settings.textZoom}%`
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // q(3, bh 浏览器标识, 全局 UA 名) → jb/v5
                            SettingNavRow(this, {
                                rowLabel: { "id": 16777319, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_settings_site_UserAgentSettingsFragment_1',
                                rowValue: this.uaLabel(),
                                onTapRow: () => {
                                    this.navPathStack.pushPathByName('uaException', '', true);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSettingsPage.ets", line: 114, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777319, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'mark_via_settings_site_UserAgentSettingsFragment_1',
                                    rowValue: this.uaLabel(),
                                    onTapRow: () => {
                                        this.navPathStack.pushPathByName('uaException', '', true);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777319, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_settings_site_UserAgentSettingsFragment_1',
                                rowValue: this.uaLabel()
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // q(17, aj 电脑模式, l() ? os 打开 : oo 关闭) → jb/r0
                            SettingNavRow(this, {
                                rowLabel: { "id": 16777728, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_settings_site_DesktopModeSettingsFragment_1',
                                rowValue: this.settings.desktopAllSites === 1 ? { "id": 16777492, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777331, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                onTapRow: () => {
                                    this.navPathStack.pushPathByName('desktopMode', '', true);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSettingsPage.ets", line: 122, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777728, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'mark_via_settings_site_DesktopModeSettingsFragment_1',
                                    rowValue: this.settings.desktopAllSites === 1 ? { "id": 16777492, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777331, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    onTapRow: () => {
                                        this.navPathStack.pushPathByName('desktopMode', '', true);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777728, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_settings_site_DesktopModeSettingsFragment_1',
                                rowValue: this.settings.desktopAllSites === 1 ? { "id": 16777492, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777331, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // q(2, kt 图像, l3(q()) / r() → ky) → jb/n1
                            SettingNavRow(this, {
                                rowLabel: { "id": 16777606, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_settings_site_ImagesSettingsFragment_1',
                                rowValue: this.imageValue(),
                                onTapRow: () => {
                                    this.navPathStack.pushPathByName('imageSetting', '', true);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSettingsPage.ets", line: 130, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777606, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'mark_via_settings_site_ImagesSettingsFragment_1',
                                    rowValue: this.imageValue(),
                                    onTapRow: () => {
                                        this.navPathStack.pushPathByName('imageSetting', '', true);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777606, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_settings_site_ImagesSettingsFragment_1',
                                rowValue: this.imageValue()
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // q(8, lx JavaScript, l3(t())) → jb/y1
                            SettingNavRow(this, {
                                rowLabel: 'JavaScript', searchId: 'mark_via_settings_site_JavaScriptSettingsFragment_1',
                                rowValue: this.settings.jsEnabled ? { "id": 16777729, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777540, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                onTapRow: () => {
                                    this.navPathStack.pushPathByName('jsSetting', '', true);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSettingsPage.ets", line: 138, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: 'JavaScript',
                                    searchId: 'mark_via_settings_site_JavaScriptSettingsFragment_1',
                                    rowValue: this.settings.jsEnabled ? { "id": 16777729, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777540, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    onTapRow: () => {
                                        this.navPathStack.pushPathByName('jsSetting', '', true);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: 'JavaScript', searchId: 'mark_via_settings_site_JavaScriptSettingsFragment_1',
                                rowValue: this.settings.jsEnabled ? { "id": 16777729, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777540, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // q(9, eg Cookies, (!j() || C()) ? l3(j()) : ei) → jb/i0
                            SettingNavRow(this, {
                                rowLabel: 'Cookies', searchId: 'mark_via_settings_site_CookiesSettingsFragment_1',
                                rowValue: this.cookiesValue(),
                                onTapRow: () => {
                                    this.navPathStack.pushPathByName('cookiesSetting', '', true);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSettingsPage.ets", line: 146, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: 'Cookies',
                                    searchId: 'mark_via_settings_site_CookiesSettingsFragment_1',
                                    rowValue: this.cookiesValue(),
                                    onTapRow: () => {
                                        this.navPathStack.pushPathByName('cookiesSetting', '', true);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: 'Cookies', searchId: 'mark_via_settings_site_CookiesSettingsFragment_1',
                                rowValue: this.cookiesValue()
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // q(10, qw 弹出式窗口, h() ? ch 优先询问 : c8 允许) → jb/u3
                            SettingNavRow(this, {
                                rowLabel: { "id": 16777655, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_settings_site_PopupsSettingsFragment_1',
                                rowValue: this.settings.popupAskFirst ? { "id": 16777535, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777729, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                onTapRow: () => {
                                    this.navPathStack.pushPathByName('popupSetting', '', true);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSettingsPage.ets", line: 154, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777655, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'mark_via_settings_site_PopupsSettingsFragment_1',
                                    rowValue: this.settings.popupAskFirst ? { "id": 16777535, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777729, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    onTapRow: () => {
                                        this.navPathStack.pushPathByName('popupSetting', '', true);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777655, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_settings_site_PopupsSettingsFragment_1',
                                rowValue: this.settings.popupAskFirst ? { "id": 16777535, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777729, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // l(Q1 基本)
                    Text.create({ "id": 16777544, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // l(Q1 基本)
                    Text.fontSize(13);
                    // l(Q1 基本)
                    Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // l(Q1 基本)
                    Text.width('100%');
                    // l(Q1 基本)
                    Text.padding({ left: 16, top: 14, bottom: 4 });
                }, Text);
                // l(Q1 基本)
                Text.pop();
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // q(12, ct 广告拦截, g() ? os : oo) → jb/i
                            SettingNavRow(this, {
                                rowLabel: { "id": 16777223, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_blocker_AdBlockFragment_1',
                                rowValue: this.settings.adBlockOn ? { "id": 16777492, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777331, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                onTapRow: () => {
                                    this.navPathStack.pushPathByName('adBlockException', '', true);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSettingsPage.ets", line: 168, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777223, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'mark_via_blocker_AdBlockFragment_1',
                                    rowValue: this.settings.adBlockOn ? { "id": 16777492, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777331, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    onTapRow: () => {
                                        this.navPathStack.pushPathByName('adBlockException', '', true);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777223, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_blocker_AdBlockFragment_1',
                                rowValue: this.settings.adBlockOn ? { "id": 16777492, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777331, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // l(S1 权限)
                    Text.create({ "id": 16777545, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // l(S1 权限)
                    Text.fontSize(13);
                    // l(S1 权限)
                    Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // l(S1 权限)
                    Text.width('100%');
                    // l(S1 权限)
                    Text.padding({ left: 16, top: 14, bottom: 4 });
                }, Text);
                // l(S1 权限)
                Text.pop();
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // q(4, dx 剪贴板, m3(e())) → jb/e0
                            SettingNavRow(this, {
                                rowLabel: { "id": 16777549, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_settings_site_ClipboardSettingsFragment_1',
                                rowValue: this.triStateValue(this.settings.clipboardState),
                                onTapRow: () => {
                                    this.openPermission('clipboard');
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSettingsPage.ets", line: 182, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777549, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'mark_via_settings_site_ClipboardSettingsFragment_1',
                                    rowValue: this.triStateValue(this.settings.clipboardState),
                                    onTapRow: () => {
                                        this.openPermission('clipboard');
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777549, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_settings_site_ClipboardSettingsFragment_1',
                                rowValue: this.triStateValue(this.settings.clipboardState)
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // q(11, oz 打开应用, m3(f())) → jb/f3
                            SettingNavRow(this, {
                                rowLabel: { "id": 16777631, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_settings_site_OpenAppSettingsFragment_1',
                                rowValue: this.triStateValue(this.settings.openAppState),
                                onTapRow: () => {
                                    this.openPermission('openapp');
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSettingsPage.ets", line: 190, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777631, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'mark_via_settings_site_OpenAppSettingsFragment_1',
                                    rowValue: this.triStateValue(this.settings.openAppState),
                                    onTapRow: () => {
                                        this.openPermission('openapp');
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777631, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_settings_site_OpenAppSettingsFragment_1',
                                rowValue: this.triStateValue(this.settings.openAppState)
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // q(5, mh 位置信息, k3(u())) → jb/j2
                            SettingNavRow(this, {
                                rowLabel: { "id": 16777620, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_settings_site_LocationSettingsFragment_1',
                                rowValue: this.settings.geoAskFirst ? { "id": 16777535, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777540, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                onTapRow: () => {
                                    this.openPermission('geo');
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSettingsPage.ets", line: 198, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777620, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'mark_via_settings_site_LocationSettingsFragment_1',
                                    rowValue: this.settings.geoAskFirst ? { "id": 16777535, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777540, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    onTapRow: () => {
                                        this.openPermission('geo');
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777620, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_settings_site_LocationSettingsFragment_1',
                                rowValue: this.settings.geoAskFirst ? { "id": 16777535, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777540, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // q(6, d6 摄像头, k3(i())) → jb/t
                            SettingNavRow(this, {
                                rowLabel: { "id": 16777731, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_settings_site_CameraSettingsFragment_1',
                                rowValue: this.settings.cameraAskFirst ? { "id": 16777535, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777540, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                onTapRow: () => {
                                    this.openPermission('camera');
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSettingsPage.ets", line: 206, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777731, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'mark_via_settings_site_CameraSettingsFragment_1',
                                    rowValue: this.settings.cameraAskFirst ? { "id": 16777535, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777540, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    onTapRow: () => {
                                        this.openPermission('camera');
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777731, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_settings_site_CameraSettingsFragment_1',
                                rowValue: this.settings.cameraAskFirst ? { "id": 16777535, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777540, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // q(7, nn 麦克风, k3(v())) → jb/u2
                            SettingNavRow(this, {
                                rowLabel: { "id": 16777736, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_settings_site_MicrophoneSettingsFragment_1',
                                rowValue: this.settings.micAskFirst ? { "id": 16777535, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777540, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                onTapRow: () => {
                                    this.openPermission('mic');
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSettingsPage.ets", line: 214, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777736, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'mark_via_settings_site_MicrophoneSettingsFragment_1',
                                    rowValue: this.settings.micAskFirst ? { "id": 16777535, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777540, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    onTapRow: () => {
                                        this.openPermission('mic');
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777736, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_settings_site_MicrophoneSettingsFragment_1',
                                rowValue: this.settings.micAskFirst ? { "id": 16777535, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777540, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // q(13, q5 页面重定向, k() ? l3(true) : q_) → jb/q3
                            SettingNavRow(this, {
                                rowLabel: { "id": 16777649, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_settings_site_PageRedirectionSettingsFragment_1',
                                rowValue: this.settings.redirectAskFirst ? { "id": 16777650, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777729, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                onTapRow: () => {
                                    this.openPermission('redirect');
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSettingsPage.ets", line: 222, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777649, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'mark_via_settings_site_PageRedirectionSettingsFragment_1',
                                    rowValue: this.settings.redirectAskFirst ? { "id": 16777650, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777729, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    onTapRow: () => {
                                        this.openPermission('redirect');
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777649, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_settings_site_PageRedirectionSettingsFragment_1',
                                rowValue: this.settings.redirectAskFirst ? { "id": 16777650, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777729, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // q(15, a1f 振动, l3(E())) → jb/z5
                            SettingNavRow(this, {
                                rowLabel: { "id": 16777513, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_settings_site_VibrateSettingsFragment_1',
                                rowValue: this.settings.vibrateEnabled ? { "id": 16777729, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777540, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                onTapRow: () => {
                                    this.openPermission('vibrate');
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSettingsPage.ets", line: 230, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777513, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'mark_via_settings_site_VibrateSettingsFragment_1',
                                    rowValue: this.settings.vibrateEnabled ? { "id": 16777729, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777540, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    onTapRow: () => {
                                        this.openPermission('vibrate');
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777513, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_settings_site_VibrateSettingsFragment_1',
                                rowValue: this.settings.vibrateEnabled ? { "id": 16777729, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777540, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // l(tl 高级)
                    Text.create({ "id": 16777230, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // l(tl 高级)
                    Text.fontSize(13);
                    // l(tl 高级)
                    Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // l(tl 高级)
                    Text.width('100%');
                    // l(tl 高级)
                    Text.padding({ left: 16, top: 14, bottom: 4 });
                }, Text);
                // l(tl 高级)
                Text.pop();
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // q(16, r4 返回不重载, p() ? os : oo) → jb/c1
                            SettingNavRow(this, {
                                rowLabel: { "id": 16777657, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_settings_site_GoBackWithoutReloadingSettingsFragment_1',
                                rowValue: this.settings.backReloadEnabled ? { "id": 16777492, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777331, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                onTapRow: () => {
                                    this.openPermission('backreload');
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSettingsPage.ets", line: 244, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777657, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'mark_via_settings_site_GoBackWithoutReloadingSettingsFragment_1',
                                    rowValue: this.settings.backReloadEnabled ? { "id": 16777492, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777331, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    onTapRow: () => {
                                        this.openPermission('backreload');
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777657, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_settings_site_GoBackWithoutReloadingSettingsFragment_1',
                                rowValue: this.settings.backReloadEnabled ? { "id": 16777492, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777331, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SiteSettingsPage" });
            NavDestination.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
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
    private uaLabel(): string {
        if (this.settings.uaKey === 'custom') {
            return '自定义';
        }
        const def = uaByKey(this.settings.uaKey);
        return def !== null ? def.label : '默认';
    }
    // y4.j3：图像副标题 l3(q())；r() → D6 ky「仅在 Wi-Fi 连接时允许」
    private imageValue(): string {
        if (this.settings.wifiOnlyImages) {
            return '仅在 Wi-Fi 连接时允许';
        }
        return this.settings.noImage ? '已禁止' : '允许';
    }
    // y4.j3：Cookies 副标题 (!j() || C()) ? l3(j()) : B2 ei
    // （C() 置位 = 允许第三方；清位 = 拦截第三方 → ei「允许（第三方除外）」）
    private cookiesValue(): string {
        if (!this.settings.cookiesEnabled) {
            return '已禁止';
        }
        return this.settings.cookiesBlockThirdParty ? '允许（第三方除外）' : '允许';
    }
    // y4.m3(i)：1 → c8 允许 / 2 → cx 已禁止 / 3 → ch 优先询问
    private triStateValue(state: number): string {
        if (state === 3) {
            return '优先询问';
        }
        return state === 2 ? '已禁止' : '允许';
    }
    private openPermission(kind: string): void {
        const payload: Record<string, string> = { 'kind': kind } as Record<string, string>;
        this.navPathStack.pushPathByName('permissionPage', JSON.stringify(payload), true);
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function SiteSettingsPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new SiteSettingsPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSettingsPage.ets", line: 361, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "SiteSettingsPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("siteSettings", wrapBuilder(SiteSettingsPageBuilder));
    }
})();
