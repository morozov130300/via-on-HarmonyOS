if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import picker from "@ohos:file.picker";
import display from "@ohos:display";
import type { HomeFavRec } from '../common/Types';
import { BrowserDb } from "@normalized:N&&&entry/src/main/ets/common/Database&";
import { isUrlLike, normalizeUrl } from "@normalized:N&&&entry/src/main/ets/common/SearchEngines&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { HOME_ADV_AREAS } from "@normalized:N&&&entry/src/main/ets/common/HomeStyle&";
import { BEZIER_0202_CURVE } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
export class HomeFavEditor extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.onClose = "onClose" in params ? params.onClose : () => { };
        this.page = 0;
        this.favs = [];
        this.deletedIndex = -1;
        this.deletedTitle = '';
        this.deletedItem = null;
        this.newName = '';
        this.newUrl = '';
        this.newIcon = '';
        this.nameError = false;
        this.urlError = false;
        this.nameShake = 0;
        this.urlShake = 0;
        this.editingId = -1;
        this.db = BrowserDb.getInstance();
        this.settings = AppSettings.getInstance();
        this.screenW = 360;
        this.donePending = false;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.onClose = "onClose" in params ? params.onClose : () => { };
        this.page = 0;
        this.favs = [];
        this.deletedIndex = -1;
        this.deletedTitle = '';
        this.newName = '';
        this.newUrl = '';
        this.newIcon = '';
        this.nameError = false;
        this.urlError = false;
        this.nameShake = 0;
        this.urlShake = 0;
        this.editingId = -1;
    }
    @Event
    onClose: () => void;
    @Local
    page: number;
    @Local
    favs: HomeFavRec[];
    // 删除撤销状态（原版 qa.v0.j3 删除 + Snackbar 撤销）
    @Local
    deletedIndex: number;
    @Local
    deletedTitle: string;
    private deletedItem: HomeFavRec | null;
    // 新建表单状态
    @Local
    newName: string;
    @Local
    newUrl: string;
    @Local
    newIcon: string;
    @Local
    nameError: boolean;
    @Local
    urlError: boolean;
    // 原版 g6.y.X(view) 抖动：translationX 0→24dp→0，280ms，repeatCount=2、repeatMode=REVERSE、
    // 插值器 x8.h.b() = PathInterpolator(0.2,0.2,0.8,0.8)（g6/y.java 492-501 行）
    @Local
    nameShake: number;
    @Local
    urlShake: number;
    @Local
    editingId: number;
    private db: BrowserDb;
    private settings: AppSettings;
    private screenW: number;
    aboutToAppear(): void {
        try {
            const d = display.getDefaultDisplaySync();
            this.screenW = d.width / d.densityPixels;
        }
        catch (error) {
            console.error('get display failed');
        }
        this.reload();
    }
    private reload(): void {
        this.db.listHomeFavs().then((items: HomeFavRec[]) => {
            this.favs = items;
        });
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.height('100%');
            Column.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius({ topLeft: 16, topRight: 16 });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 顶部页签切换（原版 ViewPager2 + 双 tab 文案）
            Row.create();
            // 顶部页签切换（原版 ViewPager2 + 双 tab 文案）
            Row.width('100%');
            // 顶部页签切换（原版 ViewPager2 + 双 tab 文案）
            Row.justifyContent(FlexAlign.Center);
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777463, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(15);
            Text.fontWeight(FontWeight.Medium);
            Text.fontColor(this.page === 0 ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.padding(12);
            Text.onClick(() => {
                this.page = 0;
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777476, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(15);
            Text.fontWeight(FontWeight.Medium);
            Text.fontColor(this.page === 1 ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.padding(12);
            Text.onClick(() => {
                this.page = 1;
            });
        }, Text);
        Text.pop();
        // 顶部页签切换（原版 ViewPager2 + 双 tab 文案）
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.page === 0) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.ManagePage.bind(this)();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                    this.FormPage.bind(this)();
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 原版 qa.v0.j3：删除后 Snackbar「“标题”已删除」+ 撤销
            if (this.deletedIndex >= 0) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Row.create({ space: 12 });
                        Row.width('100%');
                        Row.padding({ left: 16, right: 8, top: 10, bottom: 10 });
                        Row.backgroundColor('#323232');
                    }, Row);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create({ "id": 16777429, "type": 10003, params: [this.deletedTitle], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.fontSize(14);
                        Text.fontColor(Color.White);
                        Text.maxLines(1);
                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                        Text.layoutWeight(1);
                    }, Text);
                    Text.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create({ "id": 16777848, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.fontSize(14);
                        Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.padding({ left: 12, right: 12, top: 8, bottom: 8 });
                        Text.onClick(() => {
                            this.undoDelete();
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
    // 原版 qa.v0：GridLayoutManager 拖拽排序（ForEach.onMove，API 26）
    ManagePage(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Scroll.create();
            Scroll.layoutWeight(1);
        }, Scroll);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Grid.create();
            Grid.columnsTemplate(this.gridColumnsTemplate());
            Grid.columnsGap(8);
            Grid.rowsGap(10);
            Grid.width('100%');
            Grid.padding(16);
        }, Grid);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            ForEach.create();
            ForEach.onMove((from: number, to: number) => {
                const moved = this.favs.splice(from, 1)[0];
                this.favs.splice(to, 0, moved);
                const ids: number[] = [];
                for (const item of this.favs) {
                    ids.push(item.id);
                }
                this.db.reorderHomeFavs(ids);
            });
            const forEachItemGenFunction = (_item, index: number) => {
                const item = _item;
                {
                    const itemCreation2 = (elmtId, isInitialRender) => {
                        GridItem.create(() => { }, false);
                    };
                    const observedDeepRender = () => {
                        this.observeComponentCreation2(itemCreation2, GridItem);
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            Column.create({ space: 4 });
                            Column.onClick(() => {
                                // 点击已存在项进入编辑
                                this.page = 1;
                                this.editingId = item.id;
                                this.newName = item.title;
                                this.newUrl = item.url;
                                this.newIcon = item.icon;
                            });
                            globalThis.Gesture.create(GesturePriority.Low);
                            LongPressGesture.create({ repeat: false, duration: 500 });
                            LongPressGesture.onAction(() => {
                                this.deleteFav(index);
                            });
                            LongPressGesture.pop();
                            globalThis.Gesture.pop();
                        }, Column);
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            Stack.create();
                        }, Stack);
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            If.create();
                            if (item.icon !== '') {
                                this.ifElseBranchUpdateFunction(0, () => {
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Image.create(item.icon);
                                        Image.width(44);
                                        Image.height(44);
                                        Image.borderRadius(10);
                                        Image.objectFit(ImageFit.Cover);
                                    }, Image);
                                });
                            }
                            else {
                                this.ifElseBranchUpdateFunction(1, () => {
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Text.create(item.title !== '' ? item.title.substring(0, 1) : '书');
                                        Text.fontSize(18);
                                        Text.fontColor(Color.White);
                                        Text.textAlign(TextAlign.Center);
                                        Text.width(44);
                                        Text.height(44);
                                        Text.borderRadius(10);
                                        Text.backgroundColor('#99666666');
                                    }, Text);
                                    Text.pop();
                                });
                            }
                        }, If);
                        If.pop();
                        Stack.pop();
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            Text.create(item.title);
                            Text.fontSize(12);
                            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            Text.maxLines(1);
                            Text.constraintSize({ maxWidth: 64 });
                            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                        }, Text);
                        Text.pop();
                        Column.pop();
                        GridItem.pop();
                    };
                    observedDeepRender();
                }
            };
            this.forEachUpdateFunction(elmtId, this.favs, forEachItemGenFunction, (item: HomeFavRec) => `${item.id}_${item.title}_${item.icon}`, true, false);
        }, ForEach);
        ForEach.pop();
        Grid.pop();
        Scroll.pop();
    }
    // 原版 qa.o 新建表单：名称/网址/图标预览（单击选图、长按清图标）/完成
    FormPage(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 12 });
            Column.width('100%');
            Column.height('100%');
            Column.padding(16);
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create({ space: 12 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create();
            Stack.onClick(() => {
                this.pickIcon();
            });
            globalThis.Gesture.create(GesturePriority.Low);
            LongPressGesture.create({ repeat: false, duration: 500 });
            LongPressGesture.onAction(() => {
                // 原版 qa.o：长按图标预览清除图标
                this.newIcon = '';
            });
            LongPressGesture.pop();
            globalThis.Gesture.pop();
        }, Stack);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.newIcon !== '') {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Image.create(this.newIcon);
                        Image.width(56);
                        Image.height(56);
                        Image.borderRadius(28);
                        Image.objectFit(ImageFit.Cover);
                    }, Image);
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create(this.newName !== '' ? this.newName.substring(0, 1) : '书');
                        Text.fontSize(24);
                        Text.fontColor(Color.White);
                        Text.textAlign(TextAlign.Center);
                        Text.width(56);
                        Text.height(56);
                        Text.borderRadius(28);
                        Text.backgroundColor('#99666666');
                    }, Text);
                    Text.pop();
                });
            }
        }, If);
        If.pop();
        Stack.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 8 });
            Column.layoutWeight(1);
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ text: this.newName, placeholder: { "id": 16777430, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            TextInput.height(40);
            TextInput.fontSize(14);
            TextInput.border({
                width: 1,
                color: this.nameError ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777892, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
            });
            TextInput.translate({ x: this.nameShake });
            TextInput.onChange((value: string) => {
                this.newName = value;
                this.nameError = false;
            });
        }, TextInput);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ text: this.newUrl, placeholder: { "id": 16777431, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            TextInput.height(40);
            TextInput.fontSize(14);
            TextInput.border({
                width: 1,
                color: this.urlError ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777892, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
            });
            TextInput.translate({ x: this.urlShake });
            TextInput.onChange((value: string) => {
                this.newUrl = value;
                this.urlError = false;
            });
        }, TextInput);
        Column.pop();
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
        }, Blank);
        Blank.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Button.createWithLabel({ "id": 16777377, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Button.width('100%');
            Button.height(40);
            Button.onClick(() => {
                // 原版 qa.o.o3：300ms 防抖 + 空值抖动校验
                if (this.donePending) {
                    return;
                }
                this.donePending = true;
                setTimeout(() => {
                    this.donePending = false;
                }, 300);
                this.save();
            });
            Button.margin({ bottom: 16 });
        }, Button);
        Button.pop();
        Column.pop();
    }
    private donePending: boolean;
    // 原版 qa.v0.l3：列数 = 满足屏宽的最大 n（上限 540/(item+18)，搜索区展示时再让 1 列）
    private gridColumns(): number {
        const unit = 44 + 18;
        const cap = Math.floor(540 / unit);
        const zO = HOME_ADV_AREAS[this.settings.homeAdvArea] === '展示' ? 1 : 0;
        let n = 0;
        for (let i = cap; i >= 0; i--) {
            if (this.screenW >= (i + zO) * unit) {
                n = i;
                break;
            }
        }
        return Math.max(1, n);
    }
    private gridColumnsTemplate(): string {
        let tpl = '';
        for (let i = 0; i < this.gridColumns(); i++) {
            tpl += '1fr ';
        }
        return tpl.trim();
    }
    // 原版 qa.v0.j3：长按删除列表项并弹出撤销提示
    private deleteFav(index: number): void {
        const item = this.favs[index];
        if (item === undefined) {
            return;
        }
        this.favs.splice(index, 1);
        this.deletedItem = item;
        this.deletedIndex = index;
        this.deletedTitle = item.title !== '' ? item.title : item.url;
        this.db.deleteHomeFav(item.id);
        setTimeout(() => {
            this.clearDeleted();
        }, 3000);
    }
    // 原版 qa.v0.V2：撤销恢复到原位置
    private undoDelete(): void {
        const item = this.deletedItem;
        const index = this.deletedIndex;
        if (item === null || index < 0) {
            return;
        }
        this.clearDeleted();
        this.favs.splice(Math.min(index, this.favs.length), 0, item);
        this.db.addHomeFav(item.title, item.url, item.icon, index).then(() => {
            this.reload();
        });
    }
    private clearDeleted(): void {
        this.deletedItem = null;
        this.deletedIndex = -1;
        this.deletedTitle = '';
    }
    // 空值校验失败置 error + 抖动（原版 qa.o：g6.y.X(输入框) + g6.n.i(输入框)）
    private save(): void {
        const name = this.newName.trim();
        const url = this.newUrl.trim();
        if (name === '') {
            this.nameError = true;
            this.shakeInput(true);
            return;
        }
        if (!isUrlLike(url)) {
            this.urlError = true;
            this.shakeInput(false);
            return;
        }
        const target = normalizeUrl(url);
        if (this.editingId >= 0) {
            this.db.updateHomeFav(this.editingId, name, target, this.newIcon).then(() => {
                this.resetForm();
                this.reload();
                this.page = 0;
            });
        }
        else {
            this.db.addHomeFav(name, target, this.newIcon, this.favs.length).then(() => {
                this.resetForm();
                this.reload();
                this.page = 0;
            });
        }
    }
    private resetForm(): void {
        this.editingId = -1;
        this.newName = '';
        this.newUrl = '';
        this.newIcon = '';
        this.nameError = false;
        this.urlError = false;
    }
    // 原版 g6.y.X(view)：ObjectAnimator.ofFloat(view, "translationX", 0f, 24dp, 0f)
    //   .setRepeatCount(2).setRepeatMode(1=REVERSE).setDuration(280L).setInterpolator(x8.h.b())
    // repeatCount=2 即共播放 3 次（初始 + 2 次重复），每次 280ms 内走 0→24→0 两个 140ms 关键帧；
    // 因 0→24→0 序列本身对称，REVERSE 反放后仍是 0→24→0，视觉上等价于「3 次完整的来回」，
    // 总时长 280×3 = 840ms。鸿蒙用 keyframeAnimateTo 的 iterations:3 直接承载，
    // 比手工展开 6 段更贴近原版 repeatCount 语义（也少写 4 个重复闭包）。
    private shakeInput(isName: boolean): void {
        const dx = 24;
        const kf: KeyframeState[] = [
            {
                duration: 140,
                curve: BEZIER_0202_CURVE,
                event: (): void => {
                    if (isName) {
                        this.nameShake = dx;
                    }
                    else {
                        this.urlShake = dx;
                    }
                }
            },
            {
                duration: 140,
                curve: BEZIER_0202_CURVE,
                event: (): void => {
                    if (isName) {
                        this.nameShake = 0;
                    }
                    else {
                        this.urlShake = 0;
                    }
                }
            }
        ];
        this.getUIContext().keyframeAnimateTo({ delay: 0, iterations: 3 }, kf);
    }
    // 原版 x5.e：相册选图，URI 直接作为图标（与 SettingsCustomPage 同款）
    private pickIcon(): void {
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
                if (result.photoUris.length > 0) {
                    this.newIcon = result.photoUris[0];
                }
            }).catch((error: BusinessError) => {
                console.error(`pick icon failed: ${error.message}`);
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
