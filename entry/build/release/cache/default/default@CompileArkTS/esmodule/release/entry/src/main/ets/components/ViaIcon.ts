if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import type common from "@ohos:app.ability.common";
import { SkinStore } from "@normalized:N&&&entry/src/main/ets/common/SkinStore&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
export class ViaIcon extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("icon", (params && "icon" in params) ? params.icon : undefined);
        this.initParam("iconSize", (params && "iconSize" in params) ? params.iconSize : 24);
        this.initParam("iconColor", (params && "iconColor" in params) ? params.iconColor : { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        this.initParam("iconName", (params && "iconName" in params) ? params.iconName : '');
        this.initParam("imageDraggable", (params && "imageDraggable" in params) ? params.imageDraggable : true);
        this.initParam("rotateDeg", (params && "rotateDeg" in params) ? params.rotateDeg : 0);
        this.settings = AppSettings.getInstance();
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("icon", (params && "icon" in params) ? params.icon : undefined);
        this.resetParam("iconSize", (params && "iconSize" in params) ? params.iconSize : 24);
        this.resetParam("iconColor", (params && "iconColor" in params) ? params.iconColor : { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        this.resetParam("iconName", (params && "iconName" in params) ? params.iconName : '');
        this.resetParam("imageDraggable", (params && "imageDraggable" in params) ? params.imageDraggable : true);
        this.resetParam("rotateDeg", (params && "rotateDeg" in params) ? params.rotateDeg : 0);
        this.settings = AppSettings.getInstance();
        this.resetComputed("tintMatrix");
    }
    @Param
    readonly icon: Resource;
    @Param
    readonly iconSize: number;
    @Param
    readonly iconColor: ResourceColor;
    // 原版 lb.b.a：皮肤图标名（如 ic_menu_night）。非空且当前皮肤目录存在 <name>.png
    // 时用皮肤位图替换默认资源（lb.a.b 96x96 BitmapDrawable），空串走默认资源
    @Param
    readonly iconName: string;
    // Grid 拖拽场景（如定制菜单宫格）内置的 Image 拖拽会抢走宿主 GridItem 的拖拽事件，
    // 需要在宫格内禁用（ faqs-arkui-1188），因此暴露开关，默认保持原行为
    @Param
    readonly imageDraggable: boolean;
    // 原版前进图标为 rotate 180° 的返回图标（drawable/a3.xml：<rotate drawable=@drawable/b2 ...>）
    @Param
    readonly rotateDeg: number;
    @Local
    private settings: AppSettings;
    // 等价原版 PorterDuff.SRC_IN 着色：图标本体是纯黑 alpha 蒙版 PNG（uia_ic_*/uia_menu_*），
    // RGB 整体替换为目标色、alpha 保留原图（与已验证可用的小组件卡片同口径 0~1 归一化）。
    // 旧写法把目标色塞进「alpha 系数列」（R' = r*A），r/g/b 又没归一化到 0~1，
    // 结果通道值被钳到 255 → 所有图标恒为白色，浅色底上直接看不见（真机实测）。
    // fillColor 仅对 SVG 图源生效（覆盖其内部填充色；对 PNG/位图无效）：
    // SVG（如 uia_ic_free_select）不吃 colorFilter 矩阵，必须靠 fillColor 同步染成 iconColor，
    // 否则 SVG 图标保持自身颜色、与 colorFilter 染色的 PNG 蒙版图标不同色。
    // 通过本组件的 @Local 状态依赖主题代数，确保 V2 能观察颜色资源变化。
    @Computed
    get tintMatrix(): number[] {
        const epoch: number = this.settings.colorEpoch;
        const c: number = this.resolveColor(epoch);
        const r: number = ((c >>> 16) & 0xFF) / 255;
        const g: number = ((c >>> 8) & 0xFF) / 255;
        const b: number = (c & 0xFF) / 255;
        return [0, 0, 0, 0, r,
            0, 0, 0, 0, g,
            0, 0, 0, 0, b,
            0, 0, 0, 1, 0];
    }
    // 原版 lb.a.a：当前皮肤下存在 <iconName>.png 则返回其路径（皮肤需重启生效，无需响应式）
    private skinPath(): string | null {
        if (this.iconName === '') {
            return null;
        }
        const context = getContext(this) as common.Context;
        return SkinStore.getInstance().skinIconPath(context, this.iconName);
    }
    // epoch 仅作响应式依赖锚点：夜间切换 colorEpoch 自增 → @Computed 重算 →
    // resolveColor 重新按当前 colorMode 解析资源色（数值本身不参与计算）
    private resolveColor(epoch: number): number {
        if (epoch < 0) {
            return 0xFFFFFFFF;
        }
        const colorValue: ResourceColor = this.iconColor;
        if (typeof colorValue === 'number') {
            return colorValue as number;
        }
        if (typeof colorValue === 'string') {
            return ViaIcon.parseHexColor(colorValue as string);
        }
        try {
            const res: Resource = colorValue as Resource;
            // 官方 FAQ faqs-arkui-354：getColorSync 传完整 Resource 对象不会按深浅色
            // 限定词目录解析（夜间永远拿到 base 浅色 → 深面板黑图标），传 res.id 才会
            return getContext(this).resourceManager.getColorSync(res.id);
        }
        catch (error) {
            return 0xFFFFFFFF;
        }
    }
    private static parseHexColor(hexStr: string): number {
        let hex: string = hexStr.startsWith('#') ? hexStr.substring(1) : hexStr;
        if (hex.length === 3) {
            const r3: number = parseInt(hex.substring(0, 1), 16) * 17;
            const g3: number = parseInt(hex.substring(1, 2), 16) * 17;
            const b3: number = parseInt(hex.substring(2, 3), 16) * 17;
            return (0xFF << 24) | (r3 << 16) | (g3 << 8) | b3;
        }
        if (hex.length === 6) {
            return (0xFF << 24) | parseInt(hex, 16);
        }
        if (hex.length === 8) {
            return parseInt(hex, 16);
        }
        return 0xFFFFFFFF;
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.skinPath() !== null) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // 皮肤位图（lb.a.b）：按原样渲染，同菜单 ImageView 主题着色
                        Image.create(`file://${this.skinPath()}`);
                        // 皮肤位图（lb.a.b）：按原样渲染，同菜单 ImageView 主题着色
                        Image.width(this.iconSize);
                        // 皮肤位图（lb.a.b）：按原样渲染，同菜单 ImageView 主题着色
                        Image.height(this.iconSize);
                        // 皮肤位图（lb.a.b）：按原样渲染，同菜单 ImageView 主题着色
                        Image.objectFit(ImageFit.Contain);
                        // 皮肤位图（lb.a.b）：按原样渲染，同菜单 ImageView 主题着色
                        Image.fillColor(this.iconColor);
                        // 皮肤位图（lb.a.b）：按原样渲染，同菜单 ImageView 主题着色
                        Image.colorFilter(this.tintMatrix);
                        // 皮肤位图（lb.a.b）：按原样渲染，同菜单 ImageView 主题着色
                        Image.rotate({ angle: this.rotateDeg });
                        // 皮肤位图（lb.a.b）：按原样渲染，同菜单 ImageView 主题着色
                        Image.draggable(this.imageDraggable);
                    }, Image);
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Image.create(this.icon);
                        Image.width(this.iconSize);
                        Image.height(this.iconSize);
                        Image.objectFit(ImageFit.Contain);
                        Image.fillColor(this.iconColor);
                        Image.colorFilter(this.tintMatrix);
                        Image.rotate({ angle: this.rotateDeg });
                        Image.draggable(this.imageDraggable);
                    }, Image);
                });
            }
        }, If);
        If.pop();
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("icon" in params) {
            this.updateParam("icon", params.icon);
        }
        if ("iconSize" in params) {
            this.updateParam("iconSize", params.iconSize);
        }
        if ("iconColor" in params) {
            this.updateParam("iconColor", params.iconColor);
        }
        if ("iconName" in params) {
            this.updateParam("iconName", params.iconName);
        }
        if ("imageDraggable" in params) {
            this.updateParam("imageDraggable", params.imageDraggable);
        }
        if ("rotateDeg" in params) {
            this.updateParam("rotateDeg", params.rotateDeg);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
