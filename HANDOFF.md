# 1. 当前总目标与验收标准

以 Via 7.7.0 的非豁免行为为准，修复 Uia 华为云、WebDAV、本地导出和导入，要求真机往返保留数据、损坏或失败不误报成功且不丢数据，华为云需同时在浏览器开发环境核实各表记录和附件。

# 2. 已完成改动清单

以下是工作区相对 82b3a2d1 的累计未提交变更，含前两次会话。旧的 Cookies 专题交接可通过 git show HEAD:HANDOFF.md 查阅。

- AppScope/app.json5 版本名 7.7.0，versionCode 77000059。entry/build/default/outputs/default/entry-default-unsigned.hap 是构建更新的已跟踪产物。
- entry/src/main/ets/common/Database.ets 的 openStore、cloudSyncNow、saveSettingsRows、loadSettingsRows、restoreTransaction、applyBookmarkSyncTree 与主页收藏读写，注册五张表并监听云变更，检查完成状态和逐表统计，支持独立恢复事务和附件列。
- entry/src/main/ets/common/CloudFiles.ets 的 settingAssets、localSetting、favoriteAsset 负责主页背景、Logo、字体、皮肤、订阅文件及收藏图标附件。entry/src/main/ets/common/CloudPreferences.ets 的 mark、reconcile、merge 分键记录待写版本和已应用版本，兼容旧快照。entry/src/main/ets/common/Settings.ets 的 cloudSyncNow、reconcileCloud、beginRestore、finishRestore 负责立即落库、刷新和失败恢复。entry/src/main/resources/base/profile/backup_config.json 增加偏好与同步基线排除项。
- entry/src/main/ets/common/BookmarkSync.ets 的 stateFilePath、transact、runWebDavSync 和 maybeAutoWebDavSync 分账号存放基线，保护异常远端、失败重试与提交顺序。entry/src/main/ets/common/BookmarkHtml.ets 的 decodeSyncAttribute 修复同步网址、ID 和标签的实体重复转义。entry/src/main/ets/common/WebDav.ets 的 currentIdentity、checkIdentity 校验中途切换账号。entry/src/main/ets/common/WebDavDataSync.ets 的 syncWebDavData 检查缺失远端和提交结果。entry/src/main/ets/entryability/EntryAbility.ets 的 onForeground 增加前台自动同步。entry/src/main/ets/view/SyncPage.ets 的 syncNow 使用设置层的同步入口。
- entry/src/main/ets/common/Backup.ets 的 buildZipBackup、restoreFromZipBackup、importTextFile、applyBackupJson、restore 统一四类恢复路径，增加大小、记录、加密预检、图标和文件回滚。entry/src/main/ets/common/LegacyBackup.ets 的 decode 处理七类旧字段。entry/src/main/ets/common/BackupCrypto.ets 修正空串和含零字节文本转换。entry/src/main/ets/common/BackupSettings.ets 的 buildSettingsTxt、applySettingsTxt 处理订阅和附件。entry/src/main/ets/common/RuleCache.ets 的 textPath、entry/src/main/ets/common/ClosedTabsStore.ets 的 restoreEntries 支持回滚。entry/src/main/ets/common/ZipWriter.ets 的 verifyFile 核实导出字节。entry/src/main/ets/view/SettingsGeneralPage.ets 默认勾选四项并检查写入。
- 华为浏览器中 uia 开发环境已保存 homefavs，映射本地 home_favs，端侧去重主键 id。id、position 是 Integer，title、url、icon 是 String，picture 是 Asset。保存后列表显示全部六字段。未发布到生产环境。
- 已删除临时 entry/src/main/ets/common/UiaProbe.ets，移除 Database.ets 测试打印，恢复 entry/src/main/ets/pages/Index.ets 的 maybeAutoWebDavSync()，Index.ets 不再有差异。已停本机临时 WebDAV 进程，移除 38764 反向映射，hdc fport ls 为空。测试创建的测试记录不等于清空用户数据，未做清库或卸载。

# 3. 已运行验证与真实结果

