# 1. 当前总目标与验收标准

在测试手机和华为云开发环境验证 Uia 华为云、WebDAV 与本地备份，确保操作方向正确、失败不误报、往返不丢记录和附件、重复同步不新增冗余业务数据。当前会话 01a2c78e-dd0c-7130-be91-2d491ba95981，接续 01a2c76f-25eb-7943-8711-4f87a07c93d3。基线 dc31772c，未提交、未推送。本轮只补充只读核验，验收以开发环境调测页的「已全部加载」总数与同期手机同步库相符为准。

# 2. 已完成改动清单

本轮只更新 HANDOFF.md 的核验结果及下一步，未改源码、构建产物、版本或设备数据。以下为前序会话遗留的未提交改动，版本为 7.7.0（77000066）。

- AppScope/app.json5 更新迭代号。entry/build/default/outputs/default/entry-default-unsigned.hap 随编译更新。
- entry/src/main/ets/common/Database.ets 的 openLocal、importLegacy、openStore、transferCloud 将本地业务库 uia_local.db 和 cloud/uia.db 同步库隔离，保留旧 uia.db。通过事务双向 EXCEPT 对比迁移字段，保留下载记录和分块。收藏、历史按网址原位更新。
- entry/src/main/ets/common/CloudPreferences.ets 的 combine、snapshot、publish、run 实现覆盖云端、双向合并、恢复合并、恢复覆盖，按基线合并，云端回读后才记成功。snapshotText 允许手动恢复前比较缺少附件的本地快照，写入后仍做完整校验。
- entry/src/main/ets/common/CloudFiles.ets 的 verifiedAssetHash、uploadFile、FileRestore 检查状态、路径、文件和内容摘要。真机回读正常附件的 size 可能为 0，仅在摘要路径与文件内容一致时接受，复制时读取实际大小。entry/src/main/ets/common/Backup.ets 的 RestorePlan 共用文件回滚。
- entry/src/main/ets/common/Settings.ets 的 cloudSyncNow、maybeAutoCloudSync 控制同步互斥和 15 分钟前台间隔。entry/src/main/ets/pages/Index.ets 的 bootstrap 和 entry/src/main/ets/entryability/EntryAbility.ets 的 onForeground 调用自动同步。
- entry/src/main/ets/view/SyncPage.ets 的 CloudPanel、chooseRestore、confirmOverwrite、syncNow 保留跳转和三个手动入口，恢复二选一，覆盖再次确认。entry/src/main/ets/common/SettingsSearchIndex.ets 的 g_hb_u_k3、g_nb_n_h3 更新搜索定位参数。
- entry/src/main/ets/common/SyncScriptCodec.ets 的 encodeSyncScript、decodeSyncScript 通过 zip.getZStream() 取真实输出长度，保留首尾空白并处理空输入。entry/src/main/ets/common/BookmarkSync.ets 的 applyTreeToLocal 保留同级顺序未变的排序值及同秒的毫秒精度。

# 3. 已运行验证与真实结果

本轮最后复核（2026-12-30 23:56:16，测试手机当地时间）

- git rev-parse --short HEAD、git status --short 和 AppScope/app.json5 与交接清单一致。复核了 Database.ets 的分库和历史四字段、CloudPreferences.ets 的设置 JSON 及成功后写入 cloud_state 的逻辑、Settings.ets 的前台间隔。未改代码、未编译、未安装、未触发同步。
- hdc list targets 仅有测试手机。23:43:55 和 23:56:16 两次在应用 entry/rdb 下以 sqlite3 -readonly cloud/uia.db 和 PRAGMA query_only=ON 查询，以 mode=ro 附加 uia_local.db 和 uia.db。在同一读事务内统计，结果一致。同步库 settings 138 条，138 个不同 ID、138 个不同非空键，损坏 JSON 0，两条声明附件且 signature 长度 71。两库 history 各 124 行，ID 和网址各 124 个，空网址 0。旧库的 123 个 ID 与网址组合全部保留。两库按 id、url 双向 EXCEPT 均 0，按 id、title、url、visited 双向各 1。按 ID 关联后同一条标题和时间不同，本地 23:04:48，同步库 23:01:59。cloud_state.last_success 为 23:04:44，晚 4 秒的那次本地访问仍未进入同步库。
- 保留原 history 四字段查询时，开发环境中同一条访问时间与同步库一致。实际测到内表滑块到达底边，仍只显示「已加载100项」。拖动、不同缩放、最大化均未确认总数。随后重新进入开发环境的数据记录调测，选择 settings，确认 attachments、data、id 三字段，点击查询看到「加载中...」再到「已加载100项」。最后未读到任何一表「已全部加载」。这只能证实两表均有首批 100 项，不能据此断言丢失或云端总数一致。
- 电脑工具两次返回 input_required did not complete within 10 MRTR rounds，随后工具会话重置。恢复显示时收到 user input was detected in this window; call get_window_state before continuing。重新读取时窗口已退出最大化，无缩放调整按钮，settings 仍为「已加载100项」，未继续干预用户窗口。开始时实测为默认缩放，放大一级显示 110%。未操作生产环境，未写入云端或手机。

