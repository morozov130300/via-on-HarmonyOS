# 7.7.0 对齐任务交接文档

> 更新于：2026-12-27。
> 本文件记录 7.7.0 对齐提交和真机验证进度。

## 1. 当前总目标与验收标准

对照 Via Android 7.6.1 → 7.7.0 全量差异，把未豁免的每一项在鸿蒙工程（D:\Uia，HarmonyOS NEXT API 26 / ArkTS / ArkUI）中补齐。验收标准：

- 7.7.0 新增/变更功能在鸿蒙侧有对应实现，行为与原版一致（平台差异按「等效实现」原则，不豁免画中画）。
- 已知豁免项全部写入源码注释，且豁免范围明确；涉及豁免项的后续更新需先问用户是否跟进。
- 每次代码修改完成后用 `devecocli` 编译通过。
- 不接旧 Via 云迁移入口（用户拍板）；保留华为云同步，WebDAV 并存。

## 2. 已完成改动清单

版本迭代：`AppScope/app.json5` versionCode 75200044 → 75200052（8 个功能迭代）。

**新增文件**
- `entry/src/main/ets/common/DocumentBridge.ets`（418 行）：按文档分发的命名动作桥（`DOCUMENT_BRIDGE_JS`，文档 id 往返缓存重注册）、子帧标识 `top`、`videoState` 上报（全屏/面积/倍速/锁定优先级）、DOM 画中画按钮注入（`scanPip`，`document.requestPictureInPicture` 切换 + `enter/leavepictureinpicture` 事件上报 `pictureInPicture{active}`）。
- `entry/src/main/ets/common/RuleCache.ets`：规则订阅改单文件 `.txt` 原子写；旧 `.block/.allow` 双文件只读兼容（拼接读取）。
- `entry/src/main/ets/common/SiteRules.ets`：内置站点豁免表（广告 `skipsAdBlocking`：youku/iqiyi/mgtv/qq/c.gdt.qq；媒体 `skipsMediaDetection`：v.qq/film.qq/youku/iqiyi/mgtv/bilibili/ximalaya；用户脚本 `skipsUserScripts`：v.qq/film.qq），子域匹配忽略大小写。
- `entry/src/main/ets/common/AtomicText.ets`：`.next` 临时文件 + fsync + rename 原子写。

**删除**
- `entry/src/main/ets/common/RemoteConfig.ets`（450 行）：7.7.0 已停用旧远程配置键与抓取任务，全部调用点已迁移。全工程 `rg RemoteConfig` 已确认 0 残留。

**修改（重点）**
- `TabWeb.ets`（+437 行）：`DocumentRegistry`/`DocumentCommandQueue` 按文档管理；blob 下载按文档归属（`inDocument` 包装、文档销毁释放）；`videoState`/`pictureInPicture` 事件分发（3533/3555 行附近）；Cloudflare 站点改用内置判断（`challenges.cloudflare.com`/`/cdn-cgi/`）替代远程白名单；剪贴板确认弹窗使用实际文档域名（新增字符串 `clipboard_copy_from`「是否从 %DOMAIN% 复制文本？」，base/en_US 各 +1 条）；密码表单自动填充 `enableAutoFill(true)` + `requestPasswordAutoFill()`（系统保险箱，非原生密码库）；全屏视频操作改走 `dispatchActiveVideoCommand`。
- `VideoPlayerOverlay.ets`：新增 `commandHandler` 路由（seek/rate/hold/release/lock 优先走文档命令，回退 runJavaScript）、`syncPlaybackState`、`paused/currentTime` 字段。
- `BlobDownloader.ets`：`BlobOwner` 按文档归属、`releaseDocument` 释放与失败（fail 5）、`blobTransferJs` 改走 `__uiaDocument.send("blobDownload")`（保留旧 `window.uia.postMessage` 兜底）。
- `Downloads.ets`：`rememberFilename` 链接记忆（60s 有效，路径校验），blob 确认弹窗回退来源 tab。
- `RuleSubscriptions.ets`：`parseSubscription` 统计有效规则数（非 XML、>0）、pending 去重合并、改用 `RuleCache`。
- `BookmarkSync.ets`：三向基线合并（`mergeTrees(base, local, remote, mode)`）、事务状态文件（`observed/baseline/target` 三树 JSON，恢复逻辑 552 行起）、`BookmarkMergeException/BookmarkLocked/BookmarkConflictChanged` 异常体系。
- `BackupSettings.ets`：设置恢复顺序 settingsData→siteConf→script→filters；规则文本按行去重合并。
- `Settings.ets`：`autoExpandFullText` 缺省 true（不再读远程 fl1）；`siteAdBlockEnabled` 接入 `skipsAdBlocking`。
- `Index.ets`：朗读改 `tab.pageText.collect` 采集；自动隐藏手势修正（手势区 y 边界）。
- `SettingsAdBlockPage.ets`：「自动展开全文」开关恒显（不再由远程 flag 控制）。
- `SyncPage.ets`/`SettingsGeneralPage.ets`：已知豁免注释已写入（华为云并存、不接旧 Via 云迁移；密码管理器展示系统保险箱说明不建子页）。