- devecocli build --modules entry 带测试入口和移除后的两轮均 BUILD SUCCESSFUL。两次 hdc install -r 覆盖安装成功，手机 bm dump 证实 77000059。移除入口后启动被锁屏阻止，原样错误为 Error Code:10106102  Error Message:The device screen is locked during the application launch, unlock screen failed. 已提醒用户解锁。 git -c core.whitespace=cr-at-eol diff --check 通过，仅换行提示。
- devecocli check arkts 在含测试入口时报告 pages/Index.ets:4097:1 The '@Local' property 'pdf' in the custom component 'SavePageDialog' cannot be initialized here (forbidden to specify). 该弹窗旧问题与备份无关，未修改。去除入口后针对有变更的文件检查未报错。
- Mate X7 运行带临时入口的 77000059，18:30:06 日志共 25 个 PASS。12 项本地检查含四类默认导出、目录 ID、标题、Cookie、ZIP、兼容文本、回滚、三种坏文件拒绝、加密预检与重试。13 项 WebDAV 检查含三类上传/同步/下载、网址 ?one=1&two=2 原样保留、404 和时间无误更新、错误页、空文件、503 拒绝、保留本地、双边合并、账号路径切换重置。旧测试目录重复创建的 File exists 用每轮唯一目录排除。未实测每种真实供应商或全部历史备份样本。
- 华为云未通过。上轮控制台曾查到测试书签，本轮手机手动同步两次 UIAQ tables {} 和 Cloud sync status 1。18:30:06.372 的 distributeddata/DistributedDB 原报错为 Cloud schema does not contain certain table hom***avs, len[9], errCode = -1003，随后 [SQLiteRelationalStore][ChkSchema] ChkSchema failed -1075。云空间日志 schemaVersion: 5，另有 get schema server cn.edu.whut.uia less than 24 hours, skip 和后续重新请求记录。自动同步只见部分表活动，不能推断五表都成功。未验证设置附件、收藏图标及云端回传，不能宣称已全量对齐。

# 4. 未完成事项与下一步第一条指令

1. 先核对 git status、上述文件和手机状态。用户解锁后用 hdc -t 10.82.231.201:64685 shell aa start -a EntryAbility -b cn.edu.whut.uia 启动已装的干净包。在华为浏览器现有 uia 开发环境核对 homefavs 的本地表名和 id。打开已有 settings 添加 attachments (AssetList)，bookmarks 添加 click_times、folder_id、updated_at、ordering (Integer) 及 uuid (String)，bookmarkfolders 检查本地名 bookmark_folders 并添加 uuid (String)。核对五张表主键和类型，不删除不重置。现有列表的辅助树只给表名整组和字段文本，直接点字段无效，截图工具仅显示占位符，已向用户请求完整窗口截图以定位表名。浏览器缩放已恢复 90%。每次电脑操作工具控制在 3 个动作以内，超过内部调用上限曾导致重连长时间阻塞。
2. 通过设置内立即同步及数据记录调测复测。对照手机系统日志和云端记录核实五表及附件实传，添加测试标记并从云侧调测修改再检查手机接收，不能仅检查本地行。手机云空间在服务端变更后可能继续使用旧结构。本机 devecocli docs read guides/harmonyos-guides/指南/应用框架/ArkData_方舟数据管理/同应用端云数据同步_分布式/端云数据同步云侧环境部署指导/data-sync-with-cloud 末尾建议退出华为账号再登录，若仍有此阻塞，必须让用户自行处理账号，禁止自行退出、卸载或重置。避免用跳过缺表的方式伪造成功。
3. 若继续改代码，检查来自云端的图像或缺少附件时能否保护旧值，实测独立 JSON、旧版七类、图标和规则文件。改完移除临时测试入口，devecocli check arkts 和 devecocli build --modules entry，覆盖安装启动并确认，汇报通过项和仍未验证的范围。无需提交。

# 5. 关键约束与已排雷结论

- 用户限定仅华为云开发环境与测试手机，明确禁止操作 MateBook，不发布生产。允许操作浏览器及测试手机进行调试验证，密码豁免不扩展。禁止卸载、清库、删除环境、提交推送或擅改账号设置。其他要求见 AGENTS.md。
- 初始任务及授权来自引用会话 01a2c62a-d733-7ac2-a04b-c9704baed2c7 和 01a2c653-97c9-7962-8a22-1c49b0e87ae2，本轮 01a2c66b-83a8-7571-816d-52185897a421。引用会话需先 read_thread。终端无独立 Glob/Grep/Read 时说明后使用 PowerShell 和 rg。未记录任何密钥。