本轮补充核验（2026-12-30）

- git rev-parse --short HEAD 为 dc31772c，git status --short 与上轮清单一致，AppScope/app.json5 为 7.7.0（77000066）。hdc list targets 只显示测试手机。用 sqlite3 -readonly 读取 cloud/uia.db，按 mode=ro 附加 uia_local.db 和旧 uia.db，事务内只读核验。旧库 123 个历史 ID 与网址组合在本地均保留。当前本地与同步库各 124 条，ID 和网址全部一一匹配，均为 124 个不同网址。
- 手机两库同一条历史的标题和访问时间有差异，本地为 23:04:48，同步库为 23:01:59。按 id、title、url、visited 做双向 EXCEPT 各为 1，按 ID 连接后明确是同一条，另外 123 条字段一致。不要沿用上轮「差异为 0」的旧结论。开发环境 history 重新查询后，在同一条记录中匹配到该 ID 与同步库的 visited，未看到更新的本地时间。未主动同步，未改动数据。
- 同步库 settings 138 条，138 个不同 ID 和 138 个不同键，JSON 无损坏，两条声明附件。开发环境 settings 已选 attachments、data、id 后点查询，确认首批 100 项，背景及规则订阅都有附件声明。页内查找匹配到第 100 个 signature，关闭查找后仍只显示「已加载100项」。history 四字段重新查询也只显示「已加载100项」。没有确认两表最新全量数。
- 多次在记录区滚动、End、页内查找末项、切换全屏和缩放均未确认加载下一批。已退出全屏并执行恢复 90% 缩放，后续检测到窗口有人操作。工具曾返回 user input was detected in this window; call get_window_state before continuing。最后观察为开发环境 history。浏览器查询无写入。本轮未修改源码、未编译、未安装。

上轮补充核验（2026-12-30）

- git status --short 与原交接文件清单一致。hdc list targets 仅检测到测试手机。通过 hdc 在设备的 entry/rdb 下用 sqlite3 -readonly 打开 cloud/uia.db，以 mode=ro 附加 uia_local.db 和 uia.db。首查历史 123、设置 138、书签 36、目录 9、收藏 17。浏览器开发环境首次完成 history 的追加加载，明确显示「已全部加载，共123项」。
- 核验期间手机同步库历史变为 124 条。旧库 local_history 与当前本地 history 按 id、title、url、visited 做双向 EXCEPT，旧库独有 0，当前独有 1。当前本地与同步库两个方向的差异均为 0。当前共 124 个不同网址、124 个不同 id，无空网址。新增网址访问时间为手机当地 23:01:59。重新查询浏览器 history 后，首批中能匹配该条的 id 和 visited。尚未在刷新后的浏览器看到 124 的完整总数，不能把前一次 123 的结果当作当前全量结果。
- 同步库 settings 共 138 条，138 个不同 id、138 个不同 JSON key，JSON 无损坏。2 条声明附件且 signature 长度为 71。本轮未在浏览器重新完成 settings 查询。未执行安装、应用同步、创建记录或编译。
- 浏览器工具曾报 input_required did not complete within 10 MRTR rounds。重新读取华为浏览器窗口后确认首次加载 123 条。后续窗口尺寸多次变化，遇到 window bounds changed; call get_window_state before using this window 和 GetCursorPos failed: 拒绝访问。 (0x80070005)。最后一次重新绑定能读到开发环境 history 的「已加载100项」，不能当作数据丢失。浏览器提供的表格文本会截断，不以可见文本行数推算总数。

