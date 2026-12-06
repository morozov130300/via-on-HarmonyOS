if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { consumeSearchTarget, SearchTargetHost } from "@normalized:N&&&entry/src/main/ets/common/SettingsSearchLocator&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
import { SiteSetting, SITE_MODE_DEFAULT, SITE_MODE_ON, SITE_MODE_OFF, SITE_PERM_ASK } from "@normalized:N&&&entry/src/main/ets/common/Types&";
import { dialogTransition } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { SettingCheckRow } from "@normalized:N&&&entry/src/main/ets/components/SettingRows&";
import { UiaIcon } from "@normalized:N&&&entry/src/main/ets/components/UiaIcon&";
import type { BusinessError } from "@ohos:base";
import { ZoomSlider } from "@normalized:N&&&entry/src/main/ets/components/ZoomSlider&";
import { computeDialogWidthVp } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogCard&";
import { UA_TABLE, uaByKey } from "@normalized:N&&&entry/src/main/ets/common/UaTable&";
import { hostOf } from "@normalized:N&&&entry/src/main/ets/common/SearchEngines&";
// 原版 jb 包站点级页面 1:1：
// SiteConfDetailPage = jb/u4 单站点页；DesktopModePage = jb/r0 电脑模式；
// UaExceptionPage = jb/v5 浏览器标识例外；ImageSettingPage = jb/n1 图像；
// JavaScriptSettingPage = jb/y1 JavaScript。
// 所有站点级例外统一写入 siteSettings（原版 ca/d SiteConf DB），空站点条目随删（ba/b.r）。
// 原版 z8/f.c() zh：字体缩放预览诗
const FONT_ZOOM_PREVIEW: string = '莫忧世事兼身事，须著人间比梦间。';
// 网站设定页各值行标识：@Builder 只收稳定标识，标签/值一律在 Builder 内经 this 读取，
// 否则按值传参的状态变化不会刷新 UI（官方 arkts-builder「按值传递参数」）
const SITE_ROW_FONT_SIZE: string = 'fontSize';
const SITE_ROW_UA: string = 'ua';
const SITE_ROW_DESKTOP: string = 'desktop';
const SITE_ROW_IMAGE: string = 'image';
const SITE_ROW_JS: string = 'js';
const SITE_ROW_AD_BLOCK: string = 'adBlock';
const SITE_ROW_INCOGNITO: string = 'incognito';
const SITE_ROW_MIC: string = 'mic';
const SITE_ROW_CAMERA: string = 'camera';
const SITE_ROW_CLIPBOARD: string = 'clipboard';
const SITE_ROW_OPEN_APP: string = 'openApp';
const SITE_ROW_REDIRECT: string = 'redirect';
const SITE_ROW_GEO: string = 'geo';
const SITE_ROW_BACK_RELOAD: string = 'backReload';
// 原版 w6.m3/v5.l3 输入归一化：含 "://" 截 host（i6/i0.e），再 ba/c.f（trim + 小写）
function normalizeHostInput(input: string): string {
    let text = input.trim();
    if (text.indexOf('://') >= 0) {
        text = hostOf(text);
    }
    return text.trim().toLowerCase();
}
// 原版 u4.f4/L3/N3：fc「%1$s（默认）」后缀
function withDefaultSuffix(label: string): string {
    return `${label}（默认）`;
}
// 原版 k8.p：域名升序
function sortHosts(hosts: string[]): void {
    hosts.sort((a: string, b: string): number => {
        if (a === b) {
            return 0;
        }
        return a < b ? -1 : 1;
    });
}
export class SiteConfDetailPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.host = '';
        this.confEnabled = false;
        this.fontZoom = 0;
        this.uaMode = '';
        this.customUa = '';
        this.desktopMode = SITE_MODE_DEFAULT;
        this.imageMode = SITE_MODE_DEFAULT;
        this.jsMode = SITE_MODE_DEFAULT;
        this.adBlockMode = SITE_MODE_DEFAULT;
        this.incognitoMode = SITE_MODE_DEFAULT;
        this.backReloadMode = SITE_MODE_DEFAULT;
        this.redirectMode = SITE_MODE_DEFAULT;
        this.clipboardMode = SITE_MODE_DEFAULT;
        this.openAppMode = SITE_MODE_DEFAULT;
        this.geoMode = SITE_MODE_DEFAULT;
        this.cameraMode = SITE_MODE_DEFAULT;
        this.micMode = SITE_MODE_DEFAULT;
        this.zoomDialogId = -1;
        this.zoomValue = 100;
        this.pickDialogId = -1;
        this.pickTitle = '';
        this.pickOptions = [];
        this.pickChecked = -1;
        this.pickShowOk = false;
        this.pickNegative = '';
        this.pickOnPick = (_index: number): void => {
        };
        this.pickOnNegative = (_host: string): void => {
        };
        this.inputDialogId = -1;
        this.inputTitle = '';
        this.inputValue = '';
        this.inputOnOk = (_value: string): void => {
        };
        this.resetDialogId = -1;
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
        this.host = '';
        this.confEnabled = false;
        this.fontZoom = 0;
        this.uaMode = '';
        this.customUa = '';
        this.desktopMode = SITE_MODE_DEFAULT;
        this.imageMode = SITE_MODE_DEFAULT;
        this.jsMode = SITE_MODE_DEFAULT;
        this.adBlockMode = SITE_MODE_DEFAULT;
        this.incognitoMode = SITE_MODE_DEFAULT;
        this.backReloadMode = SITE_MODE_DEFAULT;
        this.redirectMode = SITE_MODE_DEFAULT;
        this.clipboardMode = SITE_MODE_DEFAULT;
        this.openAppMode = SITE_MODE_DEFAULT;
        this.geoMode = SITE_MODE_DEFAULT;
        this.cameraMode = SITE_MODE_DEFAULT;
        this.micMode = SITE_MODE_DEFAULT;
        this.zoomDialogId = -1;
        this.zoomValue = 100;
        this.pickDialogId = -1;
        this.pickTitle = '';
        this.pickOptions = [];
        this.pickChecked = -1;
        this.pickShowOk = false;
        this.pickNegative = '';
        this.pickOnPick = (_index: number): void => {
        };
        this.pickOnNegative = (_host: string): void => {
        };
        this.inputDialogId = -1;
        this.inputTitle = '';
        this.inputValue = '';
        this.inputOnOk = (_value: string): void => {
        };
        this.resetDialogId = -1;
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
    @Local
    host: string;
    // 本地编辑副本（原版 ba.a w0），写穿到 siteSettings；空配置随删（u4.X3 → ba/b.r）
    @Local
    confEnabled: boolean;
    @Local
    fontZoom: number;
    @Local
    uaMode: string;
    @Local
    customUa: string;
    @Local
    desktopMode: number;
    @Local
    imageMode: number;
    @Local
    jsMode: number;
    @Local
    adBlockMode: number;
    @Local
    incognitoMode: number;
    @Local
    backReloadMode: number;
    @Local
    redirectMode: number;
    @Local
    clipboardMode: number;
    @Local
    openAppMode: number;
    @Local
    geoMode: number;
    @Local
    cameraMode: number;
    @Local
    micMode: number;
    // d4() 字体缩放弹窗
    @Local
    zoomDialogId: number;
    @Local
    zoomValue: number;
    // e4() 浏览器标识弹窗 / J3() 自定义 UA 输入
    @Local
    pickDialogId: number;
    @Local
    pickTitle: string;
    @Local
    pickOptions: string[];
    @Local
    pickChecked: number;
    @Local
    pickShowOk: boolean;
    @Local
    pickNegative: string;
    @Local
    pickOnPick: (index: number) => void;
    @Local
    pickOnNegative: (host: string) => void;
    @Local
    inputDialogId: number;
    @Local
    inputTitle: string;
    @Local
    inputValue: string;
    @Local
    inputOnOk: (value: string) => void;
    // a3() 重置确认弹窗
    @Local
    resetDialogId: number;
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777821, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            rightText: { "id": 16777783, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onBack: () => {
                this.navPathStack.pop();
            },
            onRight: () => {
                this.openResetDialog();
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteConfPages.ets", line: 187, col: 9 });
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
                            // a6.n(1, ho 启用 "%1$s" 的网站设定, s())
                            SettingCheckRow(this, {
                                rowLabel: `启用 "${this.host}" 的网站设定`,
                                labelMaxLines: 2,
                                isChecked: this.confEnabled,
                                onCheckRow: (isOn: boolean): void => {
                                    this.confEnabled = isOn;
                                    this.persist();
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteConfPages.ets", line: 191, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: `启用 "${this.host}" 的网站设定`,
                                    labelMaxLines: 2,
                                    isChecked: this.confEnabled,
                                    onCheckRow: (isOn: boolean): void => {
                                        this.confEnabled = isOn;
                                        this.persist();
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: `启用 "${this.host}" 的网站设定`,
                                labelMaxLines: 2,
                                isChecked: this.confEnabled
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                this.SectionHeader.bind(this)('内容');
                // q(14, ua 字体大小, i(F0)/i(0) + fc)
                this.ValueRow.bind(this)(SITE_ROW_FONT_SIZE, () => {
                    this.openZoomDialog();
                });
                // q(2, bh 浏览器标识, e4 选择)
                this.ValueRow.bind(this)(SITE_ROW_UA, () => {
                    this.openUaDialog();
                });
                // q(3, aj 电脑模式, K3 三态)
                this.ValueRow.bind(this)(SITE_ROW_DESKTOP, () => {
                    this.openTriDialog('电脑模式', this.settings.desktopAllSites === 1 ? '打开' : '关闭', ['打开', '关闭'], this.desktopMode, (mode: number): void => {
                        this.desktopMode = mode;
                        this.persist();
                    });
                });
                // q(4, kt 图像, P3 三态)
                this.ValueRow.bind(this)(SITE_ROW_IMAGE, () => {
                    this.openTriDialog('图像', this.globalImageLabel(), ['允许', '禁止'], this.imageMode, (mode: number): void => {
                        this.imageMode = mode;
                        this.persist();
                    });
                });
                // q(6, lx JavaScript, R3 三态)
                this.ValueRow.bind(this)(SITE_ROW_JS, () => {
                    this.openTriDialog('JavaScript', this.settings.jsEnabled ? '允许' : '已禁止', ['允许', '禁止'], this.jsMode, (mode: number): void => {
                        this.jsMode = mode;
                        this.persist();
                    });
                });
                this.SectionHeader.bind(this)('基本');
                // q(5, ct 广告拦截, F3 三态)
                this.ValueRow.bind(this)(SITE_ROW_AD_BLOCK, () => {
                    this.openTriDialog('广告拦截', this.settings.adBlockOn ? '打开' : '关闭', ['打开', '关闭'], this.adBlockMode, (mode: number): void => {
                        this.adBlockMode = mode;
                        this.persist();
                    });
                });
                // q(8, a8 隐身, Q3 三态)
                this.ValueRow.bind(this)(SITE_ROW_INCOGNITO, () => {
                    // 原版全局隐身位 s() 默认关（webflag bit64 未置位）
                    this.openTriDialog('隐身', '关闭', ['打开', '关闭'], this.incognitoMode, (mode: number): void => {
                        this.incognitoMode = mode;
                        this.persist();
                    });
                });
                this.SectionHeader.bind(this)('权限');
                // q(11, nn 麦克风, U3 四态)
                this.ValueRow.bind(this)(SITE_ROW_MIC, () => {
                    this.openPermDialog('麦克风', this.settings.micAskFirst ? '优先询问' : '已禁止', this.micMode, (mode: number): void => {
                        this.micMode = mode;
                        this.persist();
                    });
                });
                // q(12, d6 摄像头, H3 四态)
                this.ValueRow.bind(this)(SITE_ROW_CAMERA, () => {
                    this.openPermDialog('摄像头', this.settings.cameraAskFirst ? '优先询问' : '已禁止', this.cameraMode, (mode: number): void => {
                        this.cameraMode = mode;
                        this.persist();
                    });
                });
                // q(7, dx 剪贴板, I3 四态)
                this.ValueRow.bind(this)(SITE_ROW_CLIPBOARD, () => {
                    this.openPermDialog('剪贴板', this.globalClipboardLabel(), this.clipboardMode, (mode: number): void => {
                        this.clipboardMode = mode;
                        this.persist();
                    });
                });
                // q(9, oz 打开应用, a4 四态)
                this.ValueRow.bind(this)(SITE_ROW_OPEN_APP, () => {
                    this.openPermDialog('打开应用', this.globalOpenAppLabel(), this.openAppMode, (mode: number): void => {
                        this.openAppMode = mode;
                        this.persist();
                    });
                });
                // q(10, q5 页面重定向, b4 三态)
                this.ValueRow.bind(this)(SITE_ROW_REDIRECT, () => {
                    this.openTriDialog('页面重定向', this.settings.redirectAskFirst ? '重定向到非同源页面前先询问' : '允许', ['允许', '重定向到非同源页面前先询问'], this.redirectMode, (mode: number): void => {
                        this.redirectMode = mode;
                        this.persist();
                    });
                });
                // q(13, mh 位置信息, T3 四态)
                this.ValueRow.bind(this)(SITE_ROW_GEO, () => {
                    this.openPermDialog('位置信息', this.settings.geoAskFirst ? '优先询问' : '已禁止', this.geoMode, (mode: number): void => {
                        this.geoMode = mode;
                        this.persist();
                    });
                });
                this.SectionHeader.bind(this)('高级');
                // q(15, r4 返回不重载, O3 三态)
                this.ValueRow.bind(this)(SITE_ROW_BACK_RELOAD, () => {
                    this.openTriDialog('返回不重载', this.settings.backReloadEnabled ? '打开' : '关闭', ['打开', '关闭'], this.backReloadMode, (mode: number): void => {
                        this.backReloadMode = mode;
                        this.persist();
                    });
                });
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SiteConfPages" });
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
                this.readParams(ctx);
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
    private readParams(ctx: NavDestinationContext): void {
        let host = '';
        try {
            const rawParams: string | undefined = JSON.stringify(ctx.pathStack.getParamByName('siteDetail'));
            const params: string[] = rawParams !== undefined && rawParams !== 'undefined' && rawParams !== '[]' ? JSON.parse(rawParams) as string[] : [];
            if (params.length > 0) {
                const param: string = params[params.length - 1];
                if (typeof param === 'string') {
                    host = param;
                }
            }
        }
        catch (error) {
            console.error('read site detail params failed');
        }
        this.host = host;
        const site = this.settings.getSiteSetting(host);
        if (site !== null) {
            this.confEnabled = site.enabled;
            this.fontZoom = site.fontZoom;
            this.uaMode = site.uaMode;
            this.customUa = site.customUa;
            this.desktopMode = site.desktopMode;
            this.imageMode = site.imageMode;
            this.jsMode = site.javaScriptMode;
            this.adBlockMode = site.adBlockMode;
            this.incognitoMode = site.incognitoMode;
            this.backReloadMode = site.backReloadMode;
            this.redirectMode = site.redirectMode;
            this.clipboardMode = site.clipboardMode;
            this.openAppMode = site.openAppMode;
            this.geoMode = site.geoMode;
            this.cameraMode = site.cameraMode;
            this.micMode = site.micMode;
        }
    }
    // u4.X3：空配置（ba/b.r，启用位不计）不落盘/随删；否则写穿（同步旧布尔字段）
    private persist(): void {
        const site = new SiteSetting(this.host);
        site.enabled = this.confEnabled;
        site.fontZoom = this.fontZoom;
        site.uaMode = this.uaMode;
        site.customUa = this.customUa;
        site.desktopMode = this.desktopMode;
        site.imageMode = this.imageMode;
        site.javaScriptMode = this.jsMode;
        site.adBlockMode = this.adBlockMode;
        site.incognitoMode = this.incognitoMode;
        site.backReloadMode = this.backReloadMode;
        site.redirectMode = this.redirectMode;
        site.clipboardMode = this.clipboardMode;
        site.openAppMode = this.openAppMode;
        site.geoMode = this.geoMode;
        site.cameraMode = this.cameraMode;
        site.micMode = this.micMode;
        if (site.isEmptyConf()) {
            this.settings.removeSiteSetting(this.host);
        }
        else {
            this.settings.applySiteConf(site);
        }
    }
    // ---- 行构件 ----
    SectionHeader(label: string, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // a6.m：12sp 粗体 accent，padH16 T12 B4
            Text.create(label);
            // a6.m：12sp 粗体 accent，padH16 T12 B4
            Text.fontSize(12);
            // a6.m：12sp 粗体 accent，padH16 T12 B4
            Text.fontWeight(FontWeight.Bold);
            // a6.m：12sp 粗体 accent，padH16 T12 B4
            Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // a6.m：12sp 粗体 accent，padH16 T12 B4
            Text.width('100%');
            // a6.m：12sp 粗体 accent，padH16 T12 B4
            Text.padding({ left: 16, right: 16, top: 12, bottom: 4 });
        }, Text);
        // a6.m：12sp 粗体 accent，padH16 T12 B4
        Text.pop();
    }
    // a6.q 值行（G3 全部 !zS 禁用态：未启用网站设定时置灰且不可点）。
    // 标签与值随状态变化，必须在 Builder 内经 this 读取：@Builder 按值传参不刷新（官方 arkts-builder）。
    ValueRow(row: string, onTap: () => void, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ left: 16, right: 16, top: 13, bottom: 13 });
            Column.alignItems(HorizontalAlign.Start);
            Column.opacity(this.confEnabled ? 1 : 0.5);
            Column.onClick(() => {
                if (!this.confEnabled) {
                    return;
                }
                onTap();
            });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.rowLabel(row));
            Text.fontSize(15);
            Text.fontColor(this.confEnabled ? { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.rowValue(row));
            Text.fontSize(13);
            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            Text.margin({ top: 2 });
        }, Text);
        Text.pop();
        Column.pop();
    }
    private rowLabel(row: string): string {
        switch (row) {
            case SITE_ROW_FONT_SIZE:
                return '字体大小';
            case SITE_ROW_UA:
                return '浏览器标识';
            case SITE_ROW_DESKTOP:
                return '电脑模式';
            case SITE_ROW_IMAGE:
                return '图像';
            case SITE_ROW_JS:
                return 'JavaScript';
            case SITE_ROW_AD_BLOCK:
                return '广告拦截';
            case SITE_ROW_INCOGNITO:
                return '隐身';
            case SITE_ROW_MIC:
                return '麦克风';
            case SITE_ROW_CAMERA:
                return '摄像头';
            case SITE_ROW_CLIPBOARD:
                return '剪贴板';
            case SITE_ROW_OPEN_APP:
                return '打开应用';
            case SITE_ROW_REDIRECT:
                return '页面重定向';
            case SITE_ROW_GEO:
                return '位置信息';
            default:
                return '返回不重载';
        }
    }
    // u4.N3/M3/L3/a4/I3/H3/T3/U3/O3/b4 的每行值文案
    private rowValue(row: string): string {
        switch (row) {
            case SITE_ROW_FONT_SIZE:
                // i(F0)/i(0) + fc
                return this.fontZoom > 0 ? `${this.fontZoom}%` : withDefaultSuffix(`${this.settings.textZoom}%`);
            case SITE_ROW_UA:
                return this.uaValue();
            case SITE_ROW_DESKTOP:
                return this.triValueOf(this.desktopMode, '打开', '关闭', this.settings.desktopAllSites === 1 ? '打开' : '关闭');
            case SITE_ROW_IMAGE:
                return this.triValueOf(this.imageMode, '允许', '已禁止', this.globalImageLabel());
            case SITE_ROW_JS:
                return this.triValueOf(this.jsMode, '允许', '已禁止', this.settings.jsEnabled ? '允许' : '已禁止');
            case SITE_ROW_AD_BLOCK:
                return this.triValueOf(this.adBlockMode, '打开', '关闭', this.settings.adBlockOn ? '打开' : '关闭');
            case SITE_ROW_INCOGNITO:
                return this.triValueOf(this.incognitoMode, '打开', '关闭', '关闭');
            case SITE_ROW_MIC:
                return this.permValueOf(this.micMode, this.settings.micAskFirst ? '优先询问' : '已禁止');
            case SITE_ROW_CAMERA:
                return this.permValueOf(this.cameraMode, this.settings.cameraAskFirst ? '优先询问' : '已禁止');
            case SITE_ROW_CLIPBOARD:
                return this.permValueOf(this.clipboardMode, this.globalClipboardLabel());
            case SITE_ROW_OPEN_APP:
                return this.permValueOf(this.openAppMode, this.globalOpenAppLabel());
            case SITE_ROW_REDIRECT:
                return this.triValueOf(this.redirectMode, '允许', '重定向到非同源页面前先询问', this.settings.redirectAskFirst ? '重定向到非同源页面前先询问' : '允许');
            case SITE_ROW_GEO:
                return this.permValueOf(this.geoMode, this.settings.geoAskFirst ? '优先询问' : '已禁止');
            default:
                return this.triValueOf(this.backReloadMode, '打开', '关闭', this.settings.backReloadEnabled ? '打开' : '关闭');
        }
    }
    // u4.N3/M3/L3 值文案：0 → f4(全局值)；1 → 阳性；2 → 阴性
    private triValueOf(mode: number, positive: string, negative: string, globalLabel: string): string {
        if (mode === SITE_MODE_ON) {
            return positive;
        }
        if (mode === SITE_MODE_OFF) {
            return negative;
        }
        return withDefaultSuffix(globalLabel);
    }
    // u4.M3 权限值文案（G3：1 → c8 允许 / 2 → cx 已禁止 / 3 → ch 优先询问 / 0 → f4 全局）
    private permValueOf(mode: number, globalLabel: string): string {
        if (mode === SITE_MODE_ON) {
            return '允许';
        }
        if (mode === 2) {
            return '已禁止';
        }
        if (mode === SITE_PERM_ASK) {
            return '优先询问';
        }
        return withDefaultSuffix(globalLabel);
    }
    private globalImageLabel(): string {
        if (this.settings.wifiOnlyImages) {
            return '仅在 Wi-Fi 连接时允许';
        }
        return this.settings.noImage ? '已禁止' : '允许';
    }
    private globalClipboardLabel(): string {
        if (this.settings.clipboardState === 3) {
            return '优先询问';
        }
        return this.settings.clipboardState === 2 ? '已禁止' : '允许';
    }
    private globalOpenAppLabel(): string {
        if (this.settings.openAppState === 3) {
            return '优先询问';
        }
        return this.settings.openAppState === 2 ? '已禁止' : '允许';
    }
    // e4 值文案：'' → f4(全局 UA 名)；custom(-999 行) → bm 自定义；其余 → 表内名
    private uaValue(): string {
        if (this.uaMode === 'custom') {
            return '自定义';
        }
        if (this.uaMode === '') {
            return withDefaultSuffix(this.globalUaLabel());
        }
        const def = uaByKey(this.uaMode);
        return def !== null ? def.label : this.uaMode;
    }
    private globalUaLabel(): string {
        if (this.settings.uaKey === 'custom') {
            return '自定义';
        }
        const def = uaByKey(this.settings.uaKey);
        return def !== null ? def.label : '默认';
    }
    // ---- 弹窗 ----
    // u4.d4：字体缩放弹窗（预览诗 + w0 滑条 + 确定/取消 + 有覆盖时 R(ao 重置)）
    private openZoomDialog(): void {
        this.zoomValue = this.fontZoom > 0 ? this.fontZoom : this.settings.textZoom;
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.ZoomDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.zoomDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open zoom dialog failed: ${error.message}`);
        });
    }
    ZoomDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // k5.k3：预览诗固定高 76dp
            Text.create(FONT_ZOOM_PREVIEW);
            // k5.k3：预览诗固定高 76dp
            Text.fontSize(14 * this.zoomValue / 100);
            // k5.k3：预览诗固定高 76dp
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // k5.k3：预览诗固定高 76dp
            Text.width('100%');
            // k5.k3：预览诗固定高 76dp
            Text.height(76);
            // k5.k3：预览诗固定高 76dp
            Text.textAlign(TextAlign.Center);
            // k5.k3：预览诗固定高 76dp
            Text.margin({ left: 12, right: 12, top: 16 });
        }, Text);
        // k5.k3：预览诗固定高 76dp
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            __Common__.create();
            __Common__.width('100%');
            __Common__.margin({ left: 16, right: 16, bottom: 16 });
        }, __Common__);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new ZoomSlider(this, {
                        zoom: this.zoomValue,
                        highlightZoom: this.settings.textZoom,
                        onZoomChange: (value: number): void => {
                            this.zoomValue = value;
                        },
                        onZoomEnd: (value: number): void => {
                            this.zoomValue = value;
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteConfPages.ets", line: 647, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            zoom: this.zoomValue,
                            highlightZoom: this.settings.textZoom,
                            onZoomChange: (value: number): void => {
                                this.zoomValue = value;
                            },
                            onZoomEnd: (value: number): void => {
                                this.zoomValue = value;
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        zoom: this.zoomValue,
                        highlightZoom: this.settings.textZoom
                    });
                }
            }, { name: "ZoomSlider" });
        }
        __Common__.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 16 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.fontZoom > 0) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // w5.k.R(ao 重置) → B3：d0(0)
                        Text.create({ "id": 16777783, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        // w5.k.R(ao 重置) → B3：d0(0)
                        Text.fontSize(14);
                        // w5.k.R(ao 重置) → B3：d0(0)
                        Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        // w5.k.R(ao 重置) → B3：d0(0)
                        Text.textAlign(TextAlign.Center);
                        // w5.k.R(ao 重置) → B3：d0(0)
                        Text.constraintSize({ minWidth: 56 });
                        // w5.k.R(ao 重置) → B3：d0(0)
                        Text.padding(16);
                        // w5.k.R(ao 重置) → B3：d0(0)
                        Text.onClick(() => {
                            this.fontZoom = 0;
                            this.persist();
                            this.closeZoomDialog();
                        });
                    }, Text);
                    // w5.k.R(ao 重置) → B3：d0(0)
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
            Blank.create();
        }, Blank);
        Blank.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.closeZoomDialog();
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // w5.k.V(ok) → w3：d0(progress*5+50)
            Text.create({ "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // w5.k.V(ok) → w3：d0(progress*5+50)
            Text.fontSize(14);
            // w5.k.V(ok) → w3：d0(progress*5+50)
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // w5.k.V(ok) → w3：d0(progress*5+50)
            Text.textAlign(TextAlign.Center);
            // w5.k.V(ok) → w3：d0(progress*5+50)
            Text.constraintSize({ minWidth: 56 });
            // w5.k.V(ok) → w3：d0(progress*5+50)
            Text.padding(16);
            // w5.k.V(ok) → w3：d0(progress*5+50)
            Text.onClick(() => {
                this.fontZoom = this.zoomValue;
                this.persist();
                this.closeZoomDialog();
            });
        }, Text);
        // w5.k.V(ok) → w3：d0(progress*5+50)
        Text.pop();
        Row.pop();
        Column.pop();
    }
    private closeZoomDialog(): void {
        if (this.zoomDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.zoomDialogId);
        this.zoomDialogId = -1;
    }
    // 三态弹窗（K3/P3/R3/F3/Q3/O3/b4）：[f4 全局（默认）= 跟随, 阳性, 阴性]
    private openTriDialog(title: string, globalLabel: string, pair: string[], mode: number, onPick: (mode: number) => void): void {
        const options: string[] = [withDefaultSuffix(globalLabel), pair[0], pair[1]];
        this.openPickDialog(title, options, mode, false, '', (index: number): void => {
            onPick(index);
        }, (_host: string): void => {
        });
    }
    // 四态弹窗（U3/H3/I3/a4/T3）：[f4 全局（默认）, c2 允许, cr 禁止, ch 优先询问]
    private openPermDialog(title: string, globalLabel: string, mode: number, onPick: (mode: number) => void): void {
        const options: string[] = [withDefaultSuffix(globalLabel), '允许', '禁止', '优先询问'];
        this.openPickDialog(title, options, mode, false, '', (index: number): void => {
            onPick(index);
        }, (_host: string): void => {
        });
    }
    // u4.e4：浏览器标识弹窗 [-1000 f4(全局 UA 名), ...内置+自定义 UA, -999 bm 自定义]
    private openUaDialog(): void {
        const options: string[] = [withDefaultSuffix(this.globalUaLabel())];
        for (let i = 0; i < UA_TABLE.length; i++) {
            options.push(UA_TABLE[i].label);
        }
        for (let i = 0; i < this.settings.customUaList.length; i++) {
            options.push(this.settings.customUaList[i].title);
        }
        options.push('自定义');
        // 选中索引：0=跟随；1..9=内置；随后自定义 UA；最后 = 自定义输入
        let checked = 0;
        if (this.uaMode === 'custom') {
            checked = options.length - 1;
        }
        else if (this.uaMode !== '') {
            for (let i = 0; i < UA_TABLE.length; i++) {
                if (UA_TABLE[i].key === this.uaMode) {
                    checked = 1 + i;
                    break;
                }
            }
            if (checked === 0) {
                for (let i = 0; i < this.settings.customUaList.length; i++) {
                    if (this.customUa !== '' && this.settings.customUaList[i].ua === this.customUa) {
                        checked = 1 + UA_TABLE.length + i;
                        break;
                    }
                }
            }
        }
        this.openPickDialog('浏览器标识', options, checked, false, '', (index: number): void => {
            if (index <= 0) {
                // -1000 → e0(-1000) 跟随全局
                this.uaMode = '';
                this.customUa = '';
                this.persist();
                return;
            }
            const uaIndex = index - 1;
            if (uaIndex < UA_TABLE.length) {
                // 内置 UA → e0(id)
                this.uaMode = UA_TABLE[uaIndex].key;
                this.customUa = '';
                this.persist();
                return;
            }
            const customIndex = uaIndex - UA_TABLE.length;
            if (customIndex < this.settings.customUaList.length) {
                // 自定义 UA 记录 → e0(id) + Q(ua)
                this.uaMode = 'custom';
                this.customUa = this.settings.customUaList[customIndex].ua;
                this.persist();
                return;
            }
            // -999 → J3 自定义 UA 输入弹窗
            this.openCustomUaInput();
        }, (_host: string): void => {
        });
    }
    // u4.J3：w5.k.l().d0(bm 自定义).u(false).i(现值, bh 浏览器标识, 3).V(g3: Q(input)+e0(-999))
    private openCustomUaInput(): void {
        this.openInputDialog('自定义', this.customUa, (value: string): void => {
            const ua = value.trim();
            if (ua === '') {
                return;
            }
            this.uaMode = 'custom';
            this.customUa = ua;
            this.persist();
        });
    }
    // u4.a3：工具栏 ao 重置 → w5.k.d0(fg 重置网站设定).J(nh 确认).V(E() 重置).N(cancel)
    private openResetDialog(): void {
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.ResetDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.resetDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open reset dialog failed: ${error.message}`);
        });
    }
    ResetDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777712, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.width('100%');
            Text.padding({ top: 8, bottom: 8 });
            Text.margin({ left: 16, right: 16, bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(`你确定重置 ${this.host} 的网站设定吗？`);
            Text.fontSize(14);
            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
            Text.margin({ left: 16, right: 16 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 16, top: 12 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
        }, Blank);
        Blank.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.closeResetDialog();
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                // u4.j3：w0.E() 全部重置；X3 时空配置随删
                this.confEnabled = false;
                this.fontZoom = 0;
                this.uaMode = '';
                this.customUa = '';
                this.desktopMode = SITE_MODE_DEFAULT;
                this.imageMode = SITE_MODE_DEFAULT;
                this.jsMode = SITE_MODE_DEFAULT;
                this.adBlockMode = SITE_MODE_DEFAULT;
                this.incognitoMode = SITE_MODE_DEFAULT;
                this.backReloadMode = SITE_MODE_DEFAULT;
                this.redirectMode = SITE_MODE_DEFAULT;
                this.clipboardMode = SITE_MODE_DEFAULT;
                this.openAppMode = SITE_MODE_DEFAULT;
                this.geoMode = SITE_MODE_DEFAULT;
                this.cameraMode = SITE_MODE_DEFAULT;
                this.micMode = SITE_MODE_DEFAULT;
                this.settings.removeSiteFontZoom(this.host);
                this.settings.removeSiteSetting(this.host);
                this.closeResetDialog();
            });
        }, Text);
        Text.pop();
        Row.pop();
        Column.pop();
    }
    private closeResetDialog(): void {
        if (this.resetDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.resetDialogId);
        this.resetDialogId = -1;
    }
    // 通用单选弹窗（w5.k.b0；showOk = 带 V(ok)/R 负按钮）
    private openPickDialog(title: string, options: string[], checked: number, showOk: boolean, negative: string, onPick: (index: number) => void, onNegative: (host: string) => void): void {
        this.pickTitle = title;
        this.pickOptions = options;
        this.pickChecked = checked;
        this.pickShowOk = showOk;
        this.pickNegative = negative;
        this.pickOnPick = onPick;
        this.pickOnNegative = onNegative;
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.PickDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.pickDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open pick dialog failed: ${error.message}`);
        });
    }
    PickDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.pickTitle);
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.width('100%');
            Text.padding({ top: 8, bottom: 8 });
            Text.margin({ left: 16, right: 16, bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            ForEach.create();
            const forEachItemGenFunction = (_item, index: number) => {
                const label = _item;
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Row.create({ space: 24 });
                    Row.width('100%');
                    Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
                    Row.onClick(() => {
                        if (this.pickShowOk) {
                            this.pickChecked = index;
                        }
                        else {
                            const pick = this.pickOnPick;
                            this.closePickDialog();
                            pick(index);
                        }
                    });
                }, Row);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Circle.create({ width: 16, height: 16 });
                    Circle.fill(this.pickChecked === index ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
                    Circle.stroke(this.pickChecked === index ? Color.Transparent : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Circle.strokeWidth(2);
                }, Circle);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create(label);
                    Text.fontSize(14);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(2);
                    Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                    Text.layoutWeight(1);
                }, Text);
                Text.pop();
                Row.pop();
            };
            this.forEachUpdateFunction(elmtId, this.pickOptions, forEachItemGenFunction, (label: string) => label, true, false);
        }, ForEach);
        ForEach.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.pickShowOk) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Row.create();
                        Row.width('100%');
                        Row.margin({ left: 16, right: 16 });
                    }, Row);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        If.create();
                        if (this.pickNegative !== '') {
                            this.ifElseBranchUpdateFunction(0, () => {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    Text.create(this.pickNegative);
                                    Text.fontSize(14);
                                    Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                    Text.textAlign(TextAlign.Center);
                                    Text.constraintSize({ minWidth: 56 });
                                    Text.padding(16);
                                    Text.onClick(() => {
                                        const negative = this.pickOnNegative;
                                        this.closePickDialog();
                                        negative(this.host);
                                    });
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
                        Blank.create();
                    }, Blank);
                    Blank.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create({ "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.fontSize(14);
                        Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.textAlign(TextAlign.Center);
                        Text.constraintSize({ minWidth: 56 });
                        Text.padding(16);
                        Text.onClick(() => {
                            this.closePickDialog();
                        });
                    }, Text);
                    Text.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create({ "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.fontSize(14);
                        Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.textAlign(TextAlign.Center);
                        Text.constraintSize({ minWidth: 56 });
                        Text.padding(16);
                        Text.onClick(() => {
                            const pick = this.pickOnPick;
                            this.closePickDialog();
                            pick(this.pickChecked);
                        });
                    }, Text);
                    Text.pop();
                    Row.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        Column.pop();
    }
    private closePickDialog(): void {
        if (this.pickDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.pickDialogId);
        this.pickDialogId = -1;
    }
    // w5.k.i 单行输入弹窗（type3 多行/单行通用样式）
    private openInputDialog(title: string, initial: string, onOk: (value: string) => void): void {
        this.inputTitle = title;
        this.inputValue = initial;
        this.inputOnOk = onOk;
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.InputDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.inputDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open input dialog failed: ${error.message}`);
        });
    }
    InputDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.inputTitle);
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.width('100%');
            Text.padding({ top: 8, bottom: 8 });
            Text.margin({ left: 16, right: 16, bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 12, top: 8, bottom: 12 });
            Row.border({ width: { bottom: 1 }, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ placeholder: { "id": 16777319, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, text: this.inputValue });
            TextInput.fontSize(14);
            TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.backgroundColor(Color.Transparent);
            TextInput.padding({ left: 0, right: 0 });
            TextInput.height(40);
            TextInput.layoutWeight(1);
            TextInput.onChange((value: string) => {
                this.inputValue = value;
            });
        }, TextInput);
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 16 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
        }, Blank);
        Blank.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.closeInputDialog();
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                const onOk = this.inputOnOk;
                this.closeInputDialog();
                onOk(this.inputValue);
            });
        }, Text);
        Text.pop();
        Row.pop();
        Column.pop();
    }
    private closeInputDialog(): void {
        if (this.inputDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.inputDialogId);
        this.inputDialogId = -1;
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export class DesktopModePage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.addDialogId = -1;
        this.addHostInput = '';
        this.siteDialogId = -1;
        this.siteDialogHost = '';
        this.pickChecked = -1;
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
        this.addDialogId = -1;
        this.addHostInput = '';
        this.siteDialogId = -1;
        this.siteDialogHost = '';
        this.pickChecked = -1;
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
    @Local
    addDialogId: number;
    @Local
    addHostInput: string;
    @Local
    siteDialogId: number;
    @Local
    siteDialogHost: string;
    @Local
    pickChecked: number;
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777728, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteConfPages.ets", line: 1193, col: 9 });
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
                            // n(1, aj 电脑模式, m())
                            SettingCheckRow(this, {
                                rowLabel: { "id": 16777728, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_r0_1',
                                isChecked: this.settings.desktopAllSites === 1,
                                onCheckRow: (isOn: boolean): void => {
                                    this.settings.setDesktopAllSites(isOn ? 1 : 0);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteConfPages.ets", line: 1197, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777728, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_r0_1',
                                    isChecked: this.settings.desktopAllSites === 1,
                                    onCheckRow: (isOn: boolean): void => {
                                        this.settings.setDesktopAllSites(isOn ? 1 : 0);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777728, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_r0_1',
                                isChecked: this.settings.desktopAllSites === 1
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // a6.e 添加例外网站
                    Row.create({ space: 18 });
                    // a6.e 添加例外网站
                    Row.width('100%');
                    // a6.e 添加例外网站
                    Row.id('ssi_r0_2');
                    // a6.e 添加例外网站
                    Row.padding({ left: 16, right: 16, top: 20, bottom: 20 });
                    // a6.e 添加例外网站
                    Row.onClick(() => {
                        this.openAddDialog();
                    });
                }, Row);
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new UiaIcon(this, { icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 18, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteConfPages.ets", line: 1206, col: 15 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    iconSize: 18,
                                    iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 18, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                            });
                        }
                    }, { name: "UiaIcon" });
                }
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create({ "id": 16777529, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.fontSize(14);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(1);
                    Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                }, Text);
                Text.pop();
                // a6.e 添加例外网站
                Row.pop();
                this.GroupHosts.bind(this)();
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SiteConfPages" });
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
    private globalOn(): boolean {
        return this.settings.desktopAllSites === 1;
    }
    private siteMode(site: SiteSetting | null): number {
        return site !== null ? site.desktopMode : SITE_MODE_DEFAULT;
    }
    GroupHosts(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 第一组：Y8 关闭（desktopMode=2）
            if (this.hostsOf(SITE_MODE_OFF).length > 0) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create({ "id": 16777331, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.fontSize(12);
                        Text.fontWeight(FontWeight.Bold);
                        Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.width('100%');
                        Text.padding({ left: 16, right: 16, top: 12, bottom: 4 });
                    }, Text);
                    Text.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        ForEach.create();
                        const forEachItemGenFunction = _item => {
                            const host = _item;
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Text.create(host);
                                Text.fontSize(14);
                                Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.maxLines(1);
                                Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                Text.width('100%');
                                Text.padding({ left: 16, right: 16, top: 20, bottom: 20 });
                                Text.onClick(() => {
                                    this.openSiteDialog(host);
                                });
                            }, Text);
                            Text.pop();
                        };
                        this.forEachUpdateFunction(elmtId, this.hostsOf(SITE_MODE_OFF), forEachItemGenFunction, (host: string) => `off-${host}`, false, false);
                    }, ForEach);
                    ForEach.pop();
                });
            }
            // 第二组：z10 ? os 打开 : i4 例外（desktopMode=1）
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 第二组：z10 ? os 打开 : i4 例外（desktopMode=1）
            if (this.hostsOf(SITE_MODE_ON).length > 0) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create(this.globalOn() ? { "id": 16777492, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777577, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.fontSize(12);
                        Text.fontWeight(FontWeight.Bold);
                        Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.width('100%');
                        Text.padding({ left: 16, right: 16, top: 12, bottom: 4 });
                    }, Text);
                    Text.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        ForEach.create();
                        const forEachItemGenFunction = _item => {
                            const host = _item;
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Text.create(host);
                                Text.fontSize(14);
                                Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.maxLines(1);
                                Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                Text.width('100%');
                                Text.padding({ left: 16, right: 16, top: 20, bottom: 20 });
                                Text.onClick(() => {
                                    this.openSiteDialog(host);
                                });
                            }, Text);
                            Text.pop();
                        };
                        this.forEachUpdateFunction(elmtId, this.hostsOf(SITE_MODE_ON), forEachItemGenFunction, (host: string) => `on-${host}`, false, false);
                    }, ForEach);
                    ForEach.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
    }
    private hostsOf(mode: number): string[] {
        const result: string[] = [];
        for (let i = 0; i < this.settings.siteSettings.length; i++) {
            const site = this.settings.siteSettings[i];
            if (site.enabled && site.desktopMode === mode) {
                result.push(site.host);
            }
        }
        sortHosts(result);
        return result;
    }
    // s0.l(str, z)：S(true) 置启用位（ba/b.S）→ R(z) → bit8；mode 0 跟随（空条目随删）
    private setSiteMode(host: string, mode: number): void {
        const site = this.settings.obtainSiteSetting(host);
        site.enabled = true;
        site.desktopMode = mode;
        if (mode === SITE_MODE_DEFAULT && site.isEmptyConf()) {
            this.settings.removeSiteSetting(host);
        }
        else {
            this.settings.applySiteConf(site);
        }
    }
    // r0.o3：d0(bc).J(zM ? g1 : g2).i(...).V(m3: l(host, !zM)).N(cancel)
    private openAddDialog(): void {
        this.addHostInput = '';
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.AddDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.addDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open desktop add dialog failed: ${error.message}`);
        });
    }
    AddDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777529, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.width('100%');
            Text.padding({ top: 8, bottom: 8 });
            Text.margin({ left: 16, right: 16, bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // g1 为特定网站关闭电脑模式。/ g2 为特定网站打开电脑模式。
            Text.create(this.globalOn() ? { "id": 16777561, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777562, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // g1 为特定网站关闭电脑模式。/ g2 为特定网站打开电脑模式。
            Text.fontSize(14);
            // g1 为特定网站关闭电脑模式。/ g2 为特定网站打开电脑模式。
            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // g1 为特定网站关闭电脑模式。/ g2 为特定网站打开电脑模式。
            Text.width('100%');
            // g1 为特定网站关闭电脑模式。/ g2 为特定网站打开电脑模式。
            Text.margin({ left: 16, right: 16, bottom: 4 });
        }, Text);
        // g1 为特定网站关闭电脑模式。/ g2 为特定网站打开电脑模式。
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 12, top: 8, bottom: 12 });
            Row.border({ width: { bottom: 1 }, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ placeholder: 'www.example.com', text: this.addHostInput });
            TextInput.fontSize(14);
            TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.placeholderColor({ "id": 16777890, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.placeholderFont({ size: 14 });
            TextInput.backgroundColor(Color.Transparent);
            TextInput.padding({ left: 0, right: 0 });
            TextInput.height(40);
            TextInput.layoutWeight(1);
            TextInput.onChange((value: string) => {
                this.addHostInput = value;
            });
        }, TextInput);
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 16 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
        }, Blank);
        Blank.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.closeAddDialog();
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                // m3：l(host, !zM)——全局开 → 站点关(2)；全局关 → 站点开(1)
                const host = normalizeHostInput(this.addHostInput);
                if (host !== '') {
                    this.setSiteMode(host, this.globalOn() ? SITE_MODE_OFF : SITE_MODE_ON);
                }
                this.closeAddDialog();
            });
        }, Text);
        Text.pop();
        Row.pop();
        Column.pop();
    }
    private closeAddDialog(): void {
        if (this.addDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.addDialogId);
        this.addDialogId = -1;
    }
    // r0.q3：站点弹窗 e0(host).b0([打开, 关闭]).V(ok).R(删除)
    private openSiteDialog(host: string): void {
        this.siteDialogHost = host;
        this.pickChecked = this.siteMode(this.settings.getSiteSetting(host)) === SITE_MODE_ON ? 0 : 1;
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.SiteDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.siteDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open desktop site dialog failed: ${error.message}`);
        });
    }
    SiteDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.siteDialogHost);
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.width('100%');
            Text.padding({ top: 8, bottom: 8 });
            Text.margin({ left: 16, right: 16, bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create({ space: 24 });
            Row.width('100%');
            Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
            Row.onClick(() => {
                this.pickChecked = 0;
            });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Circle.create({ width: 16, height: 16 });
            Circle.fill(this.pickChecked === 0 ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
            Circle.stroke(this.pickChecked === 0 ? Color.Transparent : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Circle.strokeWidth(2);
        }, Circle);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777492, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.layoutWeight(1);
        }, Text);
        Text.pop();
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create({ space: 24 });
            Row.width('100%');
            Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
            Row.onClick(() => {
                this.pickChecked = 1;
            });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Circle.create({ width: 16, height: 16 });
            Circle.fill(this.pickChecked === 1 ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
            Circle.stroke(this.pickChecked === 1 ? Color.Transparent : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Circle.strokeWidth(2);
        }, Circle);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777331, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.layoutWeight(1);
        }, Text);
        Text.pop();
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 16 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777355, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                // R(x 删除) → s0.s：G() 清覆盖
                this.setSiteMode(this.siteDialogHost, SITE_MODE_DEFAULT);
                this.closeSiteDialog();
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
        }, Blank);
        Blank.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.closeSiteDialog();
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                // v3：0→G() 跟随、1→R(true) 打开、2→R(false) 关闭
                this.setSiteMode(this.siteDialogHost, this.pickChecked === 0 ? SITE_MODE_ON : SITE_MODE_OFF);
                this.closeSiteDialog();
            });
        }, Text);
        Text.pop();
        Row.pop();
        Column.pop();
    }
    private closeSiteDialog(): void {
        if (this.siteDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.siteDialogId);
        this.siteDialogId = -1;
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export class UaExceptionPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.addDialogId = -1;
        this.addHostInput = '';
        this.pickDialogId = -1;
        this.pickHost = '';
        this.pickOptions = [];
        this.pickChecked = -1;
        this.inputDialogId = -1;
        this.inputValue = '';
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
        this.addDialogId = -1;
        this.addHostInput = '';
        this.pickDialogId = -1;
        this.pickHost = '';
        this.pickOptions = [];
        this.pickChecked = -1;
        this.inputDialogId = -1;
        this.inputValue = '';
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
    @Local
    addDialogId: number;
    @Local
    addHostInput: string;
    @Local
    pickDialogId: number;
    @Local
    pickHost: string;
    @Local
    pickOptions: string[];
    @Local
    pickChecked: number;
    @Local
    inputDialogId: number;
    @Local
    inputValue: string;
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777319, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteConfPages.ets", line: 1670, col: 9 });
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
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // q(1, bh 浏览器标识, 全局 UA 名) → jb/v5.u3：g6.i.g(y7)
                    Column.create();
                    // q(1, bh 浏览器标识, 全局 UA 名) → jb/v5.u3：g6.i.g(y7)
                    Column.width('100%');
                    // q(1, bh 浏览器标识, 全局 UA 名) → jb/v5.u3：g6.i.g(y7)
                    Column.padding({ left: 16, right: 16, top: 13, bottom: 13 });
                    // q(1, bh 浏览器标识, 全局 UA 名) → jb/v5.u3：g6.i.g(y7)
                    Column.alignItems(HorizontalAlign.Start);
                    // q(1, bh 浏览器标识, 全局 UA 名) → jb/v5.u3：g6.i.g(y7)
                    Column.id('ssi_v5_1');
                    // q(1, bh 浏览器标识, 全局 UA 名) → jb/v5.u3：g6.i.g(y7)
                    Column.onClick(() => {
                        this.navPathStack.pushPathByName('uaPage', '', true);
                    });
                }, Column);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create({ "id": 16777319, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.fontSize(15);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(1);
                }, Text);
                Text.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create(this.globalUaLabel());
                    Text.fontSize(13);
                    Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(1);
                    Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                    Text.margin({ top: 2 });
                }, Text);
                Text.pop();
                // q(1, bh 浏览器标识, 全局 UA 名) → jb/v5.u3：g6.i.g(y7)
                Column.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // a6.e 添加例外网站（message bi）
                    Row.create({ space: 18 });
                    // a6.e 添加例外网站（message bi）
                    Row.width('100%');
                    // a6.e 添加例外网站（message bi）
                    Row.padding({ left: 16, right: 16, top: 20, bottom: 20 });
                    // a6.e 添加例外网站（message bi）
                    Row.id('ssi_v5_2');
                    // a6.e 添加例外网站（message bi）
                    Row.onClick(() => {
                        this.openAddDialog();
                    });
                }, Row);
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new UiaIcon(this, { icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 18, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteConfPages.ets", line: 1695, col: 15 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    iconSize: 18,
                                    iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 18, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                            });
                        }
                    }, { name: "UiaIcon" });
                }
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create({ "id": 16777529, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.fontSize(14);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(1);
                    Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                }, Text);
                Text.pop();
                // a6.e 添加例外网站（message bi）
                Row.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    // l(i4 例外) + 站点行（host + UA 副标签）
                    if (this.exceptionHosts().length > 0) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Text.create({ "id": 16777577, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.fontSize(12);
                                Text.fontWeight(FontWeight.Bold);
                                Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.width('100%');
                                Text.padding({ left: 16, right: 16, top: 12, bottom: 4 });
                            }, Text);
                            Text.pop();
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                ForEach.create();
                                const forEachItemGenFunction = _item => {
                                    const host = _item;
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Column.create();
                                        Column.width('100%');
                                        Column.padding({ left: 16, right: 16, top: 20, bottom: 20 });
                                        Column.alignItems(HorizontalAlign.Start);
                                        Column.onClick(() => {
                                            this.openSiteUaDialog(host);
                                        });
                                    }, Column);
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Text.create(host);
                                        Text.fontSize(14);
                                        Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                        Text.maxLines(1);
                                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                        Text.width('100%');
                                    }, Text);
                                    Text.pop();
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Text.create(this.siteUaLabel(host));
                                        Text.fontSize(12);
                                        Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                        Text.maxLines(2);
                                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                        Text.width('100%');
                                    }, Text);
                                    Text.pop();
                                    Column.pop();
                                };
                                this.forEachUpdateFunction(elmtId, this.exceptionHosts(), forEachItemGenFunction, (host: string) => host, false, false);
                            }, ForEach);
                            ForEach.pop();
                        });
                    }
                    else {
                        this.ifElseBranchUpdateFunction(1, () => {
                        });
                    }
                }, If);
                If.pop();
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SiteConfPages" });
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
    private globalUaLabel(): string {
        if (this.settings.uaKey === 'custom') {
            return '自定义';
        }
        const def = uaByKey(this.settings.uaKey);
        return def !== null ? def.label : '默认';
    }
    // w5.t：站点 uaChoice != -1000 的条目
    private exceptionHosts(): string[] {
        const result: string[] = [];
        for (let i = 0; i < this.settings.siteSettings.length; i++) {
            const site = this.settings.siteSettings[i];
            if (site.enabled && site.uaMode !== '') {
                result.push(site.host);
            }
        }
        sortHosts(result);
        return result;
    }
    // kb.b.d()：内置 → UA 名；custom → 自定义 UA 串
    private siteUaLabel(host: string): string {
        const site = this.settings.getSiteSetting(host);
        if (site === null) {
            return '';
        }
        if (site.uaMode === 'custom') {
            return site.customUa;
        }
        const def = uaByKey(site.uaMode);
        return def !== null ? def.label : site.uaMode;
    }
    // w5.l(str, cVar)：S(true) 置启用位 → e0(uaMode) + Q(customUa)
    private setSiteUa(host: string, key: string, ua: string): void {
        const site = this.settings.obtainSiteSetting(host);
        site.enabled = true;
        site.uaMode = key;
        site.customUa = ua;
        if (key === '' && site.isEmptyConf()) {
            this.settings.removeSiteSetting(host);
        }
        else {
            this.settings.applySiteConf(site);
        }
    }
    // v5.o3：d0(bc).I(D0 bi 为特定网站设置浏览器标识。).i(...).V(l3: r3(host)).N(cancel)
    private openAddDialog(): void {
        this.addHostInput = '';
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.AddDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.addDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open ua add dialog failed: ${error.message}`);
        });
    }
    AddDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777529, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.width('100%');
            Text.padding({ top: 8, bottom: 8 });
            Text.margin({ left: 16, right: 16, bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777532, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
            Text.margin({ left: 16, right: 16, bottom: 4 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 12, top: 8, bottom: 12 });
            Row.border({ width: { bottom: 1 }, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ placeholder: 'www.example.com', text: this.addHostInput });
            TextInput.fontSize(14);
            TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.placeholderColor({ "id": 16777890, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.placeholderFont({ size: 14 });
            TextInput.backgroundColor(Color.Transparent);
            TextInput.padding({ left: 0, right: 0 });
            TextInput.height(40);
            TextInput.layoutWeight(1);
            TextInput.onChange((value: string) => {
                this.addHostInput = value;
            });
        }, TextInput);
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 16 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
        }, Blank);
        Blank.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.closeAddDialog();
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                // l3 → r3(normalize)：确认后直接打开该站点的 UA 选择弹窗
                const host = normalizeHostInput(this.addHostInput);
                if (host !== '') {
                    this.closeAddDialog();
                    this.openSiteUaDialog(host);
                }
            });
        }, Text);
        Text.pop();
        Row.pop();
        Column.pop();
    }
    private closeAddDialog(): void {
        if (this.addDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.addDialogId);
        this.addDialogId = -1;
    }
    // v5.r3：e0(host).b0([内置 UA..., 自定义 UA..., bm 自定义]).V(ok).R(删除)
    private openSiteUaDialog(host: string): void {
        const options: string[] = [];
        for (let i = 0; i < UA_TABLE.length; i++) {
            options.push(UA_TABLE[i].label);
        }
        for (let i = 0; i < this.settings.customUaList.length; i++) {
            options.push(this.settings.customUaList[i].title);
        }
        options.push('自定义');
        const site = this.settings.getSiteSetting(host);
        let checked = -1;
        if (site !== null && site.uaMode !== '') {
            if (site.uaMode === 'custom') {
                checked = options.length - 1;
            }
            else {
                for (let i = 0; i < UA_TABLE.length; i++) {
                    if (UA_TABLE[i].key === site.uaMode) {
                        checked = i;
                        break;
                    }
                }
                if (checked < 0 && site.customUa !== '') {
                    for (let i = 0; i < this.settings.customUaList.length; i++) {
                        if (this.settings.customUaList[i].ua === site.customUa) {
                            checked = UA_TABLE.length + i;
                            break;
                        }
                    }
                }
            }
        }
        this.pickHost = host;
        this.pickOptions = options;
        this.pickChecked = checked;
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.SiteUaDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.pickDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open ua site dialog failed: ${error.message}`);
        });
    }
    SiteUaDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.pickHost);
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.width('100%');
            Text.padding({ top: 8, bottom: 8 });
            Text.margin({ left: 16, right: 16, bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            ForEach.create();
            const forEachItemGenFunction = (_item, index: number) => {
                const label = _item;
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Row.create({ space: 24 });
                    Row.width('100%');
                    Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
                    Row.onClick(() => {
                        this.pickChecked = index;
                    });
                }, Row);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Circle.create({ width: 16, height: 16 });
                    Circle.fill(this.pickChecked === index ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
                    Circle.stroke(this.pickChecked === index ? Color.Transparent : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Circle.strokeWidth(2);
                }, Circle);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create(label);
                    Text.fontSize(14);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(2);
                    Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                    Text.layoutWeight(1);
                }, Text);
                Text.pop();
                Row.pop();
            };
            this.forEachUpdateFunction(elmtId, this.pickOptions, forEachItemGenFunction, (label: string) => label, true, false);
        }, ForEach);
        ForEach.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 16 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777355, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                // R(x 删除) → w5.u：e0(-1000) 清覆盖
                this.setSiteUa(this.pickHost, '', '');
                this.closeSiteUaDialog();
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
        }, Blank);
        Blank.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.closeSiteUaDialog();
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                const index = this.pickChecked;
                if (index >= 0) {
                    if (index === this.pickOptions.length - 1) {
                        // -999 → q3 自定义输入弹窗
                        this.closeSiteUaDialog();
                        this.openCustomInput();
                    }
                    else if (index < UA_TABLE.length) {
                        this.setSiteUa(this.pickHost, UA_TABLE[index].key, '');
                        this.closeSiteUaDialog();
                    }
                    else {
                        const entry = this.settings.customUaList[index - UA_TABLE.length];
                        this.setSiteUa(this.pickHost, 'custom', entry.ua);
                        this.closeSiteUaDialog();
                    }
                }
                else {
                    this.closeSiteUaDialog();
                }
            });
        }, Text);
        Text.pop();
        Row.pop();
        Column.pop();
    }
    private closeSiteUaDialog(): void {
        if (this.pickDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.pickDialogId);
        this.pickDialogId = -1;
    }
    // v5.q3：d0(bm 自定义).u(false).i(现值, bh, 3).V(g3: l(str, ja.c.l(-999, input)))
    private openCustomInput(): void {
        const site = this.settings.getSiteSetting(this.pickHost);
        this.inputValue = site !== null && site.uaMode === 'custom' ? site.customUa : '';
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.CustomInputDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.inputDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open ua custom input dialog failed: ${error.message}`);
        });
    }
    CustomInputDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777245, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.width('100%');
            Text.padding({ top: 8, bottom: 8 });
            Text.margin({ left: 16, right: 16, bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 12, top: 8, bottom: 12 });
            Row.border({ width: { bottom: 1 }, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ placeholder: { "id": 16777319, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, text: this.inputValue });
            TextInput.fontSize(14);
            TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.backgroundColor(Color.Transparent);
            TextInput.padding({ left: 0, right: 0 });
            TextInput.height(40);
            TextInput.layoutWeight(1);
            TextInput.onChange((value: string) => {
                this.inputValue = value;
            });
        }, TextInput);
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 16 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
        }, Blank);
        Blank.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.closeCustomInput();
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                // g3：l(str, ja.c.l(-999, str2, str2))——空输入不动作
                const ua = this.inputValue.trim();
                if (ua !== '') {
                    this.setSiteUa(this.pickHost, 'custom', ua);
                }
                this.closeCustomInput();
            });
        }, Text);
        Text.pop();
        Row.pop();
        Column.pop();
    }
    private closeCustomInput(): void {
        if (this.inputDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.inputDialogId);
        this.inputDialogId = -1;
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export class ImageSettingPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.addDialogId = -1;
        this.addHostInput = '';
        this.siteDialogId = -1;
        this.siteDialogHost = '';
        this.pickChecked = -1;
        this.globalDialogId = -1;
        this.globalChecked = 1;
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
        this.addDialogId = -1;
        this.addHostInput = '';
        this.siteDialogId = -1;
        this.siteDialogHost = '';
        this.pickChecked = -1;
        this.globalDialogId = -1;
        this.globalChecked = 1;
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
    @Local
    addDialogId: number;
    @Local
    addHostInput: string;
    @Local
    siteDialogId: number;
    @Local
    siteDialogHost: string;
    @Local
    pickChecked: number;
    // 全局三态弹窗（n1.t3：e0(kt).b0([kr,kq,kp]).f0()）
    @Local
    globalDialogId: number;
    @Local
    globalChecked: number;
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777606, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteConfPages.ets", line: 2279, col: 9 });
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
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // q(1, kt 图像, r3(q(), r()))
                    Column.create();
                    // q(1, kt 图像, r3(q(), r()))
                    Column.width('100%');
                    // q(1, kt 图像, r3(q(), r()))
                    Column.padding({ left: 16, right: 16, top: 13, bottom: 13 });
                    // q(1, kt 图像, r3(q(), r()))
                    Column.alignItems(HorizontalAlign.Start);
                    // q(1, kt 图像, r3(q(), r()))
                    Column.id('ssi_n1_1');
                    // q(1, kt 图像, r3(q(), r()))
                    Column.onClick(() => {
                        this.openGlobalDialog();
                    });
                }, Column);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create({ "id": 16777606, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.fontSize(15);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(1);
                }, Text);
                Text.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create(this.globalValue());
                    Text.fontSize(13);
                    Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(1);
                    Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                    Text.margin({ top: 2 });
                }, Text);
                Text.pop();
                // q(1, kt 图像, r3(q(), r()))
                Column.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // a6.e 添加例外网站
                    Row.create({ space: 18 });
                    // a6.e 添加例外网站
                    Row.width('100%');
                    // a6.e 添加例外网站
                    Row.padding({ left: 16, right: 16, top: 20, bottom: 20 });
                    // a6.e 添加例外网站
                    Row.id('ssi_n1_2');
                    // a6.e 添加例外网站
                    Row.onClick(() => {
                        this.openAddDialog();
                    });
                }, Row);
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new UiaIcon(this, { icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 18, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteConfPages.ets", line: 2304, col: 15 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    iconSize: 18,
                                    iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 18, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                            });
                        }
                    }, { name: "UiaIcon" });
                }
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create({ "id": 16777529, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.fontSize(14);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(1);
                    Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                }, Text);
                Text.pop();
                // a6.e 添加例外网站
                Row.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    // 第一组：cx 已禁止（imageMode=2）
                    if (this.hostsOfMode(SITE_MODE_OFF).length > 0) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Text.create({ "id": 16777540, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.fontSize(12);
                                Text.fontWeight(FontWeight.Bold);
                                Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.width('100%');
                                Text.padding({ left: 16, right: 16, top: 12, bottom: 4 });
                            }, Text);
                            Text.pop();
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                ForEach.create();
                                const forEachItemGenFunction = _item => {
                                    const host = _item;
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Text.create(host);
                                        Text.fontSize(14);
                                        Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                        Text.maxLines(1);
                                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                        Text.width('100%');
                                        Text.padding({ left: 16, right: 16, top: 20, bottom: 20 });
                                        Text.onClick(() => {
                                            this.openSiteDialog(host);
                                        });
                                    }, Text);
                                    Text.pop();
                                };
                                this.forEachUpdateFunction(elmtId, this.hostsOfMode(SITE_MODE_OFF), forEachItemGenFunction, (host: string) => `d-${host}`, false, false);
                            }, ForEach);
                            ForEach.pop();
                        });
                    }
                    // 第二组：z10 ? c8 允许 : i4 例外（imageMode=1）
                    else {
                        this.ifElseBranchUpdateFunction(1, () => {
                        });
                    }
                }, If);
                If.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    // 第二组：z10 ? c8 允许 : i4 例外（imageMode=1）
                    if (this.hostsOfMode(SITE_MODE_ON).length > 0) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Text.create(this.globalShown() ? { "id": 16777729, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777577, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.fontSize(12);
                                Text.fontWeight(FontWeight.Bold);
                                Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.width('100%');
                                Text.padding({ left: 16, right: 16, top: 12, bottom: 4 });
                            }, Text);
                            Text.pop();
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                ForEach.create();
                                const forEachItemGenFunction = _item => {
                                    const host = _item;
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Text.create(host);
                                        Text.fontSize(14);
                                        Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                        Text.maxLines(1);
                                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                        Text.width('100%');
                                        Text.padding({ left: 16, right: 16, top: 20, bottom: 20 });
                                        Text.onClick(() => {
                                            this.openSiteDialog(host);
                                        });
                                    }, Text);
                                    Text.pop();
                                };
                                this.forEachUpdateFunction(elmtId, this.hostsOfMode(SITE_MODE_ON), forEachItemGenFunction, (host: string) => `a-${host}`, false, false);
                            }, ForEach);
                            ForEach.pop();
                        });
                    }
                    else {
                        this.ifElseBranchUpdateFunction(1, () => {
                        });
                    }
                }, If);
                If.pop();
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SiteConfPages" });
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
    // n1.r3(q, r)：r → kx 仅在 Wi-Fi 连接时允许网页显示图像；q → kw 允许网站显示图像；否则 cx
    private globalValue(): string {
        if (this.settings.wifiOnlyImages) {
            return '仅在 Wi-Fi 连接时允许网页显示图像';
        }
        return this.settings.noImage ? '已禁止' : '允许网站显示图像';
    }
    private globalShown(): boolean {
        return !this.settings.noImage || this.settings.wifiOnlyImages;
    }
    private hostsOfMode(mode: number): string[] {
        const result: string[] = [];
        for (let i = 0; i < this.settings.siteSettings.length; i++) {
            const site = this.settings.siteSettings[i];
            if (site.enabled && site.imageMode === mode) {
                result.push(site.host);
            }
        }
        sortHosts(result);
        return result;
    }
    private setSiteMode(host: string, mode: number): void {
        const site = this.settings.obtainSiteSetting(host);
        site.enabled = true;
        site.imageMode = mode;
        if (mode === SITE_MODE_DEFAULT && site.isEmptyConf()) {
            this.settings.removeSiteSetting(host);
        }
        else {
            this.settings.applySiteConf(site);
        }
    }
    // n1.t3：三态弹窗 [kr 有图模式, kq 无图模式, kp 仅 Wi-Fi 有图]
    private openGlobalDialog(): void {
        this.globalChecked = this.settings.wifiOnlyImages ? 2 : (this.settings.noImage ? 1 : 0);
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.GlobalDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.globalDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open image global dialog failed: ${error.message}`);
        });
    }
    GlobalDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777606, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.width('100%');
            Text.padding({ top: 8, bottom: 8 });
            Text.margin({ left: 16, right: 16, bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            ForEach.create();
            const forEachItemGenFunction = (_item, index: number) => {
                const label = _item;
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Row.create({ space: 24 });
                    Row.width('100%');
                    Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
                    Row.onClick(() => {
                        // n1.g3：u(i11 == 2, i11 != 1)——有图(0)/无图(1)/仅 Wi-Fi(2)
                        this.settings.setNoImage(index === 1);
                        this.settings.setWifiOnlyImages(index === 2);
                        this.closeGlobalDialog();
                    });
                }, Row);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Circle.create({ width: 16, height: 16 });
                    Circle.fill(this.globalChecked === index ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
                    Circle.stroke(this.globalChecked === index ? Color.Transparent : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Circle.strokeWidth(2);
                }, Circle);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create(label);
                    Text.fontSize(14);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(1);
                    Text.layoutWeight(1);
                }, Text);
                Text.pop();
                Row.pop();
            };
            this.forEachUpdateFunction(elmtId, [{ "id": 16777436, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777486, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777438, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }], forEachItemGenFunction, (label: string) => label, true, false);
        }, ForEach);
        ForEach.pop();
        Column.pop();
    }
    private closeGlobalDialog(): void {
        if (this.globalDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.globalDialogId);
        this.globalDialogId = -1;
    }
    // n1.o3：d0(bc).J(q ? kv : ku).i(...).V(n3: l(host, !q)).N(cancel)
    private openAddDialog(): void {
        this.addHostInput = '';
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.AddDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.addDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open image add dialog failed: ${error.message}`);
        });
    }
    AddDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777529, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.width('100%');
            Text.padding({ top: 8, bottom: 8 });
            Text.margin({ left: 16, right: 16, bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // kv 禁止特定网站加载图像。/ ku 允许特定网站显示图像。
            Text.create(this.globalShown() ? { "id": 16777608, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777607, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // kv 禁止特定网站加载图像。/ ku 允许特定网站显示图像。
            Text.fontSize(14);
            // kv 禁止特定网站加载图像。/ ku 允许特定网站显示图像。
            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // kv 禁止特定网站加载图像。/ ku 允许特定网站显示图像。
            Text.width('100%');
            // kv 禁止特定网站加载图像。/ ku 允许特定网站显示图像。
            Text.margin({ left: 16, right: 16, bottom: 4 });
        }, Text);
        // kv 禁止特定网站加载图像。/ ku 允许特定网站显示图像。
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 12, top: 8, bottom: 12 });
            Row.border({ width: { bottom: 1 }, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ placeholder: 'www.example.com', text: this.addHostInput });
            TextInput.fontSize(14);
            TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.placeholderColor({ "id": 16777890, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.placeholderFont({ size: 14 });
            TextInput.backgroundColor(Color.Transparent);
            TextInput.padding({ left: 0, right: 0 });
            TextInput.height(40);
            TextInput.layoutWeight(1);
            TextInput.onChange((value: string) => {
                this.addHostInput = value;
            });
        }, TextInput);
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 16 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
        }, Blank);
        Blank.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.closeAddDialog();
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                // n3：l(host, !q)——有图 → 站点禁止(2)；无图/仅WiFi → 站点允许(1)
                const host = normalizeHostInput(this.addHostInput);
                if (host !== '') {
                    this.setSiteMode(host, this.globalShown() ? SITE_MODE_OFF : SITE_MODE_ON);
                }
                this.closeAddDialog();
            });
        }, Text);
        Text.pop();
        Row.pop();
        Column.pop();
    }
    private closeAddDialog(): void {
        if (this.addDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.addDialogId);
        this.addDialogId = -1;
    }
    // n1.q3：e0(host).b0([允许, 禁止]).V(ok).R(删除)
    private openSiteDialog(host: string): void {
        this.siteDialogHost = host;
        this.pickChecked = this.settings.getSiteSetting(host)?.imageMode === SITE_MODE_ON ? 0 : 1;
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.SiteDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.siteDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open image site dialog failed: ${error.message}`);
        });
    }
    SiteDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.siteDialogHost);
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.width('100%');
            Text.padding({ top: 8, bottom: 8 });
            Text.margin({ left: 16, right: 16, bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create({ space: 24 });
            Row.width('100%');
            Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
            Row.onClick(() => {
                this.pickChecked = 0;
            });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Circle.create({ width: 16, height: 16 });
            Circle.fill(this.pickChecked === 0 ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
            Circle.stroke(this.pickChecked === 0 ? Color.Transparent : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Circle.strokeWidth(2);
        }, Circle);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777729, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.layoutWeight(1);
        }, Text);
        Text.pop();
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create({ space: 24 });
            Row.width('100%');
            Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
            Row.onClick(() => {
                this.pickChecked = 1;
            });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Circle.create({ width: 16, height: 16 });
            Circle.fill(this.pickChecked === 1 ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
            Circle.stroke(this.pickChecked === 1 ? Color.Transparent : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Circle.strokeWidth(2);
        }, Circle);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777538, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.layoutWeight(1);
        }, Text);
        Text.pop();
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 16 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777355, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.setSiteMode(this.siteDialogHost, SITE_MODE_DEFAULT);
                this.closeSiteDialog();
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
        }, Blank);
        Blank.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.closeSiteDialog();
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                // h3：0→J() 跟随、1→X(true) 允许、2→X(false) 禁止
                this.setSiteMode(this.siteDialogHost, this.pickChecked === 0 ? SITE_MODE_ON : SITE_MODE_OFF);
                this.closeSiteDialog();
            });
        }, Text);
        Text.pop();
        Row.pop();
        Column.pop();
    }
    private closeSiteDialog(): void {
        if (this.siteDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.siteDialogId);
        this.siteDialogId = -1;
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export class JavaScriptSettingPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.addDialogId = -1;
        this.addHostInput = '';
        this.siteDialogId = -1;
        this.siteDialogHost = '';
        this.pickChecked = -1;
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
        this.addDialogId = -1;
        this.addHostInput = '';
        this.siteDialogId = -1;
        this.siteDialogHost = '';
        this.pickChecked = -1;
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
    @Local
    addDialogId: number;
    @Local
    addHostInput: string;
    @Local
    siteDialogId: number;
    @Local
    siteDialogHost: string;
    @Local
    pickChecked: number;
    private bindAppBar(): void {
        AppBar.show({
            title: 'JavaScript',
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteConfPages.ets", line: 2829, col: 9 });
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
                            // n(1, lx JavaScript, z10 ? m0 允许网页运行 JavaScript : cx, z10)
                            SettingCheckRow(this, {
                                rowLabel: 'JavaScript', searchId: 'ssi_y1_1',
                                rowDesc: this.settings.jsEnabled ? { "id": 16777616, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777540, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.jsEnabled,
                                onCheckRow: (isOn: boolean): void => {
                                    this.settings.setJsEnabled(isOn);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteConfPages.ets", line: 2833, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: 'JavaScript',
                                    searchId: 'ssi_y1_1',
                                    rowDesc: this.settings.jsEnabled ? { "id": 16777616, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777540, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    isChecked: this.settings.jsEnabled,
                                    onCheckRow: (isOn: boolean): void => {
                                        this.settings.setJsEnabled(isOn);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: 'JavaScript', searchId: 'ssi_y1_1',
                                rowDesc: this.settings.jsEnabled ? { "id": 16777616, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777540, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.jsEnabled
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // a6.e 添加例外网站
                    Row.create({ space: 18 });
                    // a6.e 添加例外网站
                    Row.width('100%');
                    // a6.e 添加例外网站
                    Row.padding({ left: 16, right: 16, top: 20, bottom: 20 });
                    // a6.e 添加例外网站
                    Row.id('ssi_y1_2');
                    // a6.e 添加例外网站
                    Row.onClick(() => {
                        this.openAddDialog();
                    });
                }, Row);
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new UiaIcon(this, { icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 18, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteConfPages.ets", line: 2843, col: 15 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    iconSize: 18,
                                    iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 18, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                            });
                        }
                    }, { name: "UiaIcon" });
                }
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create({ "id": 16777529, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.fontSize(14);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(1);
                    Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                }, Text);
                Text.pop();
                // a6.e 添加例外网站
                Row.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    // 第一组：cx 已禁止（javaScriptMode=2）
                    if (this.hostsOfMode(SITE_MODE_OFF).length > 0) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Text.create({ "id": 16777540, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.fontSize(12);
                                Text.fontWeight(FontWeight.Bold);
                                Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.width('100%');
                                Text.padding({ left: 16, right: 16, top: 12, bottom: 4 });
                            }, Text);
                            Text.pop();
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                ForEach.create();
                                const forEachItemGenFunction = _item => {
                                    const host = _item;
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Text.create(host);
                                        Text.fontSize(14);
                                        Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                        Text.maxLines(1);
                                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                        Text.width('100%');
                                        Text.padding({ left: 16, right: 16, top: 20, bottom: 20 });
                                        Text.onClick(() => {
                                            this.openSiteDialog(host);
                                        });
                                    }, Text);
                                    Text.pop();
                                };
                                this.forEachUpdateFunction(elmtId, this.hostsOfMode(SITE_MODE_OFF), forEachItemGenFunction, (host: string) => `d-${host}`, false, false);
                            }, ForEach);
                            ForEach.pop();
                        });
                    }
                    // 第二组：z10 ? c8 允许 : i4 例外（javaScriptMode=1）
                    else {
                        this.ifElseBranchUpdateFunction(1, () => {
                        });
                    }
                }, If);
                If.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    // 第二组：z10 ? c8 允许 : i4 例外（javaScriptMode=1）
                    if (this.hostsOfMode(SITE_MODE_ON).length > 0) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Text.create(this.settings.jsEnabled ? { "id": 16777729, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777577, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.fontSize(12);
                                Text.fontWeight(FontWeight.Bold);
                                Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.width('100%');
                                Text.padding({ left: 16, right: 16, top: 12, bottom: 4 });
                            }, Text);
                            Text.pop();
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                ForEach.create();
                                const forEachItemGenFunction = _item => {
                                    const host = _item;
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Text.create(host);
                                        Text.fontSize(14);
                                        Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                        Text.maxLines(1);
                                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                        Text.width('100%');
                                        Text.padding({ left: 16, right: 16, top: 20, bottom: 20 });
                                        Text.onClick(() => {
                                            this.openSiteDialog(host);
                                        });
                                    }, Text);
                                    Text.pop();
                                };
                                this.forEachUpdateFunction(elmtId, this.hostsOfMode(SITE_MODE_ON), forEachItemGenFunction, (host: string) => `a-${host}`, false, false);
                            }, ForEach);
                            ForEach.pop();
                        });
                    }
                    else {
                        this.ifElseBranchUpdateFunction(1, () => {
                        });
                    }
                }, If);
                If.pop();
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SiteConfPages" });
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
    private hostsOfMode(mode: number): string[] {
        const result: string[] = [];
        for (let i = 0; i < this.settings.siteSettings.length; i++) {
            const site = this.settings.siteSettings[i];
            if (site.enabled && site.javaScriptMode === mode) {
                result.push(site.host);
            }
        }
        sortHosts(result);
        return result;
    }
    private setSiteMode(host: string, mode: number): void {
        const site = this.settings.obtainSiteSetting(host);
        site.enabled = true;
        site.javaScriptMode = mode;
        if (mode === SITE_MODE_DEFAULT && site.isEmptyConf()) {
            this.settings.removeSiteSetting(host);
        }
        else {
            this.settings.applySiteConf(site);
        }
    }
    // y1.o3：d0(bc).J(zP ? lz : ly).i(...).V(k3: l(host, !zP)).N(cancel)
    private openAddDialog(): void {
        this.addHostInput = '';
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.AddDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.addDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open js add dialog failed: ${error.message}`);
        });
    }
    AddDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777529, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.width('100%');
            Text.padding({ top: 8, bottom: 8 });
            Text.margin({ left: 16, right: 16, bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // lz 禁止特定网站运行 JavaScript。/ ly 允许特定网站运行 JavaScript。
            Text.create(this.settings.jsEnabled ? { "id": 16777615, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777614, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // lz 禁止特定网站运行 JavaScript。/ ly 允许特定网站运行 JavaScript。
            Text.fontSize(14);
            // lz 禁止特定网站运行 JavaScript。/ ly 允许特定网站运行 JavaScript。
            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // lz 禁止特定网站运行 JavaScript。/ ly 允许特定网站运行 JavaScript。
            Text.width('100%');
            // lz 禁止特定网站运行 JavaScript。/ ly 允许特定网站运行 JavaScript。
            Text.margin({ left: 16, right: 16, bottom: 4 });
        }, Text);
        // lz 禁止特定网站运行 JavaScript。/ ly 允许特定网站运行 JavaScript。
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 12, top: 8, bottom: 12 });
            Row.border({ width: { bottom: 1 }, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ placeholder: 'www.example.com', text: this.addHostInput });
            TextInput.fontSize(14);
            TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.placeholderColor({ "id": 16777890, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.placeholderFont({ size: 14 });
            TextInput.backgroundColor(Color.Transparent);
            TextInput.padding({ left: 0, right: 0 });
            TextInput.height(40);
            TextInput.layoutWeight(1);
            TextInput.onChange((value: string) => {
                this.addHostInput = value;
            });
        }, TextInput);
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 16 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
        }, Blank);
        Blank.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.closeAddDialog();
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                // k3：l(host, !zP)——全局允许 → 站点禁止(2)；全局禁止 → 站点允许(1)
                const host = normalizeHostInput(this.addHostInput);
                if (host !== '') {
                    this.setSiteMode(host, this.settings.jsEnabled ? SITE_MODE_OFF : SITE_MODE_ON);
                }
                this.closeAddDialog();
            });
        }, Text);
        Text.pop();
        Row.pop();
        Column.pop();
    }
    private closeAddDialog(): void {
        if (this.addDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.addDialogId);
        this.addDialogId = -1;
    }
    // y1.q3：e0(host).b0([允许, 禁止]).V(ok).R(删除)
    private openSiteDialog(host: string): void {
        this.siteDialogHost = host;
        this.pickChecked = this.settings.getSiteSetting(host)?.javaScriptMode === SITE_MODE_ON ? 0 : 1;
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.SiteDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.siteDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open js site dialog failed: ${error.message}`);
        });
    }
    SiteDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.siteDialogHost);
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.width('100%');
            Text.padding({ top: 8, bottom: 8 });
            Text.margin({ left: 16, right: 16, bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create({ space: 24 });
            Row.width('100%');
            Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
            Row.onClick(() => {
                this.pickChecked = 0;
            });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Circle.create({ width: 16, height: 16 });
            Circle.fill(this.pickChecked === 0 ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
            Circle.stroke(this.pickChecked === 0 ? Color.Transparent : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Circle.strokeWidth(2);
        }, Circle);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777729, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.layoutWeight(1);
        }, Text);
        Text.pop();
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create({ space: 24 });
            Row.width('100%');
            Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
            Row.onClick(() => {
                this.pickChecked = 1;
            });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Circle.create({ width: 16, height: 16 });
            Circle.fill(this.pickChecked === 1 ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
            Circle.stroke(this.pickChecked === 1 ? Color.Transparent : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Circle.strokeWidth(2);
        }, Circle);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777538, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.layoutWeight(1);
        }, Text);
        Text.pop();
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 16 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777355, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.setSiteMode(this.siteDialogHost, SITE_MODE_DEFAULT);
                this.closeSiteDialog();
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
        }, Blank);
        Blank.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.closeSiteDialog();
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                // E3：0→跟随、1→Z(true) 允许、2→Z(false) 禁止
                this.setSiteMode(this.siteDialogHost, this.pickChecked === 0 ? SITE_MODE_ON : SITE_MODE_OFF);
                this.closeSiteDialog();
            });
        }, Text);
        Text.pop();
        Row.pop();
        Column.pop();
    }
    private closeSiteDialog(): void {
        if (this.siteDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.siteDialogId);
        this.siteDialogId = -1;
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function SiteConfDetailPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new SiteConfDetailPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteConfPages.ets", line: 3208, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "SiteConfDetailPage" });
    }
}
export function DesktopModePageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new DesktopModePage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteConfPages.ets", line: 3213, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "DesktopModePage" });
    }
}
export function UaExceptionPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new UaExceptionPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteConfPages.ets", line: 3218, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "UaExceptionPage" });
    }
}
export function ImageSettingPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new ImageSettingPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteConfPages.ets", line: 3223, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "ImageSettingPage" });
    }
}
export function JavaScriptSettingPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new JavaScriptSettingPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteConfPages.ets", line: 3228, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "JavaScriptSettingPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("siteDetail", wrapBuilder(SiteConfDetailPageBuilder));
        NavigationBuilderRegister("desktopMode", wrapBuilder(DesktopModePageBuilder));
        NavigationBuilderRegister("uaException", wrapBuilder(UaExceptionPageBuilder));
        NavigationBuilderRegister("imageSetting", wrapBuilder(ImageSettingPageBuilder));
        NavigationBuilderRegister("jsSetting", wrapBuilder(JavaScriptSettingPageBuilder));
    }
})();
