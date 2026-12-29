# 1. 当前总目标与验收标准

对照 Via 7.7.0 验收 Uia 的 Cookies。手机手动清理、退出后冷启动应清除普通和分区 Cookies，导出勾选应随点击更新，设置备份应能恢复两个 Cookie 开关和两组清理选项。按站点清理不得影响其他域。

# 2. 已完成改动清单

- AppScope/app.json5 的 versionCode 从 77000029 升为 77000031，版本名 7.7.0。两项已确认的修复是退出清理时序和导出选项显示。
- entry/src/main/ets/common/ExitCleanup.ets 为新增文件。applyClearOnExit 等待 ArkWeb 清除 Cookies，各清理项分别处理错误。历史与关闭标签按先历史、否则关闭标签的条件执行。clearExitCache 保留五天缓存检查并避免重复清同一缓存目录。
- entry/src/main/ets/pages/Index.ets 的 bootstrap 在设置加载完成后、tabStore.init 之前等待清理。onBackPress 使用 EXIT_SNAPSHOT_EVENT_ID。
- entry/src/main/ets/entryability/EntryAbility.ets 移除 loadContent 回调及双击返回时的额外数据清理。显式退出依然保存标签和清理会话证书状态。
- entry/src/main/ets/view/SettingsGeneralPage.ets 的 exportSelection 使用 @Local。ExportDataDialog 复用 dialogSelectionItems 和 dialogActions，移除重复的绘制与点击逻辑。
- entry/build/default/outputs/default/entry-default-unsigned.hap 是编译更新的已跟踪产物。没有提交或推送。此前与其他主题相关的交接记录可从 5a7243e0 的 HANDOFF.md 查看。

# 3. 已运行验证与真实结果

- devecocli build 成功，hdc install -r 覆盖安装成功，Mate X7 读取版本码 77000031。git -c core.whitespace=cr-at-eol diff --check 通过。
- devecocli check arkts 对上述四个 ArkTS 文件退出 1。唯一报错为 Index.ets:4133:1 的 “The '@Local' property 'pdf' in the custom component 'SavePageDialog' cannot be initialized here (forbidden to specify).” 已对照 HEAD，onConfirm 的 pdf 形参和 @Local pdf 声明均为此前已有，未修改该对话框。
- Mate X7 上旧版 77000029 手动清理只选 Cookies，普通、第一方分区、两个不同顶级站点下的第三方分区均由有到无。旧版菜单退出冷启动后四项均残留，重开设置确认仍只勾选 Cookies。
- 新版 77000031 在四项全部写入后从菜单退出，进程结束，冷启动直接打开测试目标站，首次请求普通及第一方分区均无，另外两个顶级站点下的分区均无。仅验证菜单退出与冷启动，未确认新版双击返回终止进程。此前在 77000029 测双击返回仍为同一进程。
- 旧版取消勾选四项时画面未更新，实际 ZIP 只有 settings.txt。新版实测取消后仅设置一行显示选中。用原导出中 webflag、cleardata2 和 cleardataonexit2 构造只含这三项的 settings.txt 到 ZIP，经手机文件选择器导入，核实两个反向改过的 Cookie 开关和两组清理选项均回到初始值。未导入其他条目。
- 上一会话已验证网站查看、复制、取消、普通与隐身隔离、两个开关及三条搜索高亮。按站点删除会残留其他顶级站点下的分区 Cookie，这一差异仍存在。

# 4. 未完成事项与下一步第一条指令

1. 先读 git status 与上述文件，重点核对 entry/src/main/ets/common/WebCookie.ets 的 deleteSiteCookies 和本机 API 26 WebCookieManager、WebHttpCookie。仅在有按域且能覆盖不同顶级分区的公开能力或用户确认适配方案后改动。禁止用全局清除代替单站删除。
2. 对照 via_v7.7.0_cn反编译产物/sources/defpackage/wb0.java、uu.java、qt.java、mark/via/browser/d.java 和 resources/res/values/arrays.xml。清理弹窗第二项为表单数据，Uia 现有六项改用关闭的标签页并保留隐藏位 2。涉及删除范围与平台能力，尚未取得更换选项的决定，不擅自修改。
3. 如继续验证双击返回，先确认是否实际销毁页面。当前测试设置已全部恢复，禁止直接重启或触发其他清理项。不要重复做已经通过的验收。

# 5. 关键约束与已排雷结论

- 本轮授权限 Mate X7 的 Uia 全部 Cookies 和设置备份恢复，禁止清除其他用户数据，禁止卸载。已按授权清除 Cookies，登录状态无法通过设置恢复。现已恢复允许 Cookies、第三方拦截关闭、手动清理 127、退出清理 109。原退出设置包含历史、存储等，下一次启动应用可能执行这些清理，当前停留主页。不要将本次授权扩展为下一轮清理许可。
- 临时手机 ZIP、端口反向映射、本地测试进程和脚本均已清理。临时模拟器实例已删除，未接受许可。测试使用真机。工具优先、版本号和决策要求见 AGENTS.md。
- 安卓端在浏览器页面创建时应用清理配置。按域删除有 host_key 删除路径。当前 ArkWeb 枚举没有提供目标顶级分区键，configCookie 也没有独立指定顶级站点的参数。不能据此声称全部对齐。
