import type AbilityConstant from "@ohos:app.ability.AbilityConstant";
import ConfigurationConstant from "@ohos:app.ability.ConfigurationConstant";
import UIAbility from "@ohos:app.ability.UIAbility";
import type Want from "@ohos:app.ability.Want";
import type bundleManager from "@ohos:bundle.bundleManager";
import Logger from "@normalized:N&&&entry/src/main/ets/common/Logger&";
import tag from "@ohos:nfc.tag";
import type { Configuration } from "@ohos:app.ability.Configuration";
import type window from "@ohos:window";
import emitter from "@ohos:events.emitter";
import commonEventManager from "@ohos:commonEventManager";
import type { BusinessError } from "@ohos:base";
import systemShare from "@hms:collaboration.systemShare";
import preferences from "@ohos:data.preferences";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { UIA_CMD_EVENT_ID } from "@normalized:N&&&entry/src/main/ets/common/DeepLink&";
import { BrowserDb } from "@normalized:N&&&entry/src/main/ets/common/Database&";
import { applyImmersiveWindow, applyWindowBackgroundColor } from "@normalized:N&&&entry/src/main/ets/common/Immersive&";
import { systemBarDarkContent } from "@normalized:N&&&entry/src/main/ets/common/ChromeColors&";
import { initReaderContext } from "@normalized:N&&&entry/src/main/ets/common/Reader&";
import { initGmRuntime } from "@normalized:N&&&entry/src/main/ets/common/GmRuntime&";
import { RemoteConfig } from "@normalized:N&&&entry/src/main/ets/common/RemoteConfig&";
import { ProxyManager } from "@normalized:N&&&entry/src/main/ets/common/ProxyConfig&";
import { DownloadEngine } from "@normalized:N&&&entry/src/main/ets/common/DownloadEngine&";
import { DownloadNotifier, DL_ACTION_PAUSE, DL_ACTION_RESUME } from "@normalized:N&&&entry/src/main/ets/common/DownloadNotifier&";
import { TabStore } from "@normalized:N&&&entry/src/main/ets/common/TabStore&";
import { ClosedTabsStore } from "@normalized:N&&&entry/src/main/ets/common/ClosedTabsStore&";
import { SslWhitelistStore } from "@normalized:N&&&entry/src/main/ets/common/SslWhitelist&";
import webview from "@ohos:web.webview";
import fileIo from "@ohos:file.fs";
import { clearAllCache } from "@normalized:N&&&entry/src/main/ets/common/DiskCleaner&";
import { pruneScriptCaches } from "@normalized:N&&&entry/src/main/ets/common/GmRuntime&";
const DOMAIN = 0x0000;
const EXTERNAL_LINK_EVENT_ID = 10002;
const OPEN_DOWNLOADS_EVENT_ID = 10003;
// 原版 k6.i9() 双击返回显式退出 → na.r0()（z8/h0.c 退出清除）：
// 退出清除仅在显式退出路径触发，onBackground（切后台/回桌面）不执行
const EXIT_CLEAR_EVENT_ID = 10005;
interface EntryUrl {
    url: string;
    external: boolean;
}
// 原版 AndroidManifest Shell NDEF_DISCOVERED intent-filter（scheme http/https/uia）
const NFC_TAG_FOUND_ACTION = 'ohos.nfc.tag.action.TAG_FOUND';
// NFC Forum TS NDEF 1.0 URI 记录前缀码表（URI Record Type Definition 章节）
const NDEF_URI_PREFIXES: string[] = [
    '', 'http://www.', 'https://www.', 'http://', 'https://', 'tel:', 'mailto:',
    'ftp://anonymous:anonymous@', 'ftp://ftp.', 'ftps://', 'sftp://', 'smb://',
    'nfs://', 'ftp://', 'dav://', 'news:', 'telnet://', 'imap:', 'rtsp://',
    'urn:', 'pop:', 'sip:', 'sips:', 'tftp:', 'btspp://', 'btl2cap://',
    'btgoep://', 'tcpobex://', 'irdaobex://', 'file://', 'urn:epc:id:',
    'urn:epc:tag:', 'urn:epc:pat:', 'urn:epc:raw:', 'urn:epc:', 'urn:nfc:'
];
function ndefBytesToString(bytes: number[]): string {
    let text = '';
    for (let i = 0; i < bytes.length; i++) {
        text += String.fromCharCode(bytes[i]);
    }
    return text;
}
// 仅接受原版 intent-filter 声明的 scheme：http/https/uia（via:// 兼容归一）
function isNfcHandledUri(uri: string): boolean {
    return uri.startsWith('http://') || uri.startsWith('https://') || uri.startsWith('uia://') || uri.startsWith('via://');
}
// 解析 NDEF 消息中的 URI 记录（TNF well-known=1 + RTD 'U'=0x55，payload[0] 为前缀码）
function parseNdefUriRecords(records: tag.NdefRecord[]): string {
    for (let i = 0; i < records.length; i++) {
        const record = records[i];
        if (record.tnf !== 1) {
            continue;
        }
        const rtdType = record.rtdType;
        if (rtdType === undefined || rtdType.length !== 1 || rtdType[0] !== 0x55) {
            continue;
        }
        const payload = record.payload;
        if (payload === undefined || payload.length === 0) {
            continue;
        }
        const code = payload[0];
        const prefix = code >= 0 && code < NDEF_URI_PREFIXES.length ? NDEF_URI_PREFIXES[code] : '';
        const uri = prefix + ndefBytesToString(payload.slice(1));
        if (isNfcHandledUri(uri)) {
            return uri;
        }
    }
    return '';
}
// Uia 可在新标签 file:// 打开的下载文件类型（文本/图片/音视频/PDF/HTML；
// ArkWeb(Chromium) 原生渲染，pdf 由 TabWeb 拦截进内嵌查看器）
const DOWNLOAD_PREVIEWABLE_EXT: string[] = [
    'html', 'htm', 'xhtml', 'txt', 'text', 'log', 'json', 'xml', 'css', 'js', 'md', 'csv',
    'png', 'jpg', 'jpeg', 'gif', 'webp', 'bmp', 'svg', 'ico', 'avif',
    'mp3', 'm4a', 'aac', 'wav', 'ogg', 'oga', 'flac', 'opus',
    'mp4', 'm4v', 'webm', '3gp', '3g2', 'ogv', 'mov',
    'pdf'
];
function isPreviewableDownloadFile(path: string): boolean {
    const dot = path.lastIndexOf('.');
    if (dot < 0 || dot === path.length - 1) {
        return false;
    }
    const ext = path.substring(dot + 1).toLowerCase();
    return DOWNLOAD_PREVIEWABLE_EXT.indexOf(ext) >= 0;
}
// 原版 Trampoline → Shell 深链解析：b0.A() 的 VIEW 分支（uri 直传）+ uia:// 内部命令（z8/b0.Q）
function extractEntryUrl(want: Want): EntryUrl {
    const params = want.parameters;
    if (params !== undefined) {
        const uiaUrl = params['uiaUrl'];
        if (typeof uiaUrl === 'string' && uiaUrl !== '') {
            return { url: uiaUrl, external: false };
        }
        // 原版 Trampoline action（mark.uia.SEARCH/HISTORY/BOOKMARK/SCAN → k6.u()）：
        // 鸿蒙侧由服务卡片（FormLink router）与静态快捷方式（shortcuts_config wants parameters）
        // 以 uiaCmd = uia:// 命令字符串触发，走既有 uia:// 内部命令通道
        const uiaCmd = params['uiaCmd'];
        if (typeof uiaCmd === 'string' && uiaCmd !== '') {
            AppStorage.setOrCreate('uia_internal_cmd', uiaCmd);
            return { url: '', external: false };
        }
    }
    const uri = want.uri;
    if (typeof uri === 'string' && uri !== '') {
        // 原版 k6.u()：uia://→v:// 内部命令协议（z8/w2 + z8/b0.Q 全量命令表），不是网页 URL。
        // 原版 via:// 深链（清单仍声明 scheme via）同样按内部命令处理，归一到 uia:// 通道。
        if (uri.startsWith('uia://') || uri.startsWith('via://')) {
            AppStorage.setOrCreate('uia_internal_cmd', uri.startsWith('via://') ? 'uia://' + uri.substring(6) : uri);
            return { url: '', external: false };
        }
        return { url: uri, external: true };
    }
    return { url: '', external: false };
}
export default class EntryAbility extends UIAbility {
    onCreate(want: Want, launchParam: AbilityConstant.LaunchParam): void {
        Logger.info('testTag', 'Ability onCreate');
        initReaderContext(this.context);
        // GM_* 用户脚本运行时存储（o5 变量库 / p5 require 缓存目录）
        initGmRuntime(this.context);
        // 自研下载引擎：恢复 90/95 状态任务并调度（原版 mark/uia/Shell d() DownloadManagerImpl）
        DownloadEngine.getInstance().init(this.context);
        // 原版 mark/uia/download/d.g()：通知渠道（鸿蒙：通知授权 + downloadTemplate 支持查询）
        DownloadNotifier.getInstance().init(this.context);
        // 原版 DownloadReceiver：通知栏暂停/恢复按钮 → 引擎
        this.subscribeDownloadActions();
        // 原版 mark/uia/Shell.h0()→d0()：启动时抓取 r9 远程配置（60s 节流 + 文件缓存），
        // 应用到 RemoteConfig 单例（Shell.java:156 k.q().t(new i(list))）；失败静默降级默认值
        RemoteConfig.getInstance().load(this.context).catch(() => {
        });
        // 原版 mark/uia/Shell 启动时机：读 proxy config → enabled 则启动应用级代理
        ProxyManager.getInstance().applyOnStartup(this.context);
        // 原版 w9/k 构造 n3()（107-116）启动即预载 ignoredsslwarning：冷启动即生效，
        // 不依赖用户进设置页（TabWeb 消费掩码 e8/h0.v()）
        SslWhitelistStore.getInstance().init(this.context).catch(() => {
        });
        // NFC 前台分发注册所需 ElementName（原版无前台分发，仅 NDEF_DISCOVERED 后台匹配；
        // 鸿蒙侧按 NFC 标签读写开发指南在 onForeground/onBackground 注册/注销）
        if (canIUse('SystemCapability.Communication.NFC.Tag')) {
            this.nfcElementName = {
                bundleName: this.context.abilityInfo.bundleName,
                abilityName: this.context.abilityInfo.name,
                moduleName: this.context.abilityInfo.moduleName
            };
        }
        // 原版 Shell NDEF_DISCOVERED：NFC 碰一碰打开网址（want.uri 或解析 NDEF URI 记录）
        if (!this.handleNfcWant(want, true)) {
            const entry = extractEntryUrl(want);
            if (entry.url !== '') {
                AppStorage.setOrCreate('uia_launch_url', entry.url);
                AppStorage.setOrCreate('uia_launch_external', entry.external);
                AppStorage.setOrCreate('uia_shared_text', false);
            }
        }
        // 原版 Trampoline filter#3：ACTION_SEND text/plain 分享接收（b0.A ACTION_SEND → i0.v）
        this.handleSharedText(want, true);
        // 原版 k6.i9()（7374-7385）→ na.r0()（na.java:1719-1721）→ z8/h0.c（h0.java:81-110）：
        // 【逆向实证】k6.i9() 全仓库唯一调用点是 k6.java:6261，位于 public void X1(View,Bundle)
        // （BrowserFragment.onViewCreated）——即「页面创建/每次启动」时执行，不是退出时。
        // 故本端在 onWindowStageCreate → setupWindow 之后执行（见下方 onWindowStageCreate）；
        // 这里保留 Index 双击返回的 emit 作为超集（原版菜单退出不额外清除，此处多清一次无副作用：
        // applyClearOnExit 内缓存位带 lastcleantime 5 天兜底，重复调用不会重复清历史/存储）。
        emitter.on({ eventId: EXIT_CLEAR_EVENT_ID }, () => {
            this.persistTabsAndMarkClean();
            this.applyClearOnExit();
        });
        if (!this.openDownloadedFileFromWant(want)) {
            if (want.parameters?.['uiaOpenPage'] === 'downloads') {
                // 冷启动时 Index 尚未订阅 emitter，用 AppStorage 标志兜底
                AppStorage.setOrCreate('uia_open_downloads', true);
                emitter.emit({ eventId: OPEN_DOWNLOADS_EVENT_ID }, { data: {} });
            }
        }
    }
    // 通知栏按钮公共事件（原版 DownloadReceiver ACTION_PAUSE/ACTION_RESUME）
    private subscribeDownloadActions(): void {
        const subscribe = (action: string, isPause: boolean): void => {
            const info: commonEventManager.CommonEventSubscribeInfo = {
                events: [action]
            };
            commonEventManager.createSubscriber(info, (err, subscriber) => {
                if (err) {
                    Logger.error('testTag', 'createSubscriber failed:', JSON.stringify(err));
                    return;
                }
                commonEventManager.subscribe(subscriber, (error, data) => {
                    if (error) {
                        Logger.error('testTag', 'subscribe failed:', JSON.stringify(error));
                        return;
                    }
                    const dataParams = data.parameters as Record<string, Object>;
                    const rawTaskId: Object | undefined = dataParams['taskId'];
                    if (typeof rawTaskId === 'number') {
                        const taskId: number = rawTaskId as number;
                        const engine = DownloadEngine.getInstance();
                        if (isPause) {
                            engine.pauseById(taskId);
                        }
                        else {
                            engine.resumeById(taskId);
                        }
                    }
                });
            });
        };
        subscribe(DL_ACTION_PAUSE, true);
        subscribe(DL_ACTION_RESUME, false);
    }
    // UIAbility 单例已启动（launchType=singleton）再次被拉起 → 系统回调 onNewWant
    // （原版 Shell.onNewIntent → k6.c0 → na.q1）。此前误写为不存在的 onNewEntry，
    // 导致设为默认浏览器后外部点链接全部丢失。
    onNewWant(want: Want, launchParam: AbilityConstant.LaunchParam): void {
        Logger.info('testTag', 'Ability onNewWant');
        if (!this.handleNfcWant(want, false)) {
            const entry = extractEntryUrl(want);
            if (entry.url !== '') {
                emitter.emit({ eventId: EXTERNAL_LINK_EVENT_ID }, { data: { 'linkUrl': entry.url, 'external': entry.external, 'sharedText': false } });
            }
        }
        // 热启动 uia:// 内部命令：通知 Index 立即消费 AppStorage 'uia_internal_cmd'
        const pendingCmd = AppStorage.get<string>('uia_internal_cmd') ?? '';
        if (pendingCmd !== '') {
            emitter.emit({ eventId: UIA_CMD_EVENT_ID }, { data: {} });
        }
        // 原版 Shell onNewIntent → k6.c0 → b0.H：SEND 分享文本接收
        this.handleSharedText(want, false);
        if (!this.openDownloadedFileFromWant(want)) {
            if (want.parameters?.['uiaOpenPage'] === 'downloads') {
                emitter.emit({ eventId: OPEN_DOWNLOADS_EVENT_ID }, { data: {} });
            }
        }
    }
    // 下载完成通知点击（uiaOpenFile 参数）：校验路径位于下载目录内（防路径篡改越权）、
    // 文件存在且为可预览类型 → 新标签 file:// 打开（OfflinePage/查看源码同款 newTabAt 管线）；
    // 校验不通过返回 false，由调用方回退下载页
    private openDownloadedFileFromWant(want: Want): boolean {
        const params = want.parameters;
        if (params === undefined) {
            return false;
        }
        const rawPath = params['uiaOpenFile'];
        if (typeof rawPath !== 'string' || rawPath === '') {
            return false;
        }
        const path = rawPath as string;
        const saveDir = `${this.context.filesDir}/Download`;
        if (!path.startsWith(`${saveDir}/`) || path.indexOf('../') >= 0) {
            return false;
        }
        let exists = false;
        try {
            exists = fileIo.accessSync(path);
        }
        catch (err) {
            exists = false;
        }
        if (!exists || !isPreviewableDownloadFile(path)) {
            return false;
        }
        TabStore.getInstance().newTabAt(`file://${path}`, false);
        return true;
    }
    // 原版 z8/b0.A() ACTION_SEND 分支：EXTRA_TEXT 文本 → i6.i0.v（URL 直开，否则默认引擎搜索）。
    // 鸿蒙侧用 Share Kit getSharedData 解析 want（参数字段由系统序列化，非公开稳定，禁直读）
    private handleSharedText(want: Want, cold: boolean): void {
        if (want.action !== 'ohos.want.action.sendData') {
            return;
        }
        systemShare.getSharedData(want).then((data: systemShare.SharedData) => {
            const records: Array<systemShare.SharedRecord> = data.getRecords();
            let text: string = '';
            for (let i = 0; i < records.length; i++) {
                const record: systemShare.SharedRecord = records[i];
                const content: string = record.content ?? '';
                if (text === '' && content !== '') {
                    text = content;
                }
            }
            const trimmed = text.trim();
            if (trimmed === '') {
                return;
            }
            // getSharedData 是异步的：冷启动时它可能在 Index 订阅 emitter 之前或之后完成，
            // 两条通道都写（AppStorage 兜底 + emitter 立即消费），由 Index 侧统一「取走即清」去重。
            AppStorage.setOrCreate('uia_launch_url', trimmed);
            AppStorage.setOrCreate('uia_launch_external', false);
            AppStorage.setOrCreate('uia_shared_text', true);
            emitter.emit({ eventId: EXTERNAL_LINK_EVENT_ID }, { data: { 'linkUrl': trimmed, 'external': false, 'sharedText': true } });
        }).catch((error: BusinessError) => {
            Logger.error('testTag', 'getSharedData failed:', JSON.stringify(error));
        });
    }
    onDestroy(): void {
        Logger.info('testTag', 'Ability onDestroy');
        this.persistTabsAndMarkClean();
    }
    // NFC 前台分发注册状态（tag.registerForegroundDispatch / unregisterForegroundDispatch）
    private nfcElementName: bundleManager.ElementName | null = null;
    private nfcForegroundRegistered: boolean = false;
    // TAG_FOUND want 处理：系统已解析 URI（NDEF 首记录为 URI 时以 want.uri 传递）直接用，
    // 否则按 TagInfo 解析 NDEF URI 记录；返回是否为 NFC 启动（是则跳过普通深链管线）
    private handleNfcWant(want: Want, cold: boolean): boolean {
        if (want.action !== NFC_TAG_FOUND_ACTION) {
            return false;
        }
        const uri = want.uri;
        if (typeof uri === 'string' && isNfcHandledUri(uri)) {
            this.dispatchNfcUri(uri, cold);
            return true;
        }
        if (!canIUse('SystemCapability.Communication.NFC.Tag')) {
            return true;
        }
        try {
            const tagInfo = tag.getTagInfo(want);
            this.consumeNdefTagInfo(tagInfo, cold);
        }
        catch (err) {
            Logger.error('testTag', 'getTagInfo failed. Cause:', JSON.stringify(err));
        }
        return true;
    }
    // NDEF 技术标签：优先取发现时缓存的 NDEF 消息，无缓存再异步 readNdef
    private consumeNdefTagInfo(tagInfo: tag.TagInfo, cold: boolean): void {
        if (tagInfo === null || tagInfo === undefined) {
            return;
        }
        const techs = tagInfo.technology;
        if (techs === undefined || techs === null) {
            return;
        }
        let hasNdef = false;
        for (let i = 0; i < techs.length; i++) {
            if (techs[i] === tag.NDEF) {
                hasNdef = true;
                break;
            }
        }
        if (!hasNdef) {
            return;
        }
        const ndefTag = tag.getNdef(tagInfo);
        let message: tag.NdefMessage | null = null;
        try {
            message = ndefTag.getNdefMessage();
        }
        catch (err) {
            message = null;
        }
        if (message !== null && message !== undefined) {
            this.dispatchNfcUri(parseNdefUriRecords(message.getNdefRecords()), cold);
            return;
        }
        ndefTag.readNdef().then((msg: tag.NdefMessage) => {
            this.dispatchNfcUri(parseNdefUriRecords(msg.getNdefRecords()), cold);
        }).catch((error: BusinessError) => {
            Logger.error('testTag', 'readNdef failed. Cause:', JSON.stringify(error));
        });
    }
    // 原版 b0.A() VIEW 分支同款出口：网页 URL 走深链管线，uia:// 走内部命令通道
    private dispatchNfcUri(uri: string, cold: boolean): void {
        if (uri === '') {
            return;
        }
        if (uri.startsWith('uia://') || uri.startsWith('via://')) {
            AppStorage.setOrCreate('uia_internal_cmd', uri.startsWith('via://') ? 'uia://' + uri.substring(6) : uri);
            if (!cold) {
                emitter.emit({ eventId: UIA_CMD_EVENT_ID }, { data: {} });
            }
            return;
        }
        if (cold) {
            AppStorage.setOrCreate('uia_launch_url', uri);
            AppStorage.setOrCreate('uia_launch_external', true);
            AppStorage.setOrCreate('uia_shared_text', false);
        }
        else {
            emitter.emit({ eventId: EXTERNAL_LINK_EVENT_ID }, { data: { 'linkUrl': uri, 'external': true, 'sharedText': false } });
        }
    }
    onWindowStageCreate(windowStage: window.WindowStage): void {
        // Main window is created, set main page for this ability
        Logger.info('testTag', 'Ability onWindowStageCreate');
        windowStage.loadContent('pages/Index', (err) => {
            if (err.code) {
                Logger.error('testTag', 'Failed to load the content. Cause:', JSON.stringify(err));
                return;
            }
            Logger.info('testTag', 'Succeeded in loading the content.');
            this.setupWindow(windowStage);
            // 原版 k6.i9()（k6.java:6261，X1/onViewCreated，即每次启动）→ na.r0() → z8/h0.c：
            // 退出时清除数据在「启动时」执行。放在 loadContent 成功后，确保 Web 缓存/Cookie
            // 子系统已就绪（removeAllCache 需要 Web 内核已初始化）。
            this.applyClearOnExit();
        });
        // 应用主题由 AppSettings 按手动模式/跟随系统状态统一设置，避免启动时再强制覆写系统模式。
    }
    private setupWindow(windowStage: window.WindowStage): void {
        try {
            const win = windowStage.getMainWindowSync();
            AppStorage.setOrCreate('mainWindow', win);
            // 窗口背景色同步页面底色（base #FFFFFF / dark #1C1B1D）：
            // 旋转时系统释放渲染缓存（RS DisableCacheForRotation），新尺寸首帧合成前露出窗口底色，
            // 默认白底叠深色页面即"闪屏"。底色一致后空帧不可见。
            applyWindowBackgroundColor(win);
            // 原版 k6.i9():7384 启动即按设置复位系统栏（l3.n(...,false)）。
            // 此处读 AppSettings 的 showStatusBar，避免 showStatusBar=false 时启动瞬态闪烁。
            // darkContent 按工具栏默认背景（home_bg）亮度判定（原版 i9 → Nb(0) → Z7 链：
            // z12 = g6.y.C(默认色)），夜间态强制白色内容（zD 拦截）。
            applyImmersiveWindow(win, AppSettings.getInstance().showStatusBar, systemBarDarkContent(undefined, AppSettings.getInstance(), this.context));
        }
        catch (err) {
            Logger.error('testTag', 'Failed to setup immersive window. Cause:', JSON.stringify(err));
        }
    }
    private persistTabsSnapshot(): void {
        try {
            TabStore.getInstance().saveSnapshot(AppSettings.getInstance());
        }
        catch (error) {
            const err = error as BusinessError;
            Logger.error('testTag', 'persist tabs snapshot failed:', err.message);
        }
    }
    private persistTabsAndMarkClean(): void {
        this.persistTabsSnapshot();
        ClosedTabsStore.getInstance().markCleanQuit();
    }
    onWindowStageDestroy(): void {
        Logger.info('testTag', 'Ability onWindowStageDestroy');
    }
    onForeground(): void {
        // Ability has brought to foreground
        Logger.info('testTag', 'Ability onForeground');
        // NFC 前台优先分发：应用前台时碰一碰 NDEF 标签直接交由本应用处理
        if (this.nfcElementName !== null && !this.nfcForegroundRegistered) {
            try {
                tag.registerForegroundDispatch(this.nfcElementName, [tag.NDEF], (error: BusinessError, tagInfo: tag.TagInfo) => {
                    if (!error) {
                        this.consumeNdefTagInfo(tagInfo, false);
                    }
                });
                this.nfcForegroundRegistered = true;
            }
            catch (err) {
                Logger.error('testTag', 'registerForegroundDispatch failed. Cause:', JSON.stringify(err));
            }
        }
    }
    onBackground(): void {
        // Ability has back to background
        Logger.info('testTag', 'Ability onBackground');
        this.persistTabsSnapshot();
        if (this.nfcForegroundRegistered) {
            this.nfcForegroundRegistered = false;
            try {
                if (this.nfcElementName !== null) {
                    tag.unregisterForegroundDispatch(this.nfcElementName);
                }
            }
            catch (err) {
                Logger.error('testTag', 'unregisterForegroundDispatch failed. Cause:', JSON.stringify(err));
            }
        }
    }
    // 原版 BrowserApp::onConfigurationChanged → shouldNightMode2Change：
    // nightmode2 处于跟随态(2/3)时随系统深浅切换并重设主题（w9/k m0）
    onConfigurationUpdate(newConfig: Configuration): void {
        AppSettings.getInstance().onSystemConfigChange(newConfig != null && newConfig.colorMode === ConfigurationConstant.ColorMode.COLOR_MODE_DARK);
    }
    // 原版 na.r0() → z8/h0.c（clearonexit 位掩码 cleardataonexit2）：
    // [1 缓存,2 表单数据,4 历史,64 关闭的标签页,8 网页存储,16 Cookies,32 应用缓存]；
    // 缓存位 1 勾选、或距 lastcleantime ≥432000000ms（h0.c:83 兜底）时清缓存并更新 lastcleantime
    // （w9/k.C1()/Y()，键 lastcleantime，默认当前时间）
    private applyClearOnExit(): void {
        preferences.getPreferences(this.context, 'uia_settings').then(async (store: preferences.Preferences): Promise<void> => {
            try {
                const settings = AppSettings.getInstance();
                const mask = settings.clearOnExit;
                const now = Date.now();
                let lastCleanTime = now;
                try {
                    const stored = store.getSync('lastcleantime', now);
                    if (typeof stored === 'number') {
                        lastCleanTime = stored;
                    }
                }
                catch (err) {
                    lastCleanTime = now;
                }
                if ((mask & 1) !== 0 || now - lastCleanTime >= 432000000) {
                    // 原版 z8/h0.c:83-90 bit1 清理组：b0.k(Http缓存) + b0.o(内核缓存目录)
                    // + lVar.Y(更新时间) + cVar.t(脚本资源白名单清理)。移植前只调了 removeAllCache，
                    // 内核 ServiceWorker/CacheStorage、GPUCache 与脚本资源缓存长期不清 → 落盘膨胀。
                    try {
                        webview.WebviewController.removeAllCache(true);
                    }
                    catch (err) {
                        Logger.error('testTag', 'Failed to clear web cache. Cause:', JSON.stringify(err));
                    }
                    // b0.o(context)：递归清空 cacheDir（含 ArkWeb cache/web 全部子目录）
                    this.clearAppCache();
                    // cVar.t()：按已装脚本 require/resource URL 白名单清理 gm_requires/gm_resources
                    pruneScriptCaches(this.context);
                    store.putSync('lastcleantime', now);
                    store.flush();
                }
                const db = BrowserDb.getInstance();
                if ((mask & 64) !== 0) {
                    // 原版 h0.c bit64 → e0(hVar)：清「关闭的标签页」栈（na.h.h()）
                    await ClosedTabsStore.getInstance().ensureInit();
                    ClosedTabsStore.getInstance().clear();
                }
                if ((mask & 4) !== 0) {
                    db.clearHistory().catch(() => {
                    });
                }
                if ((mask & 8) !== 0) {
                    try {
                        webview.WebStorage.deleteAllData();
                    }
                    catch (err) {
                        Logger.error('testTag', 'Failed to clear web storage. Cause:', JSON.stringify(err));
                    }
                }
                if ((mask & 16) !== 0) {
                    try {
                        webview.WebCookieManager.clearAllCookies();
                    }
                    catch (err) {
                        Logger.error('testTag', 'Failed to clear cookies. Cause:', JSON.stringify(err));
                    }
                }
                if ((mask & 32) !== 0) {
                    this.clearAppCache();
                }
            }
            catch (err) {
                Logger.error('testTag', 'Failed to clear on exit. Cause:', JSON.stringify(err));
            }
        }).catch((error: BusinessError) => {
            Logger.error('testTag', 'Failed to open preferences on exit. Cause:', JSON.stringify(error.code));
        });
    }
    private clearAppCache(): void {
        clearAllCache(this.context);
    }
}