以下为前序会话验证结果，基准为新增网址出现前的 123 条历史。

- devecocli check arkts 对改动文件仍报告 1 条既有问题，entry/src/main/ets/pages/Index.ets:4097:1 The '@Local' property 'pdf' in the custom component 'SavePageDialog' cannot be initialized here (forbidden to specify). 与同步无关，未改该弹窗。devecocli build --modules entry 返回 BUILD SUCCESSFUL。去除测试入口后用 hdc install -r 覆盖安装并启动成功，bm dump 确认 77000066。git -c core.whitespace=cr-at-eol diff --check 返回 0。
- 手机上的 sqlite3 -readonly 对旧库 local_* 与新业务库逐字段双向 EXCEPT，书签 36、目录 9、历史 123、收藏 17、下载 3、分块 3、收藏同步回执 0，差异均为 0。四张业务表与单向下载后的同步库相同，书签目录共 45 个唯一标识，无悬空父目录。设置 138 个不同键，旧整包快照已去除；旧快照独有的三项是搜索历史、同步模式和旧快照时间，不在云同步范围。
- 在测试手机上实测四条操作、两次连续合并上传 0 行、前台间隔、冲突采用云端、仅本地记录、删除传播、缺失图标恢复、错误路径拒绝及文件回滚。7 条图标引用对应 4 个文件，摘要一致。系统数据库服务曾在删除本轮测试历史时中断，应用报失败，重试正常删除并回读 123，下一次上传 0。临时历史已清理，原测试目录标题已还原。
- 华为浏览器开发环境控制台已查到目录 9（含原测试目录）、书签 36、收藏 17。设置和历史各显示首批 100，设置确认背景和规则订阅各声明一个附件且有 SHA-256。全量设置 138、历史 123 来自手机 CLOUD_FIRST 成功统计及同步库。未声称通过浏览器逐行核对后续页或跨设备下载。
- 本机内存 WebDAV 模拟服务真机 PUSH、SYNC、PULL、SYNC 均三类成功，远端 45 条书签目录和 17 条收藏，最终书签树逐字段一致。空脚本、中文及首尾空白、12 万字符脚本往返一致。四类 ZIP 导出逐字节校验、收藏 ZIP 连续两次导入标识和图标稳定。此前已验证旧版七类、独立 JSON、损坏文件拒绝及模拟失败场景，未穷举真实 WebDAV 服务。

# 4. 未完成事项与下一步第一条指令

1. 先运行 hdc list targets 确认测试手机，再只读检查华为浏览器开发环境「数据记录调测」的 settings 结果末尾。保留现有查询，查看是否已异步显示「已全部加载」。若仍只显示首批，先核对华为官方调测说明或页面可用的后续加载入口，不要再循环缩放、拖动、滚轮、End 或页内查找。
2. 只在能确认追加加载方式后，复核 settings（attachments、data、id）及 history（id、title、url、visited）两表最终计数。数据类型菜单的组下有五个图像元素，从上到下为 bookmarkfolders、bookmarks、history、homefavs、settings，需从当前界面重新取元素。仅输出状态和数量，不转存记录、设置或网址。
3. 取得新计数后按第 3 节同样方式只读复核同期手机快照，报告控制台总数与逐行核对边界。没有新计数时不反复执行已完成的数据库验证。不重复迁移、不创建测试记录、不覆盖数据、不触发同步。既有 PDF 弹窗静态检查问题不属于本次范围。

# 5. 关键约束与已排雷结论

用户授权仅限测试手机和华为云开发环境，不操作 MateBook，不发布生产，不卸载、不清库、不改系统辅助表、不提交推送。旧库须保留，密码豁免。手机运行时状态码 1 与 ASSET_NORMAL 相等，问题在大小元数据，不能放宽异常状态检查。临时 UiaCloudTest.ets、自动跳页、测试打印已移除，本机 WebDAV 进程已结束，反向端口已移除，hdc fport ls 为空。
