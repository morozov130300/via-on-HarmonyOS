if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
interface ReadAloudPanel_Params {
    controller?: ReadAloudController;
    settings?: AppSettings;
    engine?: ReadAloudEngine;
    onClose?: () => void;
    onSpeedChanged?: (speed: number) => void;
    listScroller?: Scroller;
    taskId?: string | null;
    current?: number;
    pendingIndex?: number;
    autoScrollUntil?: number;
    stepTimer?: number;
    sentences?: string[];
    empty?: boolean;
    playing?: boolean;
    themeRefresh?: number;
    finished?: boolean;
    expanded?: boolean;
    sliderValue?: number;
    speedText?: string;
    panelW?: number;
    panelH?: number;
    listener?: ReadAloudListener;
    themeListener?: () => void;
}
import display from "@ohos:display";
import pasteboard from "@ohos:pasteboard";
import type common from "@ohos:app.ability.common";
import type Want from "@ohos:app.ability.Want";
import { ReadAloudController } from "@normalized:N&&&entry/src/main/ets/common/ReadAloud&";
import type { ReadAloudTask, ReadAloudListener } from "@normalized:N&&&entry/src/main/ets/common/ReadAloud&";
import { ReadAloudEngine } from "@normalized:N&&&entry/src/main/ets/common/Tts&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { dialogTransition } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
// 原版 j8/p 朗读面板：
// 弹窗 min(4/5屏宽,450)×min(4/5屏高,600)；列表 + 底部 48dp 控制条
// 布局来源 r/f/k.xml（已解码）：空态 22sp、控制条 6 控件、语速滑条 max13
function panelWidthVp(): number {
    try {
        const d = display.getDefaultDisplaySync();
        const density = d.densityPixels;
        if (density <= 0) {
            return 360;
        }
        return Math.min((d.width / density) * 4 / 5, 450);
    }
    catch (error) {
        return 360;
    }
}
function panelHeightVp(): number {
    try {
        const d = display.getDefaultDisplaySync();
        const density = d.densityPixels;
        if (density <= 0) {
            return 480;
        }
        return Math.min((d.height / density) * 4 / 5, 600);
    }
    catch (error) {
        return 480;
    }
}
export class ReadAloudPanel extends ViewPU {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda = undefined, extraInfo) {
        super(parent, __localStorage, elmtId, extraInfo);
        if (typeof paramsLambda === "function") {
            this.paramsGenerator_ = paramsLambda;
        }
        this.controller = ReadAloudController.getInstance();
        this.settings = AppSettings.getInstance();
        this.engine = ReadAloudEngine.getInstance();
        this.onClose = () => {
        };
        this.onSpeedChanged = () => {
        };
        this.listScroller = new Scroller();
        this.__taskId = new ObservedPropertyObjectPU(null
        // p.E0：当前句索引
        , this, "taskId");
        this.__current = new ObservedPropertySimplePU(-1
        // p.J0：倒退/快进暂挂索引
        , this, "current");
        this.pendingIndex = -1;
        this.autoScrollUntil = -1;
        this.stepTimer = -1;
        this.__sentences = new ObservedPropertyObjectPU([], this, "sentences");
        this.__empty = new ObservedPropertySimplePU(true, this, "empty");
        this.__playing = new ObservedPropertySimplePU(false, this, "playing");
        this.__themeRefresh = new ObservedPropertySimplePU(0, this, "themeRefresh");
        this.__finished = new ObservedPropertySimplePU(true, this, "finished");
        this.__expanded = new ObservedPropertySimplePU(false, this, "expanded");
        this.__sliderValue = new ObservedPropertySimplePU(3, this, "sliderValue");
        this.__speedText = new ObservedPropertySimplePU('1.00x', this, "speedText");
        this.panelW = 360;
        this.panelH = 480;
        this.listener = (task: ReadAloudTask) => {
            this.onTaskChanged(task);
        };
        this.themeListener = (): void => {
            this.themeRefresh++;
        };
        this.setInitiallyProvidedValue(params);
        this.finalizeConstruction();
    }
    setInitiallyProvidedValue(params: ReadAloudPanel_Params) {
        if (params.controller !== undefined) {
            this.controller = params.controller;
        }
        if (params.settings !== undefined) {
            this.settings = params.settings;
        }
        if (params.engine !== undefined) {
            this.engine = params.engine;
        }
        if (params.onClose !== undefined) {
            this.onClose = params.onClose;
        }
        if (params.onSpeedChanged !== undefined) {
            this.onSpeedChanged = params.onSpeedChanged;
        }
        if (params.listScroller !== undefined) {
            this.listScroller = params.listScroller;
        }
        if (params.taskId !== undefined) {
            this.taskId = params.taskId;
        }
        if (params.current !== undefined) {
            this.current = params.current;
        }
        if (params.pendingIndex !== undefined) {
            this.pendingIndex = params.pendingIndex;
        }
        if (params.autoScrollUntil !== undefined) {
            this.autoScrollUntil = params.autoScrollUntil;
        }
        if (params.stepTimer !== undefined) {
            this.stepTimer = params.stepTimer;
        }
        if (params.sentences !== undefined) {
            this.sentences = params.sentences;
        }
        if (params.empty !== undefined) {
            this.empty = params.empty;
        }
        if (params.playing !== undefined) {
            this.playing = params.playing;
        }
        if (params.themeRefresh !== undefined) {
            this.themeRefresh = params.themeRefresh;
        }
        if (params.finished !== undefined) {
            this.finished = params.finished;
        }
        if (params.expanded !== undefined) {
            this.expanded = params.expanded;
        }
        if (params.sliderValue !== undefined) {
            this.sliderValue = params.sliderValue;
        }
        if (params.speedText !== undefined) {
            this.speedText = params.speedText;
        }
        if (params.panelW !== undefined) {
            this.panelW = params.panelW;
        }
        if (params.panelH !== undefined) {
            this.panelH = params.panelH;
        }
        if (params.listener !== undefined) {
            this.listener = params.listener;
        }
        if (params.themeListener !== undefined) {
            this.themeListener = params.themeListener;
        }
    }
    updateStateVars(params: ReadAloudPanel_Params) {
    }
    purgeVariableDependenciesOnElmtId(rmElmtId) {
        this.__taskId.purgeDependencyOnElmtId(rmElmtId);
        this.__current.purgeDependencyOnElmtId(rmElmtId);
        this.__sentences.purgeDependencyOnElmtId(rmElmtId);
        this.__empty.purgeDependencyOnElmtId(rmElmtId);
        this.__playing.purgeDependencyOnElmtId(rmElmtId);
        this.__themeRefresh.purgeDependencyOnElmtId(rmElmtId);
        this.__finished.purgeDependencyOnElmtId(rmElmtId);
        this.__expanded.purgeDependencyOnElmtId(rmElmtId);
        this.__sliderValue.purgeDependencyOnElmtId(rmElmtId);
        this.__speedText.purgeDependencyOnElmtId(rmElmtId);
    }
    aboutToBeDeleted() {
        this.__taskId.aboutToBeDeleted();
        this.__current.aboutToBeDeleted();
        this.__sentences.aboutToBeDeleted();
        this.__empty.aboutToBeDeleted();
        this.__playing.aboutToBeDeleted();
        this.__themeRefresh.aboutToBeDeleted();
        this.__finished.aboutToBeDeleted();
        this.__expanded.aboutToBeDeleted();
        this.__sliderValue.aboutToBeDeleted();
        this.__speedText.aboutToBeDeleted();
        SubscriberManager.Get().delete(this.id__());
        this.aboutToBeDeletedInternal();
    }
    private controller: ReadAloudController;
    private settings: AppSettings;
    private engine: ReadAloudEngine;
    private onClose: () => void;
    private onSpeedChanged: (speed: number) => void;
    private listScroller: Scroller;
    // p.G0：当前任务 id
    private __taskId: ObservedPropertyObjectPU<string | null>;
    get taskId() {
        return this.__taskId.get();
    }
    set taskId(newValue: string | null) {
        this.__taskId.set(newValue);
    }
    // p.E0：当前句索引
    private __current: ObservedPropertySimplePU<number>;
    get current() {
        return this.__current.get();
    }
    set current(newValue: number) {
        this.__current.set(newValue);
    }
    // p.J0：倒退/快进暂挂索引
    private pendingIndex: number;
    // p.H0：自动滚动截止时间戳（-1 表示用户拖动后禁用）
    private autoScrollUntil: number;
    private stepTimer: number;
    private __sentences: ObservedPropertyObjectPU<string[]>;
    get sentences() {
        return this.__sentences.get();
    }
    set sentences(newValue: string[]) {
        this.__sentences.set(newValue);
    }
    private __empty: ObservedPropertySimplePU<boolean>;
    get empty() {
        return this.__empty.get();
    }
    set empty(newValue: boolean) {
        this.__empty.set(newValue);
    }
    private __playing: ObservedPropertySimplePU<boolean>;
    get playing() {
        return this.__playing.get();
    }
    set playing(newValue: boolean) {
        this.__playing.set(newValue);
    }
    private __themeRefresh: ObservedPropertySimplePU<number>;
    get themeRefresh() {
        return this.__themeRefresh.get();
    }
    set themeRefresh(newValue: number) {
        this.__themeRefresh.set(newValue);
    }
    private __finished: ObservedPropertySimplePU<boolean>;
    get finished() {
        return this.__finished.get();
    }
    set finished(newValue: boolean) {
        this.__finished.set(newValue);
    }
    private __expanded: ObservedPropertySimplePU<boolean>;
    get expanded() {
        return this.__expanded.get();
    }
    set expanded(newValue: boolean) {
        this.__expanded.set(newValue);
    }
    private __sliderValue: ObservedPropertySimplePU<number>;
    get sliderValue() {
        return this.__sliderValue.get();
    }
    set sliderValue(newValue: number) {
        this.__sliderValue.set(newValue);
    }
    private __speedText: ObservedPropertySimplePU<string>;
    get speedText() {
        return this.__speedText.get();
    }
    set speedText(newValue: string) {
        this.__speedText.set(newValue);
    }
    private panelW: number;
    private panelH: number;
    private listener: ReadAloudListener;
    private themeListener: () => void;
    aboutToAppear(): void {
        this.panelW = panelWidthVp();
        this.panelH = panelHeightVp();
        // 原版 X1：注册监听并初始化控制条
        this.controller.addListener(this.listener);
        this.settings.addNightListener(this.themeListener);
        // 朗读语速收敛 0.5x-2.0x：已存超界值显示 clamp 后的值
        const speed = Math.max(0.5, Math.min(2.0, this.settings.readAloudSpeed));
        this.sliderValue = Math.round((speed - 0.5) / 0.25);
        this.speedText = `${speed.toFixed(2)}x`;
        this.refresh();
    }
    aboutToDisappear(): void {
        if (this.stepTimer >= 0) {
            clearTimeout(this.stepTimer);
            this.stepTimer = -1;
        }
        this.controller.removeListener(this.listener);
        this.settings.removeNightListener(this.themeListener);
    }
    // 原版 p.c（j8.d 监听器）
    private onTaskChanged(task: ReadAloudTask): void {
        if (this.taskId !== null && this.taskId === task.getId() && this.pendingIndex < 0) {
            this.moveToIndex(task.getIndex(), true);
        }
        this.playing = !task.isFinished() && task.playing();
        this.finished = task.isFinished();
    }
    // 原版 D3()：读取首个任务初始化面板
    private refresh(): void {
        const tasks = this.controller.getTasks();
        if (tasks.length === 0) {
            this.empty = true;
            return;
        }
        const task = tasks[0];
        this.playing = !task.isFinished() && task.playing();
        this.finished = task.isFinished();
        this.taskId = task.getId();
        this.sentences = task.getSentences().slice();
        this.current = task.getIndex();
        this.empty = this.sentences.length === 0;
        if (!this.empty) {
            this.autoScrollUntil = Date.now() + 3000;
        }
    }
    // 原版 L3(int, boolean)：更新当前句并按需滚动
    private moveToIndex(index: number, smooth: boolean): void {
        if (index === this.current) {
            return;
        }
        this.current = index;
        if (this.autoScrollUntil < 0 || Date.now() > this.autoScrollUntil) {
            return;
        }
        if (index >= 0 && index < this.sentences.length) {
            this.listScroller.scrollToIndex(index, smooth);
        }
    }
    // 原版 G3(boolean)：播放/暂停（z10=true 来自设置入口，仅暂停）
    private togglePlay(pauseOnly: boolean): void {
        const id = this.taskId;
        if (id === null) {
            return;
        }
        const task = this.controller.findTask(id);
        if (task === null) {
            return;
        }
        if (task.playing()) {
            this.controller.commandPause(id);
        }
        else {
            if (pauseOnly) {
                return;
            }
            if (task.isFinished()) {
                task.setIndex(0);
            }
            this.controller.commandPlay(id);
        }
    }
    // 原版 K3(int)：跳到指定句播放
    private playAt(index: number): void {
        const id = this.taskId;
        if (id === null || id === '') {
            return;
        }
        this.controller.commandPlayAtIndex(id, index);
    }
    // 原版 J3()：倒退
    private rewind(): void {
        if (this.pendingIndex < 0) {
            this.pendingIndex = this.current;
        }
        this.pendingIndex = Math.max(0, this.pendingIndex - 1);
        this.moveToIndex(this.pendingIndex, true);
        this.scheduleApplyPending();
    }
    // 原版 I3()：快进
    private forward(): void {
        if (this.pendingIndex < 0) {
            this.pendingIndex = this.current;
        }
        this.pendingIndex = this.pendingIndex + 1;
        this.moveToIndex(this.pendingIndex, true);
        this.scheduleApplyPending();
    }
    private scheduleApplyPending(): void {
        if (this.stepTimer >= 0) {
            clearTimeout(this.stepTimer);
        }
        this.stepTimer = setTimeout(() => {
            this.stepTimer = -1;
            // 原版 H3()：应用暂挂索引
            if (this.pendingIndex < 0) {
                return;
            }
            this.autoScrollUntil = 0;
            const clamped = Math.max(0, Math.min(this.sentences.length - 1, this.pendingIndex));
            this.pendingIndex = -1;
            this.playAt(clamped);
        }, 300);
    }
    // 原版 n3()：暂停朗读（G3(true)）+ f1.e() 构造 com.android.settings.TTS_SETTINGS intent 跳系统 TTS 设置，
    // 失败 Snackbar「操作失败」（string zl）。鸿蒙端无文档化的 TTS 设置页 Want（docs 已核实），
    // 对应跳转系统设置应用（com.huawei.hmos.settings/MainAbility），拉起失败设备弹「操作失败」
    private openTtsSettings(): void {
        this.togglePlay(true);
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        if (context === undefined) {
            this.showOperationFailedToast();
            return;
        }
        const want: Want = {
            bundleName: 'com.huawei.hmos.settings',
            abilityName: 'com.huawei.hmos.settings.MainAbility'
        };
        context.startAbility(want).catch(() => {
            this.showOperationFailedToast();
        });
    }
    private showOperationFailedToast(): void {
        this.getUIContext().getPromptAction().showToast({
            message: { "id": 16777759, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            duration: 1500
        });
    }
    // 原版 l3()：展开/收起语速滑条
    private toggleSpeedBar(): void {
        this.expanded = !this.expanded;
    }
    private onSliderChange(value: number): void {
        const speed = 0.5 + value * 0.25;
        this.speedText = `${speed.toFixed(2)}x`;
    }
    // 原版 SeekBar.onStopTrackingTouch
    private onSliderDone(value: number): void {
        const speed = 0.5 + value * 0.25;
        this.settings.setReadAloudSpeed(speed);
        this.engine.setSpeed(speed);
        this.onSpeedChanged(speed);
        const id = this.taskId;
        if (id === null) {
            return;
        }
        const task = this.controller.findTask(id);
        if (task === null || !task.playing()) {
            return;
        }
        this.playAt(this.current);
    }
    private readAloudIconFilter(): number[] {
        const refresh: number = this.themeRefresh;
        const color: number = refresh < 0 ? 0xFFFFFFFF :
            getContext(this).resourceManager.getColorSync({ "id": 16777929, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }.id);
        const red: number = ((color >>> 16) & 0xFF) / 255;
        const green: number = ((color >>> 8) & 0xFF) / 255;
        const blue: number = (color & 0xFF) / 255;
        return [0, 0, 0, 0, red, 0, 0, 0, 0, green, 0, 0, 0, 0, blue, 0, 0, 0, 1, 0];
    }
    private copySentence(sentence: string): void {
        const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, sentence);
        pasteboard.getSystemPasteboard().setData(data);
        this.getUIContext().getPromptAction().showToast({
            message: { "id": 16777754, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            duration: 1500
        });
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 遮罩：点击面板外关闭（原版 k8.a 可取消弹窗）
            Column.create();
            // 遮罩：点击面板外关闭（原版 k8.a 可取消弹窗）
            Column.width('100%');
            // 遮罩：点击面板外关闭（原版 k8.a 可取消弹窗）
            Column.height('100%');
            // 遮罩：点击面板外关闭（原版 k8.a 可取消弹窗）
            Column.backgroundColor('#66000000');
            // 遮罩：点击面板外关闭（原版 k8.a 可取消弹窗）
            Column.onClick(() => {
                this.onClose();
            });
            // 遮罩：点击面板外关闭（原版 k8.a 可取消弹窗）
            Column.justifyContent(FlexAlign.Center);
            // 遮罩：点击面板外关闭（原版 k8.a 可取消弹窗）
            Column.alignItems(HorizontalAlign.Center);
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 弹窗卡片（原版 p.T1：min(4/5W,450)×min(4/5H,600)，dialog 底色）
            Column.create();
            // 弹窗卡片（原版 p.T1：min(4/5W,450)×min(4/5H,600)，dialog 底色）
            Column.width(this.panelW);
            // 弹窗卡片（原版 p.T1：min(4/5W,450)×min(4/5H,600)，dialog 底色）
            Column.height(this.panelH);
            // 弹窗卡片（原版 p.T1：min(4/5W,450)×min(4/5H,600)，dialog 底色）
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // 弹窗卡片（原版 p.T1：min(4/5W,450)×min(4/5H,600)，dialog 底色）
            Column.borderRadius(18);
            // 弹窗卡片（原版 p.T1：min(4/5W,450)×min(4/5H,600)，dialog 底色）
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            // 弹窗卡片（原版 p.T1：min(4/5W,450)×min(4/5H,600)，dialog 底色）
            Column.clip(true);
            // 弹窗卡片（原版 p.T1：min(4/5W,450)×min(4/5H,600)，dialog 底色）
            Column.transition(dialogTransition());
            // 弹窗卡片（原版 p.T1：min(4/5W,450)×min(4/5H,600)，dialog 底色）
            Column.onClick(() => {
            });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.empty) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // 原版布局 ey：空态 22sp 居中（ad #8a000000/#99ffffff）
                        Text.create({ "id": 16777755, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        // 原版布局 ey：空态 22sp 居中（ad #8a000000/#99ffffff）
                        Text.fontSize(22);
                        // 原版布局 ey：空态 22sp 居中（ad #8a000000/#99ffffff）
                        Text.fontColor({ "id": 16777890, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        // 原版布局 ey：空态 22sp 居中（ad #8a000000/#99ffffff）
                        Text.textAlign(TextAlign.Center);
                        // 原版布局 ey：空态 22sp 居中（ad #8a000000/#99ffffff）
                        Text.width('100%');
                        // 原版布局 ey：空态 22sp 居中（ad #8a000000/#99ffffff）
                        Text.layoutWeight(1);
                    }, Text);
                    // 原版布局 ey：空态 22sp 居中（ad #8a000000/#99ffffff）
                    Text.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // 原版布局 di(C0)：句子列表，上下 16dp padding（clipToPadding），底部 48dp 控制条
                        List.create({ scroller: this.listScroller });
                        // 原版布局 di(C0)：句子列表，上下 16dp padding（clipToPadding），底部 48dp 控制条
                        List.width('100%');
                        // 原版布局 di(C0)：句子列表，上下 16dp padding（clipToPadding），底部 48dp 控制条
                        List.layoutWeight(1);
                        // 原版布局 di(C0)：句子列表，上下 16dp padding（clipToPadding），底部 48dp 控制条
                        List.padding({ top: 16, bottom: 16 });
                        // 原版布局 di(C0)：句子列表，上下 16dp padding（clipToPadding），底部 48dp 控制条
                        List.clip(true);
                        // 原版布局 di(C0)：句子列表，上下 16dp padding（clipToPadding），底部 48dp 控制条
                        List.scrollBar(BarState.Off);
                        // 原版布局 di(C0)：句子列表，上下 16dp padding（clipToPadding），底部 48dp 控制条
                        List.edgeEffect(EdgeEffect.None);
                        // 原版布局 di(C0)：句子列表，上下 16dp padding（clipToPadding），底部 48dp 控制条
                        List.onScrollStart(() => {
                            // 原版 p.b：拖动 → H0=-1 禁用自动滚动
                            this.autoScrollUntil = -1;
                        });
                        // 原版布局 di(C0)：句子列表，上下 16dp padding（clipToPadding），底部 48dp 控制条
                        List.onScrollStop(() => {
                            this.autoScrollUntil = Date.now() + 3000;
                        });
                    }, List);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        ForEach.create();
                        const forEachItemGenFunction = (_item, index: number) => {
                            const sentence = _item;
                            {
                                const itemCreation = (elmtId, isInitialRender) => {
                                    ViewStackProcessor.StartGetAccessRecordingFor(elmtId);
                                    ListItem.create(deepRenderFunction, true);
                                    if (!isInitialRender) {
                                        ListItem.pop();
                                    }
                                    ViewStackProcessor.StopGetAccessRecording();
                                };
                                const itemCreation2 = (elmtId, isInitialRender) => {
                                    ListItem.create(deepRenderFunction, true);
                                };
                                const deepRenderFunction = (elmtId, isInitialRender) => {
                                    itemCreation(elmtId, isInitialRender);
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Text.create(sentence);
                                        Text.fontSize(16);
                                        Text.lineHeight(24);
                                        Text.fontColor(index === this.current ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                        Text.fontWeight(index === this.current ? FontWeight.Bold : FontWeight.Normal);
                                        Text.padding({ left: 16, right: 16, top: 8, bottom: 8 });
                                        Text.width('100%');
                                        Text.onClick(() => {
                                            // 原版 y5.g：点击句子 → K3(i10)
                                            this.playAt(index);
                                        });
                                        globalThis.Gesture.create(GesturePriority.Low);
                                        LongPressGesture.create();
                                        LongPressGesture.onAction(() => {
                                            // 原版 p.p3：长按复制 + 提示「已复制文本」
                                            this.copySentence(sentence);
                                        });
                                        LongPressGesture.pop();
                                        globalThis.Gesture.pop();
                                    }, Text);
                                    Text.pop();
                                    ListItem.pop();
                                };
                                this.observeComponentCreation2(itemCreation2, ListItem);
                                ListItem.pop();
                            }
                        };
                        this.forEachUpdateFunction(elmtId, this.sentences, forEachItemGenFunction, (sentence: string, index: number) => `${index}-${sentence.length}`, true, true);
                    }, ForEach);
                    ForEach.pop();
                    // 原版布局 di(C0)：句子列表，上下 16dp padding（clipToPadding），底部 48dp 控制条
                    List.pop();
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 原版布局 cv(o0)：底部 48dp 控制条
            if (!this.empty) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Row.create();
                        Row.width('100%');
                        Row.height(48);
                    }, Row);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        If.create();
                        if (!this.expanded) {
                            this.ifElseBranchUpdateFunction(0, () => {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    // ck(f13802f0)：设置（di 图标，13dp padding，a9 tint）
                                    Image.create({ "id": 16778069, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                    // ck(f13802f0)：设置（di 图标，13dp padding，a9 tint）
                                    Image.height(48);
                                    // ck(f13802f0)：设置（di 图标，13dp padding，a9 tint）
                                    Image.layoutWeight(1);
                                    // ck(f13802f0)：设置（di 图标，13dp padding，a9 tint）
                                    Image.padding(13);
                                    // ck(f13802f0)：设置（di 图标，13dp padding，a9 tint）
                                    Image.objectFit(ImageFit.Contain);
                                    // ck(f13802f0)：设置（di 图标，13dp padding，a9 tint）
                                    Image.colorFilter(this.readAloudIconFilter());
                                    // ck(f13802f0)：设置（di 图标，13dp padding，a9 tint）
                                    Image.onClick(() => {
                                        this.openTtsSettings();
                                    });
                                }, Image);
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    // cg(f13793c0)：倒退（cw 旋转 180°）
                                    Image.create({ "id": 16778068, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                    // cg(f13793c0)：倒退（cw 旋转 180°）
                                    Image.height(48);
                                    // cg(f13793c0)：倒退（cw 旋转 180°）
                                    Image.layoutWeight(1);
                                    // cg(f13793c0)：倒退（cw 旋转 180°）
                                    Image.padding(13);
                                    // cg(f13793c0)：倒退（cw 旋转 180°）
                                    Image.objectFit(ImageFit.Contain);
                                    // cg(f13793c0)：倒退（cw 旋转 180°）
                                    Image.colorFilter(this.readAloudIconFilter());
                                    // cg(f13793c0)：倒退（cw 旋转 180°）
                                    Image.rotate({ angle: 180 });
                                    // cg(f13793c0)：倒退（cw 旋转 180°）
                                    Image.onClick(() => {
                                        this.rewind();
                                    });
                                }, Image);
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    // cd(Z)：播放/暂停（j8/p.java:320 描述 N3 暂停/O3 恢复）
                                    Image.create(this.playing ? { "id": 16778067, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16778068, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                    // cd(Z)：播放/暂停（j8/p.java:320 描述 N3 暂停/O3 恢复）
                                    Image.height(48);
                                    // cd(Z)：播放/暂停（j8/p.java:320 描述 N3 暂停/O3 恢复）
                                    Image.layoutWeight(1);
                                    // cd(Z)：播放/暂停（j8/p.java:320 描述 N3 暂停/O3 恢复）
                                    Image.padding(13);
                                    // cd(Z)：播放/暂停（j8/p.java:320 描述 N3 暂停/O3 恢复）
                                    Image.objectFit(ImageFit.Contain);
                                    // cd(Z)：播放/暂停（j8/p.java:320 描述 N3 暂停/O3 恢复）
                                    Image.colorFilter(this.readAloudIconFilter());
                                    // cd(Z)：播放/暂停（j8/p.java:320 描述 N3 暂停/O3 恢复）
                                    Image.accessibilityText(this.playing ? { "id": 16777566, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777567, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                    // cd(Z)：播放/暂停（j8/p.java:320 描述 N3 暂停/O3 恢复）
                                    Image.onClick(() => {
                                        this.togglePlay(false);
                                    });
                                }, Image);
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    // c3(O)：快进
                                    Image.create({ "id": 16778066, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                    // c3(O)：快进
                                    Image.height(48);
                                    // c3(O)：快进
                                    Image.layoutWeight(1);
                                    // c3(O)：快进
                                    Image.padding(13);
                                    // c3(O)：快进
                                    Image.objectFit(ImageFit.Contain);
                                    // c3(O)：快进
                                    Image.colorFilter(this.readAloudIconFilter());
                                    // c3(O)：快进
                                    Image.onClick(() => {
                                        this.forward();
                                    });
                                }, Image);
                            });
                        }
                        else {
                            this.ifElseBranchUpdateFunction(1, () => {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    // dk(E0)：语速滑条（0.5x-2.0x，步长 0.25，索引 0-6）
                                    Slider.create({ value: this.sliderValue, min: 0, max: 6, step: 1, style: SliderStyle.OutSet });
                                    // dk(E0)：语速滑条（0.5x-2.0x，步长 0.25，索引 0-6）
                                    Slider.layoutWeight(4);
                                    // dk(E0)：语速滑条（0.5x-2.0x，步长 0.25，索引 0-6）
                                    Slider.height(48);
                                    // dk(E0)：语速滑条（0.5x-2.0x，步长 0.25，索引 0-6）
                                    Slider.onChange((value: number, mode: SliderChangeMode) => {
                                        if (mode === SliderChangeMode.Moving || mode === SliderChangeMode.Click) {
                                            this.sliderValue = value;
                                            this.onSliderChange(value);
                                        }
                                        if (mode === SliderChangeMode.End) {
                                            this.sliderValue = value;
                                            this.onSliderDone(value);
                                        }
                                    });
                                }, Slider);
                            });
                        }
                    }, If);
                    If.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // ff(C1)：语速标签（展开时加粗 accent）
                        Text.create(this.speedText);
                        // ff(C1)：语速标签（展开时加粗 accent）
                        Text.fontSize(14);
                        // ff(C1)：语速标签（展开时加粗 accent）
                        Text.textAlign(TextAlign.Center);
                        // ff(C1)：语速标签（展开时加粗 accent）
                        Text.fontColor(this.expanded ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777928, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        // ff(C1)：语速标签（展开时加粗 accent）
                        Text.fontWeight(this.expanded ? FontWeight.Bold : FontWeight.Normal);
                        // ff(C1)：语速标签（展开时加粗 accent）
                        Text.layoutWeight(1);
                        // ff(C1)：语速标签（展开时加粗 accent）
                        Text.height(48);
                        // ff(C1)：语速标签（展开时加粗 accent）
                        Text.onClick(() => {
                            this.toggleSpeedBar();
                        });
                    }, Text);
                    // ff(C1)：语速标签（展开时加粗 accent）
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
        // 弹窗卡片（原版 p.T1：min(4/5W,450)×min(4/5H,600)，dialog 底色）
        Column.pop();
        // 遮罩：点击面板外关闭（原版 k8.a 可取消弹窗）
        Column.pop();
    }
    rerender() {
        this.updateDirtyElements();
    }
    public __resetStateVarsOnReuse__Internal(params: Object): void {
    }
}
