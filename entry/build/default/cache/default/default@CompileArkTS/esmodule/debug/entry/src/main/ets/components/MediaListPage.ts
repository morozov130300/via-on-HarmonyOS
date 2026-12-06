if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { hostOf } from "@normalized:N&&&entry/src/main/ets/common/SearchEngines&";
import { DownloadCoordinator } from "@normalized:N&&&entry/src/main/ets/common/Downloads&";
import { TabStore } from "@normalized:N&&&entry/src/main/ets/common/TabStore&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import type common from "@ohos:app.ability.common";
import type Want from "@ohos:app.ability.Want";
import { SettingsHeader } from "@normalized:N&&&entry/src/main/ets/components/SettingsHeader&";
import { ViaIcon } from "@normalized:N&&&entry/src/main/ets/components/ViaIcon&";
export class MediaListPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("mediaUrls", (params && "mediaUrls" in params) ? params.mediaUrls : []);
        this.onClose = "onClose" in params ? params.onClose : () => {
        };
        this.playingUrl = '';
        this.settings = AppSettings.getInstance();
        this.videoController = new VideoController();
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("mediaUrls", (params && "mediaUrls" in params) ? params.mediaUrls : []);
        this.onClose = "onClose" in params ? params.onClose : () => {
        };
        this.playingUrl = '';
    }
    @Param
    readonly mediaUrls: string[];
    @Event
    onClose: () => void;
    @Local
    playingUrl: string;
    private settings: AppSettings;
    private videoController: VideoController;
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.height('100%');
            Column.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Column);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new SettingsHeader(this, {
                        headerTitle: '资源嗅探',
                        rightText: this.mediaUrls.length > 0 ? `${this.mediaUrls.length} 个` : '',
                        onBack: () => {
                            this.close();
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/MediaListPage.ets", line: 20, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            headerTitle: '资源嗅探',
                            rightText: this.mediaUrls.length > 0 ? `${this.mediaUrls.length} 个` : '',
                            onBack: () => {
                                this.close();
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        headerTitle: '资源嗅探',
                        rightText: this.mediaUrls.length > 0 ? `${this.mediaUrls.length} 个` : ''
                    });
                }
            }, { name: "SettingsHeader" });
        }
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.playingUrl !== '') {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Video.create({ src: this.playingUrl, controller: this.videoController });
                        Video.autoPlay(true);
                        Video.controls(true);
                        Video.width('100%');
                        Video.height(220);
                        Video.objectFit(ImageFit.Contain);
                        Video.backgroundColor(Color.Black);
                    }, Video);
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
            if (this.mediaUrls.length === 0) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create({ space: 10 });
                        Column.width('100%');
                        Column.layoutWeight(1);
                        Column.justifyContent(FlexAlign.Center);
                    }, Column);
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new ViaIcon(this, { icon: { "id": 16777993, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 40, iconColor: { "id": 16777895, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/MediaListPage.ets", line: 40, col: 11 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        icon: { "id": 16777993, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                        iconSize: 40,
                                        iconColor: { "id": 16777895, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    icon: { "id": 16777993, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 40, iconColor: { "id": 16777895, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                });
                            }
                        }, { name: "ViaIcon" });
                    }
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create('该网站不支持资源嗅探');
                        Text.fontSize(14);
                        Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    }, Text);
                    Text.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create('注：音乐或视频在播放时更容易被获取。资源嗅探不支持部分网站。');
                        Text.fontSize(12);
                        Text.fontColor({ "id": 16777895, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.textAlign(TextAlign.Center);
                        Text.padding({ left: 32, right: 32 });
                    }, Text);
                    Text.pop();
                    Column.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        List.create({ space: 1 });
                        List.width('100%');
                        List.layoutWeight(1);
                    }, List);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        ForEach.create();
                        const forEachItemGenFunction = _item => {
                            const url = _item;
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
                                        Row.create({ space: 12 });
                                        Row.width('100%');
                                        Row.padding({ left: 16, right: 12, top: 10, bottom: 10 });
                                        Row.alignItems(VerticalAlign.Center);
                                        Row.onClick(() => {
                                            this.play(url);
                                        });
                                    }, Row);
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Text.create(this.mediaType(url));
                                        Text.fontSize(11);
                                        Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                        Text.padding({ left: 8, right: 8, top: 3, bottom: 3 });
                                        Text.backgroundColor({ "id": 16777884, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                        Text.borderRadius(6);
                                    }, Text);
                                    Text.pop();
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Column.create({ space: 3 });
                                        Column.alignItems(HorizontalAlign.Start);
                                        Column.layoutWeight(1);
                                    }, Column);
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Text.create(this.mediaName(url));
                                        Text.fontSize(14);
                                        Text.fontColor(this.playingUrl === url ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                        Text.maxLines(1);
                                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                    }, Text);
                                    Text.pop();
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Text.create(hostOf(url));
                                        Text.fontSize(11);
                                        Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                        Text.maxLines(1);
                                    }, Text);
                                    Text.pop();
                                    Column.pop();
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        __Common__.create();
                                        __Common__.width(36);
                                        __Common__.height(36);
                                        __Common__.onClick(() => {
                                            this.download(url);
                                        });
                                    }, __Common__);
                                    {
                                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                                            if (isInitialRender) {
                                                let componentCall = new ViaIcon(this, { icon: { "id": 16777993, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 20, iconColor: { "id": 16777903, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/MediaListPage.ets", line: 78, col: 17 });
                                                ViewV2.create(componentCall);
                                                let paramsLambda = () => {
                                                    return {
                                                        icon: { "id": 16777993, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                        iconSize: 20,
                                                        iconColor: { "id": 16777903, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                                    };
                                                };
                                                componentCall.paramsGenerator_ = paramsLambda;
                                            }
                                            else {
                                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                                    icon: { "id": 16777993, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 20, iconColor: { "id": 16777903, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                                });
                                            }
                                        }, { name: "ViaIcon" });
                                    }
                                    __Common__.pop();
                                    Row.pop();
                                    ListItem.pop();
                                };
                                this.observeComponentCreation2(itemCreation2, ListItem);
                                ListItem.pop();
                            }
                        };
                        this.forEachUpdateFunction(elmtId, this.mediaUrls, forEachItemGenFunction, (url: string) => url, false, false);
                    }, ForEach);
                    ForEach.pop();
                    List.pop();
                });
            }
        }, If);
        If.pop();
        Column.pop();
    }
    private play(url: string): void {
        // 原版 c8/k6.U7（k6.java:5952-5968）+ w9/k.w0()：videoplayer 为空/null → 系统 Intent
        // （z8.f1.j，分发器自选应用）；非空 → intentH.setPackage(值) 直投指定播放器，直投失败
        // 回退系统 Intent。鸿蒙无法按包名直投，故非空一律走系统 want 分发（等价原版「直投
        // 失败回退」分支）。注意：原版没有「站内播放」选项——站内播放是本工程扩展（用户拍板
        // 保留），仅当 videoPlayer 为工程自造值 'builtin' 时走站内；'share' 与外部包名值均走外部。
        if (this.settings.videoPlayer === 'builtin') {
            // 站内播放（本工程扩展，见上注释）
        }
        else {
            this.playExternal(url);
            return;
        }
        if (this.playingUrl === url) {
            return;
        }
        try {
            this.videoController.stop();
        }
        catch (error) {
            console.error('stop previous media failed');
        }
        this.playingUrl = url;
    }
    private playExternal(url: string): void {
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        const mime = this.mediaType(url) === '音频' ? 'audio/*' : 'video/*';
        const want: Want = {
            action: 'ohos.want.action.viewData',
            uri: url,
            type: mime
        };
        context.startAbility(want).catch(() => {
            this.getUIContext().getPromptAction().showToast({ message: '没有可用的外置播放器', duration: 1500 });
        });
    }
    private close(): void {
        try {
            this.videoController.stop();
        }
        catch (error) {
            console.error('stop media failed');
        }
        this.playingUrl = '';
        this.onClose();
    }
    private download(url: string): void {
        // 原版媒体下载与链接下载同走确认弹层（mark/via/download/m.java）；
        // 带 Referer 与页面 UA 保证登录态/防盗链资源可下载（与其他下载调用点一致）
        let referer = '';
        let pageUa = '';
        try {
            const current = TabStore.getInstance().current();
            referer = current.url;
            pageUa = current.controller.getUserAgent();
        }
        catch (error) {
        }
        DownloadCoordinator.getInstance().requestUrlDownload(url, referer, pageUa);
    }
    private mediaName(url: string): string {
        const queryIndex = url.indexOf('?');
        const clean = queryIndex >= 0 ? url.substring(0, queryIndex) : url;
        const slashIndex = clean.lastIndexOf('/');
        const name = slashIndex >= 0 ? clean.substring(slashIndex + 1) : clean;
        return name !== '' ? name : hostOf(url);
    }
    private mediaType(url: string): string {
        const queryIndex = url.indexOf('?');
        const path = (queryIndex >= 0 ? url.substring(0, queryIndex) : url).toLowerCase();
        if (path.endsWith('.m3u8') || path.endsWith('.mpd')) {
            return '直播';
        }
        if (path.endsWith('.mp3') || path.endsWith('.m4a') || path.endsWith('.aac') || path.endsWith('.ogg')) {
            return '音频';
        }
        return '视频';
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("mediaUrls" in params) {
            this.updateParam("mediaUrls", params.mediaUrls);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
