if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { TOAST_SHORT, TOAST_MEDIUM } from "@normalized:N&&&entry/src/main/ets/common/ToastDuration&";
import { showViaConfirm } from "@normalized:N&&&entry/src/main/ets/components/ViaConfirmDialog&";
import type { BusinessError } from "@ohos:base";
import type common from "@ohos:app.ability.common";
import { BrowserDb } from "@normalized:N&&&entry/src/main/ets/common/Database&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { dialogTransition } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
import { WebDavClient } from "@normalized:N&&&entry/src/main/ets/common/WebDav&";
import { SettingNavRow } from "@normalized:N&&&entry/src/main/ets/components/SettingRows&";
import { consumeSearchTarget, SearchTargetHost } from "@normalized:N&&&entry/src/main/ets/common/SettingsSearchLocator&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { computeDialogWidthVp } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogCard&";
import { UiaDialogButton } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogButton&";
const CLOUD_SPACE_LINK: string = 'hicloud://cloudDrive/getInfo?path=MainActivity';
export class SyncPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.db = BrowserDb.getInstance();
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.syncing = false;
        this.mode = 'cloud';
        this.working = false;
        this.scroller = new Scroller();
        this.hlX = 0;
        this.hlY = 0;
        this.hlW = 0;
        this.hlH = 0;
        this.hlAlpha = 0;
        this.fieldDraft = '';
        this.fieldDialogId = -1;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
        this.syncing = false;
        this.mode = 'cloud';
        this.working = false;
        this.hlX = 0;
        this.hlY = 0;
        this.hlW = 0;
        this.hlH = 0;
        this.hlAlpha = 0;
        this.fieldDraft = '';
    }
    private db: BrowserDb;
    private settings: AppSettings;
    private navPathStack: NavPathStack;
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    @Local
    syncing: boolean;
    @Local
    mode: string;
    @Local
    working: boolean;
    aboutToAppear(): void {
        this.mode = this.settings.syncMode;
    }
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777827, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            rightText: this.mode === 'cloud' ? 'WebDAV' : { "id": 16777682, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onBack: () => {
                this.navPathStack.pop();
            },
            onRight: () => {
                this.switchMode();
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SyncPage.ets", line: 107, col: 9 });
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
                }, Scroll);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Column.create();
                    Column.width('100%');
                }, Column);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    if (this.mode === 'cloud') {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.CloudPanel.bind(this)();
                        });
                    }
                    else {
                        this.ifElseBranchUpdateFunction(1, () => {
                            this.WebDavPanel.bind(this)();
                        });
                    }
                }, If);
                If.pop();
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SyncPage" });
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
                this.bindAppBar();
                // 搜索定位：syncMode 0=云同步 1=WebDAV（原版 settings_search_sync_mode）
                const param = typeof ctx.pathInfo.param === 'string' ? ctx.pathInfo.param : '';
                if (param !== '') {
                    try {
                        const obj = JSON.parse(param) as Record<string, string>;
                        if (obj.syncMode !== undefined) {
                            this.mode = Number(obj.syncMode) === 0 ? 'cloud' : 'webdav';
                        }
                    }
                    catch (e) {
                    }
                }
                this.consumeTarget(param);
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
    CloudPanel(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create('书签、历史与设置将通过华为云空间在登录同一华为账号的设备间自动同步。');
            Text.fontSize(13);
            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
            Text.padding({ left: 16, right: 16, top: 12, bottom: 12 });
        }, Text);
        Text.pop();
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new SettingNavRow(this, { rowLabel: '跳转到华为云空间', searchId: 'mark_via_settings_AccountFragment_4', rowValue: '在系统云空间中管理同步数据', onTapRow: () => {
                            this.openCloudSpace();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SyncPage.ets", line: 202, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            rowLabel: '跳转到华为云空间',
                            searchId: 'mark_via_settings_AccountFragment_4',
                            rowValue: '在系统云空间中管理同步数据',
                            onTapRow: () => {
                                this.openCloudSpace();
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        rowLabel: '跳转到华为云空间', searchId: 'mark_via_settings_AccountFragment_4', rowValue: '在系统云空间中管理同步数据'
                    });
                }
            }, { name: "SettingNavRow" });
        }
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new SettingNavRow(this, { rowLabel: '立即备份', rowValue: this.syncing ? '正在同步…' : '手动同步书签、历史与设置', searchId: 'mark_via_settings_AccountFragment_5', onTapRow: () => {
                            this.syncNow();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SyncPage.ets", line: 205, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            rowLabel: '立即备份',
                            rowValue: this.syncing ? '正在同步…' : '手动同步书签、历史与设置',
                            searchId: 'mark_via_settings_AccountFragment_5',
                            onTapRow: () => {
                                this.syncNow();
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        rowLabel: '立即备份', rowValue: this.syncing ? '正在同步…' : '手动同步书签、历史与设置', searchId: 'mark_via_settings_AccountFragment_5'
                    });
                }
            }, { name: "SettingNavRow" });
        }
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create('说明');
            Text.fontSize(13);
            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
            Text.padding({ left: 16, top: 16, bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create('· 需 HarmonyOS 6.1 及以上版本，并在"设置-云空间"中开启本应用的同步开关\n· 设置冲突时以较新的修改为准\n· 密码由系统密码保险箱保护，不参与同步');
            Text.fontSize(13);
            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
            Text.padding({ left: 16, right: 16 });
            Text.lineHeight(22);
        }, Text);
        Text.pop();
        Column.pop();
        Column.pop();
    }
    WebDavPanel(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
        }, Column);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new SettingNavRow(this, { rowLabel: '服务器地址', searchId: 'mark_via_syncing_SyncingFragment_2', rowValue: this.settings.webdavUrl === '' ? '未设置' : this.settings.webdavUrl, onTapRow: () => {
                            this.editField('webdav_url');
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SyncPage.ets", line: 230, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            rowLabel: '服务器地址',
                            searchId: 'mark_via_syncing_SyncingFragment_2',
                            rowValue: this.settings.webdavUrl === '' ? '未设置' : this.settings.webdavUrl,
                            onTapRow: () => {
                                this.editField('webdav_url');
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        rowLabel: '服务器地址', searchId: 'mark_via_syncing_SyncingFragment_2', rowValue: this.settings.webdavUrl === '' ? '未设置' : this.settings.webdavUrl
                    });
                }
            }, { name: "SettingNavRow" });
        }
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new SettingNavRow(this, { rowLabel: '账号', searchId: 'mark_via_syncing_SyncingFragment_3', rowValue: this.settings.webdavUser === '' ? '未设置' : this.settings.webdavUser, onTapRow: () => {
                            this.editField('webdav_user');
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SyncPage.ets", line: 233, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            rowLabel: '账号',
                            searchId: 'mark_via_syncing_SyncingFragment_3',
                            rowValue: this.settings.webdavUser === '' ? '未设置' : this.settings.webdavUser,
                            onTapRow: () => {
                                this.editField('webdav_user');
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        rowLabel: '账号', searchId: 'mark_via_syncing_SyncingFragment_3', rowValue: this.settings.webdavUser === '' ? '未设置' : this.settings.webdavUser
                    });
                }
            }, { name: "SettingNavRow" });
        }
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new SettingNavRow(this, { rowLabel: { "id": 16777604, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, rowValue: this.settings.webdavPwd === '' ? '未设置' : '已设置', onTapRow: () => {
                            this.editField('webdav_pwd');
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SyncPage.ets", line: 236, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            rowLabel: { "id": 16777604, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            rowValue: this.settings.webdavPwd === '' ? '未设置' : '已设置',
                            onTapRow: () => {
                                this.editField('webdav_pwd');
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        rowLabel: { "id": 16777604, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, rowValue: this.settings.webdavPwd === '' ? '未设置' : '已设置'
                    });
                }
            }, { name: "SettingNavRow" });
        }
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new SettingNavRow(this, { rowLabel: '立即备份', rowValue: this.working ? '正在备份…' : '上传书签、历史与设置到 WebDAV 服务器', searchId: 'mark_via_syncing_SyncingFragment_4', onTapRow: () => {
                            this.webdavBackup();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SyncPage.ets", line: 239, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            rowLabel: '立即备份',
                            rowValue: this.working ? '正在备份…' : '上传书签、历史与设置到 WebDAV 服务器',
                            searchId: 'mark_via_syncing_SyncingFragment_4',
                            onTapRow: () => {
                                this.webdavBackup();
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        rowLabel: '立即备份', rowValue: this.working ? '正在备份…' : '上传书签、历史与设置到 WebDAV 服务器', searchId: 'mark_via_syncing_SyncingFragment_4'
                    });
                }
            }, { name: "SettingNavRow" });
        }
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new SettingNavRow(this, { rowLabel: { "id": 16777760, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_syncing_SyncingFragment_5', rowValue: '从 WebDAV 服务器下载并恢复数据', onTapRow: () => {
                            this.webdavRestore();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SyncPage.ets", line: 242, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            rowLabel: { "id": 16777760, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            searchId: 'mark_via_syncing_SyncingFragment_5',
                            rowValue: '从 WebDAV 服务器下载并恢复数据',
                            onTapRow: () => {
                                this.webdavRestore();
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        rowLabel: { "id": 16777760, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'mark_via_syncing_SyncingFragment_5', rowValue: '从 WebDAV 服务器下载并恢复数据'
                    });
                }
            }, { name: "SettingNavRow" });
        }
        Column.pop();
    }
    private switchMode(): void {
        this.mode = this.mode === 'cloud' ? 'webdav' : 'cloud';
        this.bindAppBar();
        this.settings.setSyncMode(this.mode);
    }
    private openCloudSpace(): void {
        try {
            const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
            context.openLink(CLOUD_SPACE_LINK, { appLinkingOnly: false })
                .catch((error: BusinessError) => {
                console.error(`open cloud space failed: ${error.message}`);
            });
        }
        catch (error) {
            console.error('open cloud space link failed');
        }
    }
    private syncNow(): void {
        if (this.syncing) {
            return;
        }
        this.syncing = true;
        this.db.cloudSyncNow().then(() => {
            this.syncing = false;
            this.getUIContext().getPromptAction().showToast({ message: { "id": 16777828, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
        }).catch(() => {
            this.syncing = false;
            this.getUIContext().getPromptAction().showToast({ message: { "id": 16777829, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
        });
    }
    @Local
    fieldDraft: string;
    private fieldDialogId: number;
    private editField(fieldKey: string): void {
        if (fieldKey === 'webdav_url') {
            this.fieldDraft = this.settings.webdavUrl;
        }
        else if (fieldKey === 'webdav_user') {
            this.fieldDraft = this.settings.webdavUser;
        }
        else {
            this.fieldDraft = this.settings.webdavPwd;
        }
        const promptAction = this.getUIContext().getPromptAction();
        promptAction.openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.FieldDialog(fieldKey);
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.fieldDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open webdav field dialog failed: ${error.message}`);
        });
    }
    FieldDialog(fieldKey: string, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 16 });
            Column.width('100%');
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.fieldTitle(fieldKey));
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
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
            TextInput.create({
                placeholder: fieldKey === 'webdav_url' ? 'https://example.com/dav' : '',
                text: this.fieldDraft
            });
            TextInput.width('100%');
            TextInput.height(44);
            TextInput.fontSize(14);
            TextInput.onChange((value: string) => {
                this.fieldDraft = value;
            });
        }, TextInput);
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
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
                            this.closeFieldDialog();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SyncPage.ets", line: 335, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.closeFieldDialog();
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
                            this.saveField(fieldKey);
                            this.closeFieldDialog();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SyncPage.ets", line: 338, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.saveField(fieldKey);
                                this.closeFieldDialog();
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
    }
    private fieldTitle(fieldKey: string): string {
        if (fieldKey === 'webdav_url') {
            return '服务器地址';
        }
        if (fieldKey === 'webdav_user') {
            return '账号';
        }
        return '密码';
    }
    private saveField(fieldKey: string): void {
        const value = this.fieldDraft.trim();
        if (fieldKey === 'webdav_url') {
            this.settings.setWebdavUrl(value);
        }
        else if (fieldKey === 'webdav_user') {
            this.settings.setWebdavUser(value);
        }
        else {
            this.settings.setWebdavPwd(this.fieldDraft);
        }
    }
    private closeFieldDialog(): void {
        if (this.fieldDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.fieldDialogId);
        this.fieldDialogId = -1;
    }
    private webdavBackup(): void {
        if (this.working) {
            return;
        }
        if (this.settings.webdavUrl.trim() === '') {
            this.getUIContext().getPromptAction().showToast({ message: { "id": 16777867, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
            return;
        }
        this.working = true;
        WebDavClient.getInstance().backup().then(() => {
            this.working = false;
            this.getUIContext().getPromptAction().showToast({ message: { "id": 16777300, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
        }).catch((error: BusinessError) => {
            this.working = false;
            console.error(`webdav backup failed: ${error.message}`);
            // 远端备份比本地新：拒绝覆盖（新者胜），提示先从云端恢复
            if (`${error.message}`.indexOf('webdav remote newer') >= 0) {
                this.getUIContext().getPromptAction().showToast({ message: '云端备份比本地新，请先恢复云端再备份', duration: TOAST_MEDIUM });
                return;
            }
            this.getUIContext().getPromptAction().showToast({ message: { "id": 16777301, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
        });
    }
    private webdavRestore(): void {
        if (this.working) {
            return;
        }
        if (this.settings.webdavUrl.trim() === '') {
            this.getUIContext().getPromptAction().showToast({ message: { "id": 16777867, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
            return;
        }
        showViaConfirm(this.getUIContext(), {
            title: { "id": 16777760, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            message: '将从 WebDAV 服务器下载数据并覆盖当前书签、历史与设置',
            primaryButton: {
                value: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                }
            },
            secondaryButton: {
                value: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                    this.working = true;
                    WebDavClient.getInstance().restore().then(() => {
                        this.working = false;
                        this.getUIContext().getPromptAction().showToast({ message: { "id": 16777788, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
                    }).catch((error: BusinessError) => {
                        this.working = false;
                        console.error(`webdav restore failed: ${error.message}`);
                        this.getUIContext().getPromptAction().showToast({ message: { "id": 16777301, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
                    });
                }
            }
        });
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function SyncPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new SyncPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SyncPage.ets", line: 442, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "SyncPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("syncPage", wrapBuilder(SyncPageBuilder));
    }
})();
