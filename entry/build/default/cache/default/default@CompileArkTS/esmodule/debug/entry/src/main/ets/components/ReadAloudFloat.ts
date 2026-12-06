if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import display from "@ohos:display";
import type { AnimatorOptions } from "@ohos:animator";
import type { AnimatorResult } from "@ohos:animator";
import { ACCELERATE_DECELERATE_CURVE } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
// 原版 mark/via/common/widget/k1：朗读悬浮控件
// 贴左边缘 accent 圆角胶囊 [0,18,18,0]，三图标 36dp，
// 垂直拖拽范围 [88dp, 父高-控件高-88dp]，
// 播放中左图标 3000ms 线性旋转、右图标（停止）隐藏
let lastFloatY: number = -1;
const DRAG_BOUND_VP: number = 88;
const WIDGET_HEIGHT_VP: number = 48;
// k1.setPlaying（k1.java:191-219）：
//   转为播放且 f9675n == null →
//     ObjectAnimator.ofFloat(iv, "rotation", iv.getRotation(), iv.getRotation() + 360.0f)
//     .setDuration(3000L) .setRepeatCount(-1) .setInterpolator(new LinearInterpolator()) .start()
//   转为停止 → 若 isStarted() 则 cancel()，并把 f9675n 置 null
// 即：线性、3000ms、无限循环、每次从当前角度再转 360°。
const SPIN_DURATION: number = 3000;
export class ReadAloudFloat extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("playing", (params && "playing" in params) ? params.playing : false);
        this.onAction = "onAction" in params ? params.onAction : (_action: number) => {
        };
        this.spinAngle = 0;
        this.posY = -1;
        this.screenH = 0;
        this.dragStartY = 0;
        this.spinAnimator = null;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("playing", (params && "playing" in params) ? params.playing : false);
        this.onAction = "onAction" in params ? params.onAction : (_action: number) => {
        };
        this.spinAngle = 0;
        this.posY = -1;
        this.resetMonitorsOnReuse();
    }
    @Param
    readonly playing: boolean;
    @Event
    onAction: (action: number) => void;
    @Local
    spinAngle: number;
    @Local
    posY: number;
    private screenH: number;
    private dragStartY: number;
    // 原版 k1.f9675n
    private spinAnimator: AnimatorResult | null;
    aboutToAppear(): void {
        // 原版 xb：初次显示 translationY = 父高/2；记录值跨实例保留（v5.b "y"）
        try {
            const d = display.getDefaultDisplaySync();
            this.screenH = d.height / (d.densityPixels > 0 ? d.densityPixels : 1);
        }
        catch (error) {
            this.screenH = 640;
        }
        if (lastFloatY >= 0) {
            this.posY = lastFloatY;
        }
        else {
            this.posY = this.screenH / 2;
        }
        this.syncSpin(this.playing);
    }
    aboutToDisappear(): void {
        // 原版控件销毁：动画随 View detach，这里显式取消
        this.stopSpin();
    }
    // 原版 k1.setPlaying(boolean)：状态变化时启停旋转动画
    @Monitor('playing')
    onPlayingChanged(): void {
        this.syncSpin(this.playing);
    }
    private syncSpin(playing: boolean): void {
        if (playing) {
            this.startSpin();
        }
        else {
            this.stopSpin();
        }
    }
    // 原版 setPlaying(true) 分支：f9675n == null 才新建
    private startSpin(): void {
        if (this.spinAnimator !== null) {
            return;
        }
        const from = this.spinAngle;
        const options: AnimatorOptions = {
            duration: SPIN_DURATION,
            easing: 'linear',
            delay: 0,
            fill: 'forwards',
            direction: 'normal',
            iterations: -1,
            begin: from,
            end: from + 360
        };
        const animator = this.getUIContext().createAnimator(options);
        this.spinAnimator = animator;
        animator.onFrame = (progress: number): void => {
            this.spinAngle = progress;
        };
        animator.play();
    }
    // 原版 setPlaying(false) 分支：isStarted() 则 cancel()，置 null
    private stopSpin(): void {
        if (this.spinAnimator === null) {
            return;
        }
        this.spinAnimator.cancel();
        this.spinAnimator = null;
    }
    private clampY(y: number): number {
        const max = this.screenH - WIDGET_HEIGHT_VP - DRAG_BOUND_VP;
        return Math.max(DRAG_BOUND_VP, Math.min(y, max));
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.backgroundColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Row.borderRadius({ topLeft: 0, topRight: 18, bottomRight: 18, bottomLeft: 0 });
            Row.position({ x: 0, y: this.clampY(this.posY) });
            globalThis.Gesture.create(GesturePriority.Low);
            // 原版 onInterceptTouchEvent/onTouchEvent：仅纵向拖动
            PanGesture.create({ fingers: 1, direction: PanDirection.Vertical });
            // 原版 onInterceptTouchEvent/onTouchEvent：仅纵向拖动
            PanGesture.onActionStart(() => {
                this.dragStartY = this.posY;
            });
            // 原版 onInterceptTouchEvent/onTouchEvent：仅纵向拖动
            PanGesture.onActionUpdate((event: GestureEvent) => {
                this.posY = this.clampY(this.dragStartY + event.offsetY);
                lastFloatY = this.posY;
            });
            // 原版 onInterceptTouchEvent/onTouchEvent：仅纵向拖动
            PanGesture.pop();
            globalThis.Gesture.pop();
            Row.transition(TransitionEffect.OPACITY.animation({ duration: 100, curve: ACCELERATE_DECELERATE_CURVE }));
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 原版 f9670e：面板入口（d1 图标，播放中 3000ms 线性旋转）
            Image.create({ "id": 16778070, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // 原版 f9670e：面板入口（d1 图标，播放中 3000ms 线性旋转）
            Image.width(36);
            // 原版 f9670e：面板入口（d1 图标，播放中 3000ms 线性旋转）
            Image.height(36);
            // 原版 f9670e：面板入口（d1 图标，播放中 3000ms 线性旋转）
            Image.margin({ top: 6, bottom: 6 });
            // 原版 f9670e：面板入口（d1 图标，播放中 3000ms 线性旋转）
            Image.objectFit(ImageFit.Contain);
            // 原版 f9670e：面板入口（d1 图标，播放中 3000ms 线性旋转）
            Image.rotate({ angle: this.playing ? this.spinAngle : 0 });
            // 原版 f9670e：面板入口（d1 图标，播放中 3000ms 线性旋转）
            Image.onClick(() => {
                this.onAction(4);
            });
        }, Image);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 原版 f9671j：播放/暂停（setPlaying 切 cu/cw；k1.java:214 描述 N3 暂停/O3 恢复）
            Image.create(this.playing ? { "id": 16778067, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16778068, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // 原版 f9671j：播放/暂停（setPlaying 切 cu/cw；k1.java:214 描述 N3 暂停/O3 恢复）
            Image.width(36);
            // 原版 f9671j：播放/暂停（setPlaying 切 cu/cw；k1.java:214 描述 N3 暂停/O3 恢复）
            Image.height(36);
            // 原版 f9671j：播放/暂停（setPlaying 切 cu/cw；k1.java:214 描述 N3 暂停/O3 恢复）
            Image.margin({ top: 7, bottom: 7 });
            // 原版 f9671j：播放/暂停（setPlaying 切 cu/cw；k1.java:214 描述 N3 暂停/O3 恢复）
            Image.objectFit(ImageFit.Contain);
            // 原版 f9671j：播放/暂停（setPlaying 切 cu/cw；k1.java:214 描述 N3 暂停/O3 恢复）
            Image.accessibilityText(this.playing ? { "id": 16777566, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777567, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // 原版 f9671j：播放/暂停（setPlaying 切 cu/cw；k1.java:214 描述 N3 暂停/O3 恢复）
            Image.onClick(() => {
                this.onAction(this.playing ? 2 : 1);
            });
        }, Image);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 原版 f9672k：停止（播放中隐藏，desc od=停止朗读）
            if (!this.playing) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Image.create({ "id": 16778071, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Image.width(36);
                        Image.height(36);
                        Image.margin({ top: 7, bottom: 7 });
                        Image.objectFit(ImageFit.Contain);
                        Image.onClick(() => {
                            this.onAction(3);
                        });
                    }, Image);
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        Row.pop();
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("playing" in params) {
            this.updateParam("playing", params.playing);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
