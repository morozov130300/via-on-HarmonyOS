if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { TOAST_SHORT } from "@normalized:N&&&entry/src/main/ets/common/ToastDuration&";
import { HomePage } from "@normalized:N&&&entry/src/main/ets/components/HomePage&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { BrowserDb } from "@normalized:N&&&entry/src/main/ets/common/Database&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { UiaIcon } from "@normalized:N&&&entry/src/main/ets/components/UiaIcon&";
import { UiaDialogButton } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogButton&";
import { computeDialogWidthVp } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogCard&";
import { UiInsets } from "@normalized:N&&&entry/src/main/ets/common/Immersive&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
import fileIo from "@ohos:file.fs";
import picker from "@ohos:file.picker";
import curves from "@native:ohos.curves";
import type { BusinessError } from "@ohos:base";
import { HOME_ADV_AREAS, HOME_ADV_EFFECTS, HOME_BG_COLORS, HOME_DIM_MAX, HOME_DIM_MIN, HOME_FAV_DIM_MAX, HOME_FAV_DIM_MIN, HOME_FAV_ICON_STYLES, HOME_FAV_SHADOWS, HOME_LOGO_FONT_MAX, HOME_LOGO_FONT_MIN, HOME_LOGO_STYLES, HOME_PCT_MAX, HOME_PCT_MIN, HOME_PILL_STYLES, HOME_STROKE_MAX } from "@normalized:N&&&entry/src/main/ets/common/HomeStyle&";
const KIND_SLIDER: string = 'slider';
const KIND_ACTION: string = 'action';
// 分类索引（原版 q.xml RadioGroup 子项顺序：Logo / 搜索框 / 背景 / 收藏 / 高级）
const TAB_BG: number = 2;
// 背景色板单元格类型（原版 g9.b / g9.c 两态）
const PALETTE_DEFAULT: number = 0;
const PALETTE_IMAGE: number = 1;
const PALETTE_COLOR: number = 2;
// 原版 d9/q.java z3(-1)/z3(id) 收起/展开参数面板：x.r.c(...).d(200).e(x8.h.b())，
// b() = z.b.a(0.2f,0.2f,0.8f,0.8f)；收起位移 = 面板自身高度（滑到 TabBar 背后），
// 展开从下方滑回。对应鸿蒙 cubicBezier(0.2,0.2,0.8,0.8) + translate。
const PANEL_ANIM_MS: number = 200;
const PANEL_CURVE: ICurve = curves.cubicBezierCurve(0.2, 0.2, 0.8, 0.8);
// 原版 q.xml 参数面板容器 bj 固定高 136dp（SeekBar 40 + RecyclerView 96）
const PANEL_BOX_HEIGHT: number = 136;
// 原版选项文案资源（x7.u.* → values-zh-rCN/strings.xml），HomeStyle 的同名 string 数组
// 供 HomePage 做语义判断用，这里单独持有 Resource 版供定制页显示，避免破坏主页逻辑。
const LOGO_STYLES_R: ResourceStr[] = [
    '',
    { "id": 16777543, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
    { "id": 16777613, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
    { "id": 16777533, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
];
const LOGO_TYPES_R: Resource[] = [
    { "id": 16777559, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
    { "id": 16777653, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
    { "id": 16777702, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
    { "id": 16777605, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
    { "id": 16777627, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
];
const PILL_STYLES_R: Resource[] = [{ "id": 16777674, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777673, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
const FAV_ICON_STYLES_R: Resource[] = [{ "id": 16777591, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777592, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
const FAV_SHADOWS_R: Resource[] = [{ "id": 16777588, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777589, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
const ADV_EFFECTS_R: Resource[] = [{ "id": 16777671, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777670, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
const ADV_AREAS_R: Resource[] = [{ "id": 16777678, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777677, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
class CustomParam {
    id: string;
    icon: Resource;
    label: Resource;
    kind: string;
    min: number = 0;
    max: number = 100;
    unit: string = '';
    zeroLabel: Resource = { "id": 16777525, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
    // 原版 h9/b 的 zeroValue（e(min, 文案)）：滑杆停在该值即代表「自适应」，存 0。
    // -1 = 无该语义（如圆角值、描边粗细）。
    zeroValue: number = -1;
    // 原版部分图标是 <rotate 90°> XML 包裹同一 PNG（a4/a1/a2），移植用旋转角度等价
    rotateDeg: number = 0;
    constructor(id: string, icon: Resource, label: Resource, kind: string) {
        this.id = id;
        this.icon = icon;
        this.label = label;
        this.kind = kind;
    }
}
export class SettingsCustomPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.insets = UiInsets.getInstance();
        this.activeTab = 0;
        this.tabHighlight = 0;
        this.activeSlider = '';
        this.sliderPos = 0;
        this.panelWidth = 0;
        this.bgPalette = false;
        this.logoDialogShow = false;
        this.confirmKind = '';
        this.textDraft = '';
        this.textKind = '';
        this.panelTab = 0;
        this.panelShift = 0;
        this.panelVisible = true;
        this.dragValue = -1;
        this.tabs = [
            { "id": 16777693, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            { "id": 16777694, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            { "id": 16777691, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            { "id": 16777518, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            { "id": 16777681, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
        ];
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
        this.activeTab = 0;
        this.tabHighlight = 0;
        this.activeSlider = '';
        this.sliderPos = 0;
        this.panelWidth = 0;
        this.bgPalette = false;
        this.logoDialogShow = false;
        this.confirmKind = '';
        this.textDraft = '';
        this.textKind = '';
        this.panelTab = 0;
        this.panelShift = 0;
        this.panelVisible = true;
        this.dragValue = -1;
    }
    private settings: AppSettings;
    private navPathStack: NavPathStack;
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    private insets: UiInsets;
    @Local
    activeTab: number;
    // 原版 d9/q.java RadioGroup checked 态：分类 accent 高亮在点击瞬间切换/清除
    // （clearCheck/check 同步），与面板内容态（activeTab，动画结束才落 -1）分离
    @Local
    tabHighlight: number;
    @Local
    activeSlider: string;
    @Local
    sliderPos: number;
    // 面板实际宽度（vp）：原版色板每格宽 = ceil(容器宽 / 56dp) 再摊平
    @Local
    panelWidth: number;
    // 原版 e9.i：背景分类不是「参数条目」，而是把整块 RecyclerView 换成色板适配器
    // （无背景图 → k3() 直接上色板；有背景图 → 先上参数条目，点「背景」条目 k3() 再换色板）。
    // 两个视图互斥，不是叠加。
    @Local
    bgPalette: boolean;
    @Local
    logoDialogShow: boolean;
    @Local
    confirmKind: string;
    @Local
    textDraft: string;
    // 与同组弹窗状态一致必须是 @Local：V2 下普通 private 赋值不触发重渲染，
    // 否则选「文字」/「HTML 代码」后 TextInputDialog 永远不出现（点不动）。
    @Local
    textKind: string;
    // 参数面板（滑杆 + 条目行）收起/展开动画：-1 收起态；展开/收起期间保持上一次
    // 有效分类，动画结束才真正切 activeTab，避免内容在动画中途被清空跳变。
    @Local
    panelTab: number;
    @Local
    panelShift: number;
    @Local
    panelVisible: boolean;
    // 拖动中的滑杆值镜像：原版 onProgressChanged 只更新 h9.b 条目对象并
    // notifyItemRangeChanged(position) 重绑那一条（数值文本逐帧刷新）；SeekBar 本体
    // 纯手势驱动不被代码回写。移植等价：value 用 sliderPos（滑杆自己的镜像，onChange
    // 不回写它以外的状态），条目数值文本用 dragValue。两者分离才能保证 Slider 组件
    // 不被逐帧重建、accent 进度条/滑块严格跟手（重建会打断手势）。
    @Local
    dragValue: number;
    private tabs: Resource[];
    private dialogWidth(): number {
        return computeDialogWidthVp();
    }
    private homeImageUrl(): string {
        const path = this.settings.homeBgImage;
        return path.startsWith('file://') ? path : `file://${path}`;
    }
    private homeBgOverlayAlpha(): string {
        const alpha = Math.round(this.settings.homeBgOpacity * 2.55);
        return alpha.toString(16).padStart(2, '0');
    }
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777350, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onBack: () => {
                this.navPathStack.pop();
            }
        }, this);
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            NavDestination.create(() => {
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // 全屏弹窗必须显式层叠在主内容之上。NavDestination 只声明「子组件个数：多个」，
                    // 并非 Stack 层叠语义；主内容 Column 已 height('100%') 占满，内联的全屏弹窗会被
                    // 排到视口之外 → 点「Logo」参数项状态已变但弹窗看不见、点不到（即「点不动」）。
                    // 与 OfflinePage 一致：外层 Stack 包裹，后入栈的弹窗覆盖主内容并优先接收点击。
                    Stack.create();
                    // 全屏弹窗必须显式层叠在主内容之上。NavDestination 只声明「子组件个数：多个」，
                    // 并非 Stack 层叠语义；主内容 Column 已 height('100%') 占满，内联的全屏弹窗会被
                    // 排到视口之外 → 点「Logo」参数项状态已变但弹窗看不见、点不到（即「点不动」）。
                    // 与 OfflinePage 一致：外层 Stack 包裹，后入栈的弹窗覆盖主内容并优先接收点击。
                    Stack.width('100%');
                    // 全屏弹窗必须显式层叠在主内容之上。NavDestination 只声明「子组件个数：多个」，
                    // 并非 Stack 层叠语义；主内容 Column 已 height('100%') 占满，内联的全屏弹窗会被
                    // 排到视口之外 → 点「Logo」参数项状态已变但弹窗看不见、点不到（即「点不动」）。
                    // 与 OfflinePage 一致：外层 Stack 包裹，后入栈的弹窗覆盖主内容并优先接收点击。
                    Stack.height('100%');
                }, Stack);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Column.create();
                    Column.width('100%');
                    Column.height('100%');
                }, Column);
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsCustomPage.ets", line: 170, col: 11 });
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
                    Column.create();
                    Column.width('95%');
                    Column.layoutWeight(1);
                    Column.borderRadius(18);
                    Column.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Column.clip(true);
                }, Column);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // 预览卡片内直接绘制壁纸，供透明的 HomePage 内容透出。
                    Stack.create();
                    // 预览卡片内直接绘制壁纸，供透明的 HomePage 内容透出。
                    Stack.width('100%');
                    // 预览卡片内直接绘制壁纸，供透明的 HomePage 内容透出。
                    Stack.height('100%');
                }, Stack);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    if (this.settings.homeBgImage !== '') {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Image.create(this.homeImageUrl());
                                Image.width('100%');
                                Image.height('100%');
                                Image.objectFit(ImageFit.Cover);
                                Image.hitTestBehavior(HitTestMode.None);
                            }, Image);
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Column.create();
                                Column.width('100%');
                                Column.height('100%');
                                Column.backgroundColor(`#${this.homeBgOverlayAlpha()}000000`);
                                Column.hitTestBehavior(HitTestMode.None);
                            }, Column);
                            Column.pop();
                        });
                    }
                    else {
                        this.ifElseBranchUpdateFunction(1, () => {
                        });
                    }
                }, If);
                If.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    __Common__.create();
                    __Common__.width('100%');
                    __Common__.height('100%');
                }, __Common__);
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new HomePage(this, { onSearchTap: () => {
                                }, preview: true }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsCustomPage.ets", line: 186, col: 15 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    onSearchTap: () => {
                                    },
                                    preview: true
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                preview: true
                            });
                        }
                    }, { name: "HomePage" });
                }
                __Common__.pop();
                // 预览卡片内直接绘制壁纸，供透明的 HomePage 内容透出。
                Stack.pop();
                Column.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // 参数面板容器：对应原版 q.xml 的固定 136dp 容器 bj（SeekBar + 条目 RecyclerView
                    // 同属一块），z3() 只做 translationY 平移——收起滑到 136 处被带背景色的 TabBar
                    // 盖住（无淡出），展开从 160 滑回 0。收起态保持挂载，动画才不跳变。
                    Column.create();
                    // 参数面板容器：对应原版 q.xml 的固定 136dp 容器 bj（SeekBar + 条目 RecyclerView
                    // 同属一块），z3() 只做 translationY 平移——收起滑到 136 处被带背景色的 TabBar
                    // 盖住（无淡出），展开从 160 滑回 0。收起态保持挂载，动画才不跳变。
                    Column.width('100%');
                    // 参数面板容器：对应原版 q.xml 的固定 136dp 容器 bj（SeekBar + 条目 RecyclerView
                    // 同属一块），z3() 只做 translationY 平移——收起滑到 136 处被带背景色的 TabBar
                    // 盖住（无淡出），展开从 160 滑回 0。收起态保持挂载，动画才不跳变。
                    Column.translate({ y: this.panelShift });
                    // 参数面板容器：对应原版 q.xml 的固定 136dp 容器 bj（SeekBar + 条目 RecyclerView
                    // 同属一块），z3() 只做 translationY 平移——收起滑到 136 处被带背景色的 TabBar
                    // 盖住（无淡出），展开从 160 滑回 0。收起态保持挂载，动画才不跳变。
                    Column.visibility(this.panelVisible ? Visibility.Visible : Visibility.None);
                    // 参数面板容器：对应原版 q.xml 的固定 136dp 容器 bj（SeekBar + 条目 RecyclerView
                    // 同属一块），z3() 只做 translationY 平移——收起滑到 136 处被带背景色的 TabBar
                    // 盖住（无淡出），展开从 160 滑回 0。收起态保持挂载，动画才不跳变。
                    Column.onAreaChange((_old: Area, area: Area) => {
                        this.panelWidth = Number(area.width);
                    });
                }, Column);
                this.SliderRail.bind(this)();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    if (this.activeTab === TAB_BG && this.bgPalette) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.PaletteRow.bind(this)();
                        });
                    }
                    else {
                        this.ifElseBranchUpdateFunction(1, () => {
                            this.ParamStrip.bind(this)();
                        });
                    }
                }, If);
                If.pop();
                // 参数面板容器：对应原版 q.xml 的固定 136dp 容器 bj（SeekBar + 条目 RecyclerView
                // 同属一块），z3() 只做 translationY 平移——收起滑到 136 处被带背景色的 TabBar
                // 盖住（无淡出），展开从 160 滑回 0。收起态保持挂载，动画才不跳变。
                Column.pop();
                this.TabBar.bind(this)();
                Column.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    if (this.logoDialogShow) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.LogoTypeDialog.bind(this)();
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
                    if (this.confirmKind !== '') {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.ConfirmDialog.bind(this)();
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
                    if (this.textKind !== '') {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.TextInputDialog.bind(this)();
                        });
                    }
                    else {
                        this.ifElseBranchUpdateFunction(1, () => {
                        });
                    }
                }, If);
                If.pop();
                // 全屏弹窗必须显式层叠在主内容之上。NavDestination 只声明「子组件个数：多个」，
                // 并非 Stack 层叠语义；主内容 Column 已 height('100%') 占满，内联的全屏弹窗会被
                // 排到视口之外 → 点「Logo」参数项状态已变但弹窗看不见、点不到（即「点不动」）。
                // 与 OfflinePage 一致：外层 Stack 包裹，后入栈的弹窗覆盖主内容并优先接收点击。
                Stack.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SettingsCustomPage" });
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
            NavDestination.translate({ x: this.slideOffset });
            NavDestination.customTransition((operation: NavigationOperation, isEnter: boolean): Array<NavDestinationTransition> | undefined => {
                return buildNavSlide(operation, isEnter, (value: string): void => {
                    this.slideOffset = value;
                });
            });
            NavDestination.onReady((ctx: NavDestinationContext) => {
                this.navPathStack = ctx.pathStack;
                this.bindAppBar();
                // 搜索定位：section 选定分区（原版 settings_search_section）
                const param = typeof ctx.pathInfo.param === 'string' ? ctx.pathInfo.param : '';
                if (param !== '') {
                    try {
                        const obj = JSON.parse(param) as Record<string, string>;
                        const sections: Record<string, number> = { 'logo': 0, 'search': 1, 'bg': 2, 'fav': 3, 'adv': 4 };
                        if (obj.section !== undefined && sections[obj.section] !== undefined) {
                            this.animatePanel(sections[obj.section]);
                        }
                    }
                    catch (e) {
                    }
                }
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
    // ---------- 分类条目 ----------
    private logoParams(): CustomParam[] {
        const params: CustomParam[] = [];
        const logoType = new CustomParam('logo_type', { "id": 16777986, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777693, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, KIND_ACTION);
        params.push(logoType);
        // 原版 e9/u.java V2：宽度图标 x7.o.M1=e_（双向箭头，横向 PNG 本体）、
        // 高度 x7.o.f13745m0=a4（同一 e_ 经 <rotate 90°> 包裹 → 竖向）
        params.push(this.dimParam('logo_width', { "id": 16777982, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777517, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, HOME_DIM_MIN, HOME_DIM_MAX, 0));
        params.push(this.dimParam('logo_height', { "id": 16777982, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777602, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, HOME_DIM_MIN, HOME_DIM_MAX, 90));
        params.push(this.pctParam('logo_corner', { "id": 16777979, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777552, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }));
        if (this.settings.homeLogoType === 2) {
            const font = new CustomParam('logo_font', { "id": 16777983, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777690, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, KIND_SLIDER);
            font.min = HOME_LOGO_FONT_MIN;
            font.max = HOME_LOGO_FONT_MAX;
            font.unit = 'px';
            params.push(font);
            params.push(new CustomParam('logo_style', { "id": 16777984, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777600, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, KIND_ACTION));
        }
        return params;
    }
    // 原版 h9/b：d(min,max) + e(zeroValue,零值文案)。
    // 滑杆最左 = min，而 min 就是「自适应」哨兵值——原版 W2 里 `j() != k() ? j() : 0`
    // 表示滑杆停在 zeroValue 时存 0（自适应），否则存实际值。
    // Logo 宽高 min=10（e9/u.java:145-146），收藏宽高 min=24（e9/l.java:17-18）。
    // rotateDeg：原版高度条目 = 宽度图标的 <rotate 90°> 包裹（a4.xml），PNG 本体同字节
    private dimParam(id: string, icon: Resource, label: Resource, min: number, max: number, rotateDeg: number = 0): CustomParam {
        const param = new CustomParam(id, icon, label, KIND_SLIDER);
        param.min = min;
        param.max = max;
        param.unit = 'px';
        param.zeroLabel = { "id": 16777525, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        param.zeroValue = min;
        param.rotateDeg = rotateDeg;
        return param;
    }
    // 参数条目是纯描述对象（id/图标/标签/区间）：构造时不读 @Trace 设置值。
    // 原版 V2() 同样只构造 h9.a 描述（数值在 h9.b 上，拖动时由 onProgressChanged 逐帧
    // 更新条目对象而非重建列表）。条目数值一律经 displayValue/paramValue 按需读取，
    // 避免拖动某条滑杆时 currentParams() 因读取其它 @Trace 字段而整列重建 → Slider
    // 被销毁重建、accent 脱离手指。
    private pctParam(id: string, icon: Resource, label: Resource): CustomParam {
        const param = new CustomParam(id, icon, label, KIND_SLIDER);
        param.min = HOME_PCT_MIN;
        param.max = HOME_PCT_MAX;
        param.unit = '%';
        return param;
    }
    private searchParams(): CustomParam[] {
        const params: CustomParam[] = [];
        params.push(this.pctParam('pill_corner', { "id": 16777979, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777552, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }));
        // 原版 e9/v.java：不透明度图标 x7.o.f13768u=b3（实心圆角矩形，横向 PNG 本体）
        params.push(this.pctParam('pill_opacity', { "id": 16777988, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777629, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }));
        // 描边宽度 x7.o.f13779x1=du（三条渐粗横线）
        const stroke = new CustomParam('pill_stroke_w', { "id": 16777990, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777697, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, KIND_SLIDER);
        stroke.min = 0;
        stroke.max = HOME_STROKE_MAX;
        stroke.unit = 'px';
        params.push(stroke);
        // 描边不透明度 x7.o.f13776w1=dt（空心圆角矩形，横向）
        params.push(this.pctParam('pill_stroke_o', { "id": 16777987, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777696, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }));
        // 搜索框样式 x7.o.f13771v=b4（空心圆角矩形，横向）
        params.push(new CustomParam('pill_style', { "id": 16777987, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777672, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, KIND_ACTION));
        return params;
    }
    private bgParams(): CustomParam[] {
        const params: CustomParam[] = [];
        // 原版 e9/i.java:144：条目名「背景」，点击展开色板（k3()）；图标 x7.o.f13762s=a1
        // （=b4 空心圆角矩形经 <rotate 90°> → 竖向）
        const bgColor = new CustomParam('bg_color', { "id": 16777987, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777691, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, KIND_ACTION);
        bgColor.rotateDeg = 90;
        params.push(bgColor);
        // 原版 e9/i.java:145-147：仅图片背景时追加「主题色」（暗/亮二态）与「不透明度」(0-80)
        // 主题色图标 x7.o.A1=dy（铅笔）
        if (this.settings.homeBgImage !== '') {
            params.push(new CustomParam('theme_color', { "id": 16777991, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777703, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, KIND_ACTION));
            // 不透明度图标 x7.o.f13765t=a2（=b3 实心圆角矩形旋转 90° → 竖向）
            const bgOpacity = this.pctParam('bg_opacity', { "id": 16777988, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777629, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            bgOpacity.max = 80;
            bgOpacity.rotateDeg = 90;
            params.push(bgOpacity);
        }
        return params;
    }
    private favParams(): CustomParam[] {
        const params: CustomParam[] = [];
        // 原版 e9/l.java：宽度 x7.o.M1=e_、高度 x7.o.f13745m0=a4（e_ 旋转 90°）
        params.push(this.dimParam('fav_width', { "id": 16777982, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777517, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, HOME_FAV_DIM_MIN, HOME_FAV_DIM_MAX, 0));
        params.push(this.dimParam('fav_height', { "id": 16777982, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777602, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, HOME_FAV_DIM_MIN, HOME_FAV_DIM_MAX, 90));
        params.push(this.pctParam('fav_corner', { "id": 16777979, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777552, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }));
        params.push(new CustomParam('fav_icon_style', { "id": 16777981, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777590, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, KIND_ACTION));
        params.push(new CustomParam('fav_shadow', { "id": 16777980, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777587, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, KIND_ACTION));
        return params;
    }
    private advParams(): CustomParam[] {
        const params: CustomParam[] = [];
        // 原版 e9/y.java 图标：效果=b4（空心圆角矩形）、区域=br、CSS=ay(加号)、
        // 清除图标=bb（垃圾桶）、重置=d4（循环箭头）
        params.push(new CustomParam('adv_effect', { "id": 16777987, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777669, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, KIND_ACTION));
        params.push(new CustomParam('adv_area', { "id": 16777976, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777676, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, KIND_ACTION));
        params.push(new CustomParam('adv_css', { "id": 16777977, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777554, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, KIND_ACTION));
        params.push(new CustomParam('adv_clear', { "id": 16777978, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777586, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, KIND_ACTION));
        params.push(new CustomParam('adv_reset', { "id": 16777989, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777556, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, KIND_ACTION));
        return params;
    }
    // 原版 e9/i.java:207-216：进「背景」分类时按有无背景图二选一，
    //   有背景图（g9.c）→ 先显示参数条目 [背景=图片 / 主题色 / 不透明度]，点「背景」条目再切色板；
    //   无背景图        → 直接上色板（k3()）。
    // 原版是切换 RecyclerView 的 adapter，同一时刻只显示一个视图。
    private syncBgPalette(): void {
        if (this.activeTab === TAB_BG) {
            this.bgPalette = this.settings.homeBgImage === '';
        }
        else {
            this.bgPalette = false;
        }
    }
    // 原版 d9/q.java:448-480 z3()：200ms、插值器 z.b.a(0.2,0.2,0.8,0.8)（x8.h.b()）。
    // 收起 = translationY → 面板高度（136dp 固定容器，滑进 TabBar 底下）；
    // 展开 = 从 160dp 处滑回 0（q.xml 初始 translationY=160dp）。
    // 切换分类时内容直接换、面板不重演入场（原版 z3(id) 同样只补位）。
    private animatePanel(target: number): void {
        const ctx = this.getUIContext();
        // 高亮即时切换：原版点击监听里 check()/clearCheck() 同步执行，不等待 200ms 动画
        this.tabHighlight = target;
        if (target < 0) {
            // 收起：滑到面板高度处（TabBar 背景覆盖），结束后隐藏并落 activeTab=-1
            this.activeTab = this.panelTab;
            ctx.animateTo({ duration: PANEL_ANIM_MS, curve: PANEL_CURVE }, () => {
                this.panelShift = PANEL_BOX_HEIGHT;
            });
            setTimeout(() => {
                this.panelVisible = false;
                this.activeTab = -1;
                this.syncBgPalette();
            }, PANEL_ANIM_MS);
            return;
        }
        this.activeTab = target;
        this.panelTab = target;
        // 原版 X1 里进分类即决定 adapter（e9/i.java:207-216），切换分类同步决定
        this.syncBgPalette();
        if (!this.panelVisible) {
            // 展开：置于下方 160dp（q.xml 初始值）滑回 0
            this.panelVisible = true;
            this.panelShift = 160;
            ctx.animateTo({ duration: PANEL_ANIM_MS, curve: PANEL_CURVE }, () => {
                this.panelShift = 0;
            });
            return;
        }
        // 已展开时换分类：内容即时切换，无位移动画
        this.panelShift = 0;
    }
    private currentParams(): CustomParam[] {
        // 面板收起动画期间/收起态：参数区不渲染内容（对应原版 e9.k.V2 不被调用）
        if (this.activeTab < 0 || this.panelShift !== 0) {
            return [];
        }
        if (this.activeTab === 0) {
            return this.logoParams();
        }
        if (this.activeTab === 1) {
            return this.searchParams();
        }
        if (this.activeTab === 2) {
            // 原版背景分类切到色板时 adapter 已被换成色板，参数条目列表不存在
            return this.bgPalette ? [] : this.bgParams();
        }
        if (this.activeTab === 3) {
            return this.favParams();
        }
        return this.advParams();
    }
    // 数值文本：拖动中的条目读 dragValue（等价原版 h9.b.l() + notifyItemChanged 单条重绑），
    // 其余条目读设置值。拖动中 dragValue 只驱动这一条 Text 刷新，Slider 组件不受影响。
    private displayValue(param: CustomParam): ResourceStr {
        if (param.id === this.activeSlider && this.dragValue >= 0) {
            const zeroLabel = param.zeroValue >= 0 && this.dragValue === param.zeroValue;
            const unit = param.unit;
            return zeroLabel ? { "id": 16777525, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : `${this.dragValue}${unit}`;
        }
        return this.paramValue(param);
    }
    private paramValue(param: CustomParam): ResourceStr {
        switch (param.id) {
            case 'logo_type':
                return this.logoTypeResource(this.settings.homeLogoType);
            case 'logo_width':
                return this.settings.homeLogoWidth === 0 ? { "id": 16777525, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : `${this.settings.homeLogoWidth}px`;
            case 'logo_height':
                return this.settings.homeLogoHeight === 0 ? { "id": 16777525, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : `${this.settings.homeLogoHeight}px`;
            case 'logo_corner':
                return `${this.settings.homeLogoCorner}%`;
            case 'logo_font':
                return `${this.settings.homeLogoSize}px`;
            case 'logo_style':
                return LOGO_STYLES_R[this.settings.homeLogoStyle];
            case 'pill_corner':
                return `${this.settings.homePillCorner}%`;
            case 'pill_opacity':
                return `${this.settings.homePillOpacity}%`;
            case 'pill_stroke_w':
                return `${this.settings.homePillStrokeWidth}px`;
            case 'pill_stroke_o':
                return `${this.settings.homePillStrokeOpacity}%`;
            case 'pill_style':
                return PILL_STYLES_R[this.settings.homePillStyle];
            case 'bg_color':
                if (this.settings.homeBgImage !== '') {
                    return { "id": 16777653, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
                }
                return this.settings.homeBgColor === '' ? { "id": 16777559, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777537, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
            case 'theme_color':
                return this.settings.homeThemeColor === 'dark' ? { "id": 16777704, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777705, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
            case 'bg_opacity':
                return `${this.settings.homeBgOpacity}%`;
            case 'fav_width':
                return this.settings.homeFavWidth === 0 ? { "id": 16777525, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : `${this.settings.homeFavWidth}px`;
            case 'fav_height':
                return this.settings.homeFavHeight === 0 ? { "id": 16777525, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : `${this.settings.homeFavHeight}px`;
            case 'fav_corner':
                return `${this.settings.homeFavCorner}%`;
            case 'fav_icon_style':
                return FAV_ICON_STYLES_R[this.settings.homeFavIconStyle];
            case 'fav_shadow':
                return FAV_SHADOWS_R[this.settings.homeFavShadow];
            case 'adv_effect':
                return ADV_EFFECTS_R[this.settings.homeAdvEffect];
            case 'adv_area':
                return ADV_AREAS_R[this.settings.homeAdvArea];
            default:
                return '';
        }
    }
    private logoTypeResource(index: number): Resource {
        switch (index) {
            case 0: return { "id": 16777559, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
            case 1: return { "id": 16777653, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
            case 2: return { "id": 16777702, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
            case 3: return { "id": 16777605, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
            default: return { "id": 16777627, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        }
    }
    private sliderValueOf(param: CustomParam): number {
        switch (param.id) {
            // 原版 e9/u.java:145-146：`c(e() == 0 ? 10 : e())`——存 0 时滑杆停在 min（10），不是 72
            case 'logo_width':
                return this.settings.homeLogoWidth === 0 ? HOME_DIM_MIN : this.settings.homeLogoWidth;
            case 'logo_height':
                return this.settings.homeLogoHeight === 0 ? HOME_DIM_MIN : this.settings.homeLogoHeight;
            case 'logo_corner':
                return this.settings.homeLogoCorner;
            case 'logo_font':
                return this.settings.homeLogoSize;
            case 'pill_corner':
                return this.settings.homePillCorner;
            case 'pill_opacity':
                return this.settings.homePillOpacity;
            case 'pill_stroke_w':
                return this.settings.homePillStrokeWidth;
            case 'pill_stroke_o':
                return this.settings.homePillStrokeOpacity;
            case 'bg_opacity':
                return this.settings.homeBgOpacity;
            case 'fav_width':
                return this.settings.homeFavWidth === 0 ? 24 : this.settings.homeFavWidth;
            case 'fav_height':
                return this.settings.homeFavHeight === 0 ? 24 : this.settings.homeFavHeight;
            case 'fav_corner':
                return this.settings.homeFavCorner;
            default:
                return 0;
        }
    }
    // 拖动中实时生效（用户要求所有设置项实时生效）：applySlider 更新 dragValue 数值文本镜像，
    // applyLive 直接写 @Trace 设置字段——HomePage 预览/条目数值随拖动逐帧刷新。
    // 这些字段均不被 SliderRail/ParamStrip 的 ForEach 数据源（currentParams）读取，
    // Slider 组件不会因此重建、accent 轨道严格跟手；End/Click 时 commitSlider 持久化。
    private applySlider(param: CustomParam, value: number): void {
        const raw = Math.round(value);
        // 原版 onProgressChanged 的 bVar.l(progress + i())：条目数值对象随拖动逐帧更新，
        // f9/b 重绑时据此刷新数值文本。dragValue 即该逐帧镜像（@Local，只被 ParamStrip
        // 的 displayValue 读取），与 sliderPos（Slider 自己的值）分离。
        this.dragValue = raw;
    }
    // 拖动中的实时生效：只写内存 @Trace 字段（预览立即变化），不落盘——
    // 持久化统一延迟到松手（commitSlider），避免拖动全程每帧 preferences flush。
    private applyLive(param: CustomParam, value: number): void {
        const raw = Math.round(value);
        const v = (param.zeroValue >= 0 && raw === param.zeroValue) ? 0 : raw;
        switch (param.id) {
            case 'logo_width':
                this.settings.homeLogoWidth = v;
                break;
            case 'logo_height':
                this.settings.homeLogoHeight = v;
                break;
            case 'logo_corner':
                this.settings.homeLogoCorner = v;
                break;
            case 'logo_font':
                this.settings.homeLogoSize = v;
                break;
            case 'pill_corner':
                this.settings.homePillCorner = v;
                break;
            case 'pill_opacity':
                this.settings.homePillOpacity = v;
                break;
            case 'pill_stroke_w':
                this.settings.homePillStrokeWidth = v;
                break;
            case 'pill_stroke_o':
                this.settings.homePillStrokeOpacity = v;
                break;
            case 'bg_opacity':
                this.settings.homeBgOpacity = v;
                break;
            case 'fav_width':
                this.settings.homeFavWidth = v;
                break;
            case 'fav_height':
                this.settings.homeFavHeight = v;
                break;
            case 'fav_corner':
                this.settings.homeFavCorner = v;
                break;
            default:
                break;
        }
    }
    // 原版 W2（onStopTrackingTouch）：滑杆停到 zeroValue（=min）时写 0（「自适应」），
    // 其余写实际值；此处才持久化设置（拖动中内存值已由 applyLive 实时写入）。
    private commitSlider(param: CustomParam): void {
        if (this.dragValue < 0) {
            return;
        }
        const raw = this.dragValue;
        const v = (param.zeroValue >= 0 && raw === param.zeroValue) ? 0 : raw;
        switch (param.id) {
            case 'logo_width':
                this.settings.setHomeLogoWidth(v);
                break;
            case 'logo_height':
                this.settings.setHomeLogoHeight(v);
                break;
            case 'logo_corner':
                this.settings.setHomeLogoCorner(v);
                break;
            case 'logo_font':
                this.settings.setHomeLogoSize(v);
                break;
            case 'pill_corner':
                this.settings.setHomePillCorner(v);
                break;
            case 'pill_opacity':
                this.settings.setHomePillOpacity(v);
                break;
            case 'pill_stroke_w':
                this.settings.setHomePillStrokeWidth(v);
                break;
            case 'pill_stroke_o':
                this.settings.setHomePillStrokeOpacity(v);
                break;
            case 'bg_opacity':
                this.settings.setHomeBgOpacity(v);
                break;
            case 'fav_width':
                this.settings.setHomeFavWidth(v);
                break;
            case 'fav_height':
                this.settings.setHomeFavHeight(v);
                break;
            case 'fav_corner':
                this.settings.setHomeFavCorner(v);
                break;
            default:
                break;
        }
    }
    private onParamTap(param: CustomParam): void {
        if (param.kind === KIND_SLIDER) {
            if (this.activeSlider === param.id) {
                this.activeSlider = '';
                this.dragValue = -1;
                return;
            }
            this.activeSlider = param.id;
            this.sliderPos = this.sliderValueOf(param);
            // displayValue 从设置值切换到 dragValue 镜像：先置 -1 走 paramValue，
            // 首次 onChange 才接管（避免展开瞬间显示未初始化值）
            this.dragValue = -1;
            return;
        }
        this.activeSlider = '';
        this.dragValue = -1;
        switch (param.id) {
            case 'logo_type':
                this.logoDialogShow = true;
                break;
            case 'logo_style':
                this.settings.setHomeLogoStyle((this.settings.homeLogoStyle + 1) % HOME_LOGO_STYLES.length);
                break;
            case 'pill_style':
                this.settings.setHomePillStyle((this.settings.homePillStyle + 1) % HOME_PILL_STYLES.length);
                break;
            case 'bg_color':
                // 原版 e9/i.java:158-160 W2()：iB==1 → k3() 切到色板适配器（单向，无 toggle）。
                // 色板切回参数条目只有一条路径：选图成功（e3() 末尾 l3()）。
                this.bgPalette = true;
                break;
            case 'theme_color':
                this.settings.setHomeThemeColor(this.settings.homeThemeColor === 'light' ? 'dark' : 'light');
                break;
            case 'bg_image':
                this.pickImage(false);
                break;
            case 'fav_icon_style':
                this.settings.setHomeFavIconStyle((this.settings.homeFavIconStyle + 1) % HOME_FAV_ICON_STYLES.length);
                break;
            case 'fav_shadow':
                this.settings.setHomeFavShadow((this.settings.homeFavShadow + 1) % HOME_FAV_SHADOWS.length);
                break;
            case 'adv_effect':
                this.settings.setHomeAdvEffect((this.settings.homeAdvEffect + 1) % HOME_ADV_EFFECTS.length);
                break;
            case 'adv_area':
                this.settings.setHomeAdvArea((this.settings.homeAdvArea + 1) % HOME_ADV_AREAS.length);
                break;
            case 'adv_css':
                this.navPathStack.pushPathByName('homeCss', '', true);
                break;
            case 'adv_clear':
                this.confirmKind = 'clear';
                break;
            case 'adv_reset':
                this.confirmKind = 'reset';
                break;
            default:
                break;
        }
    }
    // ---------- 视图 ----------
    // 主题色导轨：选中数值条目后在条目上方展开，拖动实时更新预览（实时生效）。
    // Slider 值走本地双向镜像 sliderPos（构造参数非响应式），展开/切换时从设置同步。
    // 拖动中 onChange 走 applySlider（dragValue 数值文本镜像）+ applyLive（写 @Trace
    // 设置字段驱动 HomePage 预览），但两者都不回写参与 SliderRail/ParamStrip 渲染
    // 数据源（currentParams 的条目构造不读设置值）→ Slider 组件不被逐帧重建，
    // accent 进度条/滑块严格跟手。End/Click 时 commitSlider 持久化。
    SliderRail(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.activeSlider !== '') {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width('100%');
                        Column.padding({ top: 8, bottom: 2 });
                    }, Column);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        ForEach.create();
                        const forEachItemGenFunction = _item => {
                            const param = _item;
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                If.create();
                                if (param.id === this.activeSlider) {
                                    this.ifElseBranchUpdateFunction(0, () => {
                                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                                            Slider.create({ value: this.sliderPos, min: param.min, max: param.max, step: 1, style: SliderStyle.OutSet });
                                            Slider.width('96%');
                                            Slider.trackColor('#4A4E5C');
                                            Slider.selectedColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                            Slider.blockColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                            Slider.trackThickness(2);
                                            Slider.blockSize({ width: 14, height: 14 });
                                            Slider.onChange((value: number, mode: SliderChangeMode) => {
                                                if (mode === SliderChangeMode.End || mode === SliderChangeMode.Click) {
                                                    // 松手/点击：先落镜像再持久化（applyLive 已在拖动中实时写过内存值）
                                                    this.sliderPos = value;
                                                    this.applySlider(param, value);
                                                    this.commitSlider(param);
                                                }
                                                else {
                                                    // 拖动中：数值文本镜像 + 实时写设置字段（预览即时变化，不落盘）
                                                    this.applySlider(param, value);
                                                    this.applyLive(param, value);
                                                }
                                            });
                                        }, Slider);
                                    });
                                }
                                else {
                                    this.ifElseBranchUpdateFunction(1, () => {
                                    });
                                }
                            }, If);
                            If.pop();
                        };
                        this.forEachUpdateFunction(elmtId, this.currentParams(), forEachItemGenFunction, (param: CustomParam) => param.id, false, false);
                    }, ForEach);
                    ForEach.pop();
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
    ParamStrip(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create({ space: 4 });
            Row.width('100%');
            Row.padding({ left: 6, right: 6 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            ForEach.create();
            const forEachItemGenFunction = _item => {
                const param = _item;
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Column.create({ space: 5 });
                    Column.layoutWeight(1);
                    Column.padding({ top: 4, bottom: 4 });
                    Column.alignItems(HorizontalAlign.Center);
                    Column.onClick(() => {
                        this.onParamTap(param);
                    });
                }, Column);
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // 原版 f9/b.java:45：imageView.setColorFilter(选中 ? accent : 常规文字色)。
                            // 图标是带自身 RGB 的 PNG，Image.fillColor 只对 SVG 生效，PNG 会原样渲染成灰色，
                            // 必须用 colorFilter（UiaIcon 的等价 SRC_IN 着色）才是原版的深色。
                            // rotateDeg 等价原版 <rotate 90°> drawable 包裹（a1/a2/a4）
                            UiaIcon(this, {
                                icon: param.icon,
                                iconSize: 22,
                                iconColor: this.activeSlider === param.id ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                rotateDeg: param.rotateDeg
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsCustomPage.ets", line: 812, col: 11 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    icon: param.icon,
                                    iconSize: 22,
                                    iconColor: this.activeSlider === param.id ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    rotateDeg: param.rotateDeg
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                icon: param.icon,
                                iconSize: 22,
                                iconColor: this.activeSlider === param.id ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                rotateDeg: param.rotateDeg
                            });
                        }
                    }, { name: "UiaIcon" });
                }
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create(param.label);
                    Text.fontSize(11);
                    Text.fontColor(this.activeSlider === param.id ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(1);
                }, Text);
                Text.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // 原版 f9/b.java:49-55：名称行与数值行同用一套 colorStateList（常规=文字色、选中=accent），
                    // 数值行不是次要灰；选中条目图标同染 accent（f9/b.java:45）
                    Text.create(this.displayValue(param));
                    // 原版 f9/b.java:49-55：名称行与数值行同用一套 colorStateList（常规=文字色、选中=accent），
                    // 数值行不是次要灰；选中条目图标同染 accent（f9/b.java:45）
                    Text.fontSize(10);
                    // 原版 f9/b.java:49-55：名称行与数值行同用一套 colorStateList（常规=文字色、选中=accent），
                    // 数值行不是次要灰；选中条目图标同染 accent（f9/b.java:45）
                    Text.fontColor(this.activeSlider === param.id ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // 原版 f9/b.java:49-55：名称行与数值行同用一套 colorStateList（常规=文字色、选中=accent），
                    // 数值行不是次要灰；选中条目图标同染 accent（f9/b.java:45）
                    Text.maxLines(1);
                }, Text);
                // 原版 f9/b.java:49-55：名称行与数值行同用一套 colorStateList（常规=文字色、选中=accent），
                // 数值行不是次要灰；选中条目图标同染 accent（f9/b.java:45）
                Text.pop();
                Column.pop();
            };
            this.forEachUpdateFunction(elmtId, this.currentParams(), forEachItemGenFunction, (param: CustomParam) => param.id, false, false);
        }, ForEach);
        ForEach.pop();
        Row.pop();
    }
    // 原版背景色板（e9/i.java:219-246 i3() 的 24 项 + f9/a.java 绘制）
    //   项 0 = 默认（g9.b(0, R.string.Y2) → 点选写 -1 清空自设背景色）
    //   项 1 = 图片（g9.c → 跳相册选图）
    //   项 2..23 = 22 个色块（HOME_BG_COLORS，与原版 int 字面量逐一对应）
    // 布局：r.xml RecyclerView 固定 96dp、paddingBottom 12dp；每格宽 = round(容器宽/列数)，
    // 列数 = max(1, ceil(容器宽/56dp))（e9/i.java:284 + LinearLayoutPagerManager）。
    PaletteRow(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Scroll.create();
            Scroll.scrollable(ScrollDirection.Horizontal);
            Scroll.width('100%');
            Scroll.height(96);
            Scroll.padding({ bottom: 12 });
            Scroll.align(Alignment.Center);
        }, Scroll);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
        }, Row);
        // 项 0：默认
        this.PaletteCell.bind(this)('', PALETTE_DEFAULT);
        // 项 1：图片
        this.PaletteCell.bind(this)('', PALETTE_IMAGE);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            ForEach.create();
            const forEachItemGenFunction = _item => {
                const colorHex = _item;
                this.PaletteCell.bind(this)(colorHex, PALETTE_COLOR);
            };
            this.forEachUpdateFunction(elmtId, HOME_BG_COLORS, forEachItemGenFunction, (colorHex: string) => colorHex, false, false);
        }, ForEach);
        ForEach.pop();
        Row.pop();
        Scroll.pop();
    }
    // 原版 f9/a.java:83-98 r()（b6/f.java:176-184 的 e(context) 条目）：
    //   条目 = 48dp 见方的 ImageView，padding 6dp → 内容区 36dp；
    //   GradientDrawable 圆角恒 32dp（m() 的 y.h(32)），36dp 见方自然成圆。
    //   选中态不是描边：y.O 把 ImageView 背景换成 l(context, @color/a8=#40808080)
    //   → 48dp 实心圆，色块 36dp 压在上面露出一圈半透明灰环；未选中为 drawable/o 按压反馈。
    //   默认项 src = m(context, 0, attr/a9, 1)：透明填充 + attr/a9 1dp 描边。
    //   图片项 src = n(context)：透明底 attr/a9 2dp 描边 + 内缩的相册图标（attr/a9 着色）。
    // 选中态必须经 this 计算：@Builder 按值传参不刷新（官方 arkts-builder「按值传递参数」）
    PaletteCell(colorHex: string, kind: number, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create();
            Stack.width(this.paletteCellWidth());
            Stack.height('100%');
            Stack.alignContent(Alignment.Center);
            Stack.onClick(() => {
                if (kind === PALETTE_IMAGE) {
                    this.pickImage(false);
                    return;
                }
                // 原版 j3()：g9.b 点选 → F1("") 清图片路径、b0(color)（默认项写 -1 即「未设」），
                // 末尾 m3() 只刷新参数适配器的数据，RecyclerView 仍是色板适配器 → 留在色板。
                // 只有选图片成功后 e3() 的 l3() 才把 adapter 换回参数条目（见 pickImage）。
                this.settings.setHomeBgImage('');
                this.settings.setHomeBgColor(colorHex);
                this.bgPalette = true;
            });
        }, Stack);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 选中背景环（48dp，色块/圆环 36dp 压在上面露一圈）
            Column.create();
            // 选中背景环（48dp，色块/圆环 36dp 压在上面露一圈）
            Column.width(48);
            // 选中背景环（48dp，色块/圆环 36dp 压在上面露一圈）
            Column.height(48);
            // 选中背景环（48dp，色块/圆环 36dp 压在上面露一圈）
            Column.borderRadius(24);
            // 选中背景环（48dp，色块/圆环 36dp 压在上面露一圈）
            Column.backgroundColor(this.paletteCellSelected(colorHex, kind) ? { "id": 16777922, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
        }, Column);
        // 选中背景环（48dp，色块/圆环 36dp 压在上面露一圈）
        Column.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (kind === PALETTE_IMAGE) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // 原版 n()：LayerDrawable = 透明圆(attr/a9 描边 2dp) + 相册图标(attr/a9 着色)
                        Column.create();
                        // 原版 n()：LayerDrawable = 透明圆(attr/a9 描边 2dp) + 相册图标(attr/a9 着色)
                        Column.width(36);
                        // 原版 n()：LayerDrawable = 透明圆(attr/a9 描边 2dp) + 相册图标(attr/a9 着色)
                        Column.height(36);
                        // 原版 n()：LayerDrawable = 透明圆(attr/a9 描边 2dp) + 相册图标(attr/a9 着色)
                        Column.borderRadius(18);
                        // 原版 n()：LayerDrawable = 透明圆(attr/a9 描边 2dp) + 相册图标(attr/a9 着色)
                        Column.backgroundColor(Color.Transparent);
                        // 原版 n()：LayerDrawable = 透明圆(attr/a9 描边 2dp) + 相册图标(attr/a9 着色)
                        Column.border({ width: 2, color: { "id": 16777923, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
                    }, Column);
                    // 原版 n()：LayerDrawable = 透明圆(attr/a9 描边 2dp) + 相册图标(attr/a9 着色)
                    Column.pop();
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new UiaIcon(this, { icon: { "id": 16777985, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 16, iconColor: { "id": 16777923, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsCustomPage.ets", line: 894, col: 9 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        icon: { "id": 16777985, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                        iconSize: 16,
                                        iconColor: { "id": 16777923, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    icon: { "id": 16777985, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 16, iconColor: { "id": 16777923, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                });
                            }
                        }, { name: "UiaIcon" });
                    }
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // 色块本体（36dp）/ 默认项（透明底 + attr/a9 1dp 描边）
                        Column.create();
                        // 色块本体（36dp）/ 默认项（透明底 + attr/a9 1dp 描边）
                        Column.width(36);
                        // 色块本体（36dp）/ 默认项（透明底 + attr/a9 1dp 描边）
                        Column.height(36);
                        // 色块本体（36dp）/ 默认项（透明底 + attr/a9 1dp 描边）
                        Column.borderRadius(18);
                        // 色块本体（36dp）/ 默认项（透明底 + attr/a9 1dp 描边）
                        Column.backgroundColor(colorHex === '' ? Color.Transparent : colorHex);
                        // 色块本体（36dp）/ 默认项（透明底 + attr/a9 1dp 描边）
                        Column.border({
                            width: colorHex === '' ? 1 : 0,
                            color: { "id": 16777923, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                        });
                    }, Column);
                    // 色块本体（36dp）/ 默认项（透明底 + attr/a9 1dp 描边）
                    Column.pop();
                });
            }
        }, If);
        If.pop();
        Stack.pop();
    }
    private paletteCellSelected(colorHex: string, kind: number): boolean {
        if (kind === PALETTE_DEFAULT) {
            return this.paletteSelectedDefault();
        }
        if (kind === PALETTE_IMAGE) {
            return false;
        }
        return this.paletteSelectedColor(colorHex);
    }
    // 原版 LinearLayoutPagerManager.N2()：round(容器宽 / 列数)；
    // 列数由 e9/i.java:284 的 ceil(容器宽 / y.h(56dp)) 给出，下限 1。
    private paletteCellWidth(): number {
        const w = this.panelWidth > 0 ? this.panelWidth : 360;
        const cells = Math.max(1, Math.ceil(w / 56));
        return Math.round(w / cells);
    }
    private paletteSelectedDefault(): boolean {
        return this.settings.homeBgImage === '' && this.settings.homeBgColor === '';
    }
    private paletteSelectedColor(colorHex: string): boolean {
        return this.settings.homeBgImage === '' && this.settings.homeBgColor === colorHex;
    }
    TabBar(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ bottom: this.insets.bottom });
            Column.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.height(44);
            Row.padding({ bottom: 4 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            ForEach.create();
            const forEachItemGenFunction = (_item, index: number) => {
                const tab = _item;
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create(tab);
                    Text.fontSize(13);
                    Text.fontColor(this.tabHighlight === index ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.layoutWeight(1);
                    Text.textAlign(TextAlign.Center);
                    Text.height(40);
                    Text.onClick(() => {
                        // 原版 d9/q.java class a：点已选中的分类 = z3(-1) 面板下滑收起并 clearCheck；
                        // 点其它分类 z3(id) 面板从下方滑回并切换内容。activeTab=-1 表示收起态。
                        this.activeSlider = '';
                        this.dragValue = -1;
                        if (this.activeTab === index) {
                            this.animatePanel(-1);
                        }
                        else {
                            this.animatePanel(index);
                        }
                    });
                }, Text);
                Text.pop();
            };
            this.forEachUpdateFunction(elmtId, this.tabs, forEachItemGenFunction, (_tab: Resource, index: number) => index.toString(), true, true);
        }, ForEach);
        ForEach.pop();
        Row.pop();
        Column.pop();
    }
    // ---------- 弹窗 ----------
    // Logo 单选弹窗（视频 3s：默认/图片/文字/HTML 代码/无，左侧单选圆点）
    LogoTypeDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create({ alignContent: Alignment.Center });
            Stack.width('100%');
            Stack.height('100%');
            Stack.backgroundColor('rgba(0,0,0,0.4)');
            Stack.onClick(() => {
                this.logoDialogShow = false;
            });
        }, Stack);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width(this.dialogWidth());
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.padding({ top: 12, bottom: 12 });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777693, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
            Text.padding({ left: 16, right: 16, top: 8, bottom: 8 });
            Text.margin({ bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            ForEach.create();
            const forEachItemGenFunction = (_item, index: number) => {
                const _label = _item;
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Row.create({ space: 24 });
                    Row.width('100%');
                    Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
                    Row.onClick(() => {
                        this.settings.setHomeLogoType(index);
                        this.logoDialogShow = false;
                        if (index === 1) {
                            this.pickImage(true);
                        }
                        else if (index === 2) {
                            this.openTextInput('text');
                        }
                        else if (index === 3) {
                            this.openTextInput('html');
                        }
                    });
                }, Row);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Circle.create({ width: 16, height: 16 });
                    Circle.fill(this.settings.homeLogoType === index ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
                    Circle.stroke(this.settings.homeLogoType === index ? Color.Transparent : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Circle.strokeWidth(2);
                }, Circle);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create(LOGO_TYPES_R[index]);
                    Text.fontSize(14);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(1);
                    Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                    Text.layoutWeight(1);
                }, Text);
                Text.pop();
                Row.pop();
            };
            this.forEachUpdateFunction(elmtId, LOGO_TYPES_R, forEachItemGenFunction, (_label: Resource, index: number) => index.toString(), true, true);
        }, ForEach);
        ForEach.pop();
        Column.pop();
        Stack.pop();
    }
    // 文字 / HTML 代码输入弹窗（视频 8-10s）
    TextInputDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create({ alignContent: Alignment.Center });
            Stack.width('100%');
            Stack.height('100%');
            Stack.backgroundColor('rgba(0,0,0,0.4)');
            Stack.onClick(() => {
                this.textKind = '';
            });
        }, Stack);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 12 });
            Column.width(this.dialogWidth());
            Column.padding({ top: 12, bottom: 12 });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.textKind === 'html' ? { "id": 16777605, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777702, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
            Text.padding({ left: 16, right: 16, top: 8, bottom: 8 });
            Text.margin({ bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.padding({ left: 16, right: 16 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextArea.create({ text: this.textDraft });
            TextArea.fontSize(14);
            TextArea.height(this.textKind === 'html' ? 110 : 70);
            TextArea.backgroundColor(Color.Transparent);
            TextArea.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextArea.caretColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextArea.padding(0);
            TextArea.width('100%');
            TextArea.onChange((value: string) => {
                this.textDraft = value;
            });
        }, TextArea);
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 16, top: 12 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
            Blank.layoutWeight(1);
        }, Blank);
        Blank.pop();
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaDialogButton(this, { label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            this.textKind = '';
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsCustomPage.ets", line: 1073, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.textKind = '';
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "UiaDialogButton" });
        }
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaDialogButton(this, { label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            if (this.textKind === 'html') {
                                this.settings.setHomeLogoHtml(this.textDraft);
                                this.settings.setHomeLogoType(3);
                            }
                            else {
                                this.settings.setHomeLogoText(this.textDraft);
                                this.settings.setHomeLogoType(2);
                            }
                            this.textKind = '';
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsCustomPage.ets", line: 1076, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                if (this.textKind === 'html') {
                                    this.settings.setHomeLogoHtml(this.textDraft);
                                    this.settings.setHomeLogoType(3);
                                }
                                else {
                                    this.settings.setHomeLogoText(this.textDraft);
                                    this.settings.setHomeLogoType(2);
                                }
                                this.textKind = '';
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "UiaDialogButton" });
        }
        Row.pop();
        Column.pop();
        Stack.pop();
    }
    // 确认弹窗：清除网站图标缓存 / 重置为默认设置
    ConfirmDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create({ alignContent: Alignment.Center });
            Stack.width('100%');
            Stack.height('100%');
            Stack.backgroundColor('rgba(0,0,0,0.4)');
            Stack.onClick(() => {
                this.confirmKind = '';
            });
        }, Stack);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 12 });
            Column.width(this.dialogWidth());
            Column.padding({ top: 12, bottom: 12 });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.confirmKind === 'clear' ? { "id": 16777547, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777664, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
            Text.padding({ left: 16, right: 16, top: 8, bottom: 8 });
            Text.margin({ bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.confirmKind === 'clear' ? { "id": 16777548, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777563, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
            Text.padding({ left: 16, right: 16 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 16, top: 12 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
            Blank.layoutWeight(1);
        }, Blank);
        Blank.pop();
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaDialogButton(this, { label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            this.confirmKind = '';
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsCustomPage.ets", line: 1123, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.confirmKind = '';
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "UiaDialogButton" });
        }
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaDialogButton(this, { label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            if (this.confirmKind === 'clear') {
                                this.settings.bumpIconEpoch();
                                BrowserDb.getInstance().clearHomeFavIcons();
                                this.getUIContext().getPromptAction().showToast({ message: { "id": 16777326, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
                            }
                            else {
                                this.settings.resetHomeStyle();
                            }
                            this.confirmKind = '';
                            this.activeSlider = '';
                            this.bgPalette = false;
                            // 重置后回到默认分类并确保面板展开（原版 d9.t.q() 末尾触发整页刷新，
                            // 面板保持展开态、内容回到默认值）
                            this.panelVisible = true;
                            this.panelShift = 0;
                            this.panelTab = 0;
                            this.tabHighlight = 0;
                            this.activeTab = 0;
                            this.syncBgPalette();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsCustomPage.ets", line: 1126, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                if (this.confirmKind === 'clear') {
                                    this.settings.bumpIconEpoch();
                                    BrowserDb.getInstance().clearHomeFavIcons();
                                    this.getUIContext().getPromptAction().showToast({ message: { "id": 16777326, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
                                }
                                else {
                                    this.settings.resetHomeStyle();
                                }
                                this.confirmKind = '';
                                this.activeSlider = '';
                                this.bgPalette = false;
                                // 重置后回到默认分类并确保面板展开（原版 d9.t.q() 末尾触发整页刷新，
                                // 面板保持展开态、内容回到默认值）
                                this.panelVisible = true;
                                this.panelShift = 0;
                                this.panelTab = 0;
                                this.tabHighlight = 0;
                                this.activeTab = 0;
                                this.syncBgPalette();
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "UiaDialogButton" });
        }
        Row.pop();
        Column.pop();
        Stack.pop();
    }
    private openTextInput(kind: string): void {
        this.textDraft = kind === 'html' ? this.settings.homeLogoHtml : this.settings.homeLogoText;
        this.textKind = kind;
    }
    private pickImage(isLogo: boolean): void {
        const context = this.getUIContext().getHostContext();
        if (context === undefined) {
            return;
        }
        try {
            const photoPicker = new picker.PhotoViewPicker(context);
            photoPicker.select({
                MIMEType: picker.PhotoViewMIMETypes.IMAGE_TYPE,
                maxSelectNumber: 1
            }).then((result: picker.PhotoSelectResult) => {
                if (result.photoUris.length === 0) {
                    return;
                }
                // 将 Picker 临时 Uri 复制到私有目录，并保留源图格式，避免非 PNG 字节被误标成 PNG。
                const old = isLogo ? this.settings.homeLogoImage : this.settings.homeBgImage;
                const dir = `${context.filesDir}/home`;
                const uriPath = result.photoUris[0].split('?')[0];
                const uriName = uriPath.substring(uriPath.lastIndexOf('/') + 1);
                const dotIndex = uriName.lastIndexOf('.');
                const rawExtension = dotIndex >= 0 ? uriName.substring(dotIndex).toLowerCase() : '.img';
                const extension = ['.jpg', '.jpeg', '.png', '.webp', '.gif', '.bmp', '.heic', '.heif'].includes(rawExtension)
                    ? rawExtension : '.img';
                const dest = `${dir}/${isLogo ? 'logo' : 'bg'}_${Date.now()}${extension}`;
                try {
                    if (!fileIo.accessSync(dir)) {
                        fileIo.mkdirSync(dir, true);
                    }
                    const src = fileIo.openSync(result.photoUris[0], fileIo.OpenMode.READ_ONLY);
                    const dst = fileIo.openSync(dest, fileIo.OpenMode.WRITE_ONLY | fileIo.OpenMode.CREATE | fileIo.OpenMode.TRUNC);
                    fileIo.copyFileSync(src.fd, dst.fd);
                    fileIo.closeSync(dst);
                    fileIo.closeSync(src);
                }
                catch (error) {
                    console.error(`copy home image failed: ${(error as BusinessError).message}`);
                    return;
                }
                if (isLogo) {
                    // 原版 e9/u.java:48-50 选图片后宽80/高80/圆角100
                    this.settings.setHomeLogoImage(dest);
                    this.settings.setHomeLogoWidth(80);
                    this.settings.setHomeLogoHeight(80);
                    this.settings.setHomeLogoCorner(100);
                }
                else {
                    // 原版 e9/i.java:74-82：取图片左上角像素写入 b0()（界面主色取样），
                    // 清空自设背景色、写图片路径，随后 m3() 把列表换回参数条目。
                    this.settings.setHomeBgColor('');
                    this.settings.setHomeBgImage(dest);
                    this.bgPalette = false;
                }
                // 新路径已生效并驱动重渲染后再删旧文件（旧文件已不在组件树）
                if (old !== '' && old !== dest) {
                    try {
                        fileIo.unlinkSync(old);
                    }
                    catch (error) {
                        // 旧文件不存在/已清理：忽略
                    }
                }
            }).catch((error: BusinessError) => {
                console.error(`pick image failed: ${error.message}`);
            });
        }
        catch (error) {
            console.error('open photo picker failed');
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function SettingsCustomPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new SettingsCustomPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsCustomPage.ets", line: 1238, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "SettingsCustomPage" });
    }
}
class SettingsCustomPreview extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Navigation.create(new NavPathStack(), { moduleName: "entry", pagePath: "entry/src/main/ets/view/SettingsCustomPage", isUserCreateStack: false });
            Navigation.hideTitleBar(true);
            Navigation.mode(NavigationMode.Stack);
        }, Navigation);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new SettingsCustomPage(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsCustomPage.ets", line: 1247, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {};
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {});
                }
            }, { name: "SettingsCustomPage" });
        }
        Navigation.pop();
    }
    rerender() {
        this.updateDirtyElements();
    }
    static getEntryName(): string {
        return "SettingsCustomPreview";
    }
}
registerNamedRoute(() => new SettingsCustomPreview(undefined, {}), "", { bundleName: "cn.edu.whut.uia", moduleName: "entry", pagePath: "view/SettingsCustomPage", pageFullPath: "entry/src/main/ets/view/SettingsCustomPage", integratedHsp: "false", moduleType: "followWithHap" });
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("settingsCustom", wrapBuilder(SettingsCustomPageBuilder));
    }
})();