**画中画**
- API 26 ArkWeb 官方文档确认网页使用 W3C requestPictureInPicture() 进入系统画中画，不需要额外的 WebView 使能开关。项目已声明 INTERNET 权限。
- DocumentBridge.scanPip 注入网页画中画按钮并调用 W3C API，进入、退出和失败事件已接入 TabWeb 与 VideoOverlayState。
- 真机已完成覆盖安装、启动和烟雾检查，Smoke: PASS。设置页和播放器手势设置页已打开检查，视频播放器手势总开关及滑动快进快退、长按倍速、音量、亮度四项子开关均可见。尚未播放视频网页实测画中画系统小窗及控制条。

## 3. 已运行验证与真实结果

- `rg RemoteConfig entry/src/main/ets` → 0 命中（旧远程配置停用完成）。
- 资源对照：两版 `values-zh-rCN/strings.xml`（965 vs 952 条）已按 key 值比对出 7.7.0 新增功能面（WebDAV 错误文案全集、书签冲突/锁定文案、Blob 下载错误 8 条、翻译源连通性测试、文字转语音引擎加载失败、视频手势 6 项、图像搜索引擎 WhatAnime/iQDB/ASCII2D/TinEye/SauceNao/Yandex/百度/奇虎、密码解锁 4 条、网页调试 chrome://inspect、桌面快捷方式更新、主题色 4 项）。注意：两版 key 位置大量错位，比对按 value 匹配，结论是「功能面清单」而非逐 key 映射。
- 非 defpackage 类 diff（jadx）：7.7.0 新增 `mark.via.browser.ImageSearchEngine`、`mark.via.syncing.*`、`com.tuyafeng.wormhole.{BookmarkSync,DavTransport,SettingsSyncKt,LegacyBackupFormat,WebDavFailure,...}`；移除 `ViaCloudLogin`（旧 Via 云登录）。
- `devecocli check arkts` 已运行。仅报告工作区既有的 `TabWeb.ets:2323` 和 `TabWeb.ets:2362` 两处 `app_name` 资源名错误，未报告本轮新增代码错误。
- `devecocli build` 已通过，结果为 `BUILD SUCCESSFUL`。产物为 `entry/build/default/outputs/default/entry-default-signed.hap` 和 `entry/build/default/outputs/default/entry-default-unsigned.hap`。
- 真机 HUAWEI Mate X7（192.168.3.4:64685）：覆盖安装并启动成功，Smoke: PASS。设置页和视频手势设置页可正常打开，六项开关均可见。后续操作时手机进入系统锁屏，PiP 网页交互尚未验证。
- WebDAV `y_` 至 `yu` 23 条文案、翻译源测试、图像搜索 11 个引擎及区域过滤、TTS 失败文案和视频手势设置均已核对。

## 4. 未完成事项

代码对齐和构建已完成。提交 bc2e9648 feat: 完成 Via 7.7.0 功能对齐 已推送至 origin/main，当前工作区干净。

下一步：设备解锁后，在手机上打开支持 H.264、H.265 或 HLS 的视频网页，检查画中画进入和退出、系统控制条的播放/暂停、快进/快退、恢复和关闭行为，以及退出后的网页播放和宿主状态复位。

## 5. 关键约束与已排雷结论

- **已知豁免项（已写入注释，后续涉及豁免更新要问用户）**：
  - 华为云同步保留、不接旧 Via 云迁移入口 → `view/SyncPage.ets` 注释「豁免：保留 HarmonyOS 华为云同步；WebDAV 作为并存渠道…」。
  - 密码管理器：不建原生密码库子页，入口展示系统密码保险箱说明 → `view/SettingsGeneralPage.ets` 注释。
- 画中画**不豁免**，走鸿蒙等效实现（用户两次确认）。
- 规则订阅单文件方案（用户拍板）：旧 `.block/.allow` 只读兼容，预览/拦截/备份一起切换，不能留双轨。
- 文档桥（用户拍板）：按文档分发的命名动作，保留用户脚本旧 `window.uia.postMessage` 兼容。
- 注释红线：源码注释禁止出现「原版/反编译/对齐原版」等移植来源字样，只写实现、行为、豁免、约束。
- 7.7.0 目录中的 19 个 `*.jadx-fallback.txt` 诊断兜底文件已删除。
- `home-theme-latest.png`/`home-theme-reference-verified.png` 已删除（工作区 D 状态），属正常清理，随提交走。
- 行为准则：全量同类问题一并处理，禁止修一个留一个；禁止擅自新增功能范围；安装一律 `hdc install -r` 覆盖安装。
