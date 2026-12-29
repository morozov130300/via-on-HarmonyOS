# Uia 网页 Cookies 真机验证 · 7.7.0（77000028）

## 1. 当前总目标与验收标准

在 Mate X7 上验证网页 Cookies 的查看、复制、取消、删除、普通与隐身隔离、设置联动和搜索跳转。以实际请求、弹窗内容和页面落点为准。

## 2. 已完成改动清单

- `entry/src/main/ets/common/SettingsSearchIndex.ets` 中的 `g_jb_y4_l3` 将「通用 → 网站设定」下的 Cookies 指向 `siteSettings` 和已有的 Cookies 行。子页的 `g_jb_i0_h3` 保持指向总开关和第三方开关。
- `AppScope/app.json5` 将当时工作区的 `versionCode` 从 77000027 递增至 77000028，保留其他修改。
- 续接前已完成 `entry/src/main/ets/common/WebCookie.ets` 的 `expireCookie` 和 `deleteSiteCookies` 修复。按实际页面协议处理第一方分区，使用条目自身主机，删除后复查。本轮在手机上复测通过。

## 3. 已运行验证与真实结果

- `devecocli check arkts` 检查 SettingsSearchIndex、WebCookie、SiteCookiesDialog、SiteSettingsPage、SiteSubPages，退出码 0，仍有异常处理警告。`devecocli build` 输出 BUILD SUCCESSFUL。`hdc install -r` 覆盖安装并启动成功，手机读回 77000028。
- 在 77000025 实测取消后 4 条保留，复制粘贴与正文逐字匹配，隐身模式切换路径仅显示 3 条，删除后原路径也为 0，普通模式仍有 4 条。总开关和第三方拦截已用独立页面的请求验证并恢复到「允许」。
- 在 77000028 复测当前主机 5 条变为 0，含同名不同路径、HttpOnly、父域及分区条目。兄弟子域及第三方条目仍保留。三个搜索结果分别进入网站设定列表、Cookies 设置页、Cookies 设置页。未单独验证瞬时高亮位置。
- 本轮没有未解决的 Cookies 请求或页面跳转失败。临时服务和两条反向端口转发均已清理。

## 4. 未完成事项与下一步第一条指令

本轮已完成。若接续核对搜索高亮，先确认手机版本与当前工作区，再在设置搜索 Cookies，分别核对三行点击后的瞬时高亮。备份恢复已有上轮本地测试，不要覆盖手机现有设置进行导入。

## 5. 关键约束与已排雷结论

只调试手机，只用独立测试域名和合成数据，不清库、不卸载、不关闭用户标签。读取、删除均区分普通与隐身环境。已验证第一方分区，未覆盖任意第三方分区键。工作区另有并行修改，勿重置或提交。

---

# 其他任务的既有记录 · Custom Tabs 和 SSL

# 1. 当前总目标与验收标准

用户要求在现有高级设置五项功能基础上，尽可能补齐「禁用 Custom Tabs」与「忽略 SSL 证书警告」的行为差异，复用现有组件和方法，不保留冗余代码。验收时要能说明临时页如何承接调用方操作和主题、如何返回或转入主浏览器，以及 SSL 多种错误、并发提示、站点级决策和清理的实际行为。代码修改完成后须用 devecocli 编译，并明确仍无法跨平台等价的部分。

用户已确认使用独立临时页，提供转到主浏览器的入口，关闭后不留在普通标签列表。SSL 保留六项独立选择，无法可靠判断时不放行。最新要求是继续补齐这两项，尚未确认新增的平台适配细节。

# 2. 已完成改动清单

以下是上一阶段已在工作区完成的改动。本轮仅做了差异定位和本交接，未实施新一轮功能修改。路径如无特别说明，均相对项目根目录。

- `AppScope/app.json5` 上一阶段按五项从 77000009 增至 77000014，随后另有改动。交接前读到 77000015，须再次核对，不能覆盖其他工作。
- `entry/src/main/ets/view/SettingsAdvancedPage.ets` 五行设置、调试说明、SSL 风险确认和未勾选时的抖动。`entry/src/main/ets/common/SettingsSearchIndex.ets` 增加 ssi_z_7。`entry/src/main/ets/components/SettingRows.ets` 修正资源类型副标题被过滤的问题。该共用文件另有并行改动。
- `entry/src/main/ets/common/Settings.ets` 增加 disableCustomTabs 的默认值、读取、持久化与同步键。`entry/src/main/ets/common/BackupSettings.ets` 增加 appflag 262144 的导入导出。
- `entry/src/main/ets/entryability/EntryAbility.ets` 的 extractEntryUrl、dispatchEntryUrl 识别网页 Want 的会话标记和冷、热启动请求。当前只传递标记，没有保留调用方的按钮、菜单、配色等信息。
- `entry/src/main/ets/pages/Index.ets` 的 consumeEntryUrl、currentCustomTab、openCustomTab 和 applyRedirectAllowOnce 负责独立页分流、退回、转入主浏览器和重定向。普通链接和禁用时走已有外链逻辑。该文件另有用户的布局修改。
- `entry/src/main/ets/common/TabStore.ets` 的 createCustomTab、createUrlTab、newTabAt、goBack、gotoHome、saveSnapshot 为临时页分配独立状态并排除恢复快照。`entry/src/main/ets/view/CustomTabPage.ets` 是新增未跟踪文件，复用 TabWeb 和 AppBar，实现关闭、后退、分享和在 Uia 中打开。`entry/src/main/ets/components/AppBar.ets` 增加关闭图标选项。`entry/src/main/resources/base/profile/router_map.json` 注册 customTab。
- `entry/src/main/ets/components/TabWeb.ets` 接受单独的 tabStore，使用 forceEnableZoom，电脑视口与强制缩放分开处理，媒体资源按最近请求去重，onSslErrorEvent 交给 handleSslWarning。`entry/src/main/ets/components/MenuSheet.ets` 与地址栏共用 sniffedMedia，另有并行改动。
- `entry/src/main/ets/common/SslWhitelist.ets` 的 sslWarningBits 和 certificateDateBits 维护六种位值，使用 DeviceCertificateKit 检查证书链日期，资料缺失、异常、致命错误或非主框架时返回 0。`entry/src/main/ets/view/SslWhitelistPage.ets` 按六类显示并复用帮助对话框。
- `entry/src/main/resources/base/element/string.json` 和 `entry/src/main/resources/en_US/element/string.json` 增加中英文 Custom Tabs 与六种证书错误文案。
- `entry/build/default/outputs/default/entry-default-unsigned.hap` 是已跟踪的编译产物，开始工作时就有修改。不要重置它或其他人的改动。

# 3. 已运行验证与真实结果

- 上阶段运行 `devecocli build`，退出码 0，输出 `BUILD SUCCESSFUL` 和 `Build completed successfully`，生成 signed / unsigned HAP。属于增量编译，没有进行真机操作。
- `devecocli check arkts` 检查上述 ArkTS 文件时退出码 1，报告 4 项。已用 git show 对照 HEAD，以下报错涉及的表达式均已存在。行号随并行改动漂移。
  - MenuSheet.ets:2241、TabWeb.ets:2308 与 2347 报 `Unknown resource name 'app_name'. No matching app.string resource is defined under any module's resources/*/element directory. (app-resource-name-check)`。资源位于 AppScope/resources/base/element/string.json。
  - Index.ets:4189 报 `The '@Local' property 'pdf' in the custom component 'SavePageDialog' cannot be initialized here (forbidden to specify).` 指向 onConfirm 回调的同名参数。
- 已核对两个语言的资源、三条路由和五个搜索目标。Settings.ets 在索引和工作区均为 CRLF，普通 git diff --check 将行尾 CR 报为尾随空白。用 `git -c core.whitespace=cr-at-eol diff --check` 检查相关文件通过。没有全文件转换行尾。
- 本轮未改功能代码，未重新编译。不能将上阶段的编译成功作为下述新功能已经实现或真机验证的证据。

# 4. 未完成事项与下一步第一条指令

1. 先核对 git status 和上述文件的最新内容，重点读 CustomTabPage、EntryAbility、Index、TabStore、TabWeb、SslWhitelist。再对照 `via_v7.7.0_cn反编译产物/sources/` 下的 `mark/via/Trampoline.java`、`mark/via/CustomTab.java`、`mark/via/service/CustomTabsConnectionService.java`、`mark/via/browser/d.java`（e7、i9、o4、U8）和 `defpackage/m43.java`、`defpackage/n43.java`。查本机 API 26 的 Want、WantAgent 和 ArkWeb 证书接口，按仓库要求一次确认确需用户决策的平台适配细节。
2. 在已有临时页和路由上补齐可实现的调用方按钮、菜单、配色、会话生命周期和回调。复用站内现有功能、图标和分享入口。依据 ArkWeb 实际可得信息补齐多项错误展示、证书详情、站点提示、重复请求合并、会话记忆和销毁处理。保持无法可靠判断时拒绝，避免对同一请求重复处理。不要将 Android 专属接口描述为鸿蒙原生可用。
3. 复查普通外链、禁用分流、连续启动、关闭与转入、并发和页面销毁等路径，按新改功能数在当时版本基础上递增。执行 devecocli check arkts 和 devecocli build，报告实际结果和残余差异。用户未要求真机验证或装机。

# 5. 关键约束与已排雷结论

- 项目 AGENTS.md 的决策、图标、数据保护、设备授权、版本、临时文件与交付规则均有效。不要新建分支或工作树，不要擅自提交、推送、改记忆、清数据或操作真机。源码注释仅描述实现与约束。只用项目允许的图标，不从外部加载第三方图标。
- 工作区有多项并行修改，尤其是版本、设置行、菜单、Index、UA 和清理数据相关页面。不要覆盖、回退或归入自己的改动。不要通过添加无实际行为的空接口或重复页面假装等价。
- Via 7.7.0 的 Trampoline 按会话标记是否存在及设置分流。CustomTab 支持独立任务和颜色方案，浏览器工具栏处理调用方操作和菜单，用户点击后向调用方回传当前页地址。连接服务部分方法仅返回固定状态，先核实实际需求，避免实现超出它的服务。当前 Uia 依赖 Want 显式传递会话标记，无证据表明常规鸿蒙调用方都会传入该标记。现有临时页关页时将应用移入后台，与独立 Android 任务生命周期有差异。
- Via 的 SSL 流程会合并同一主机与同一组错误的并发请求，记住选择只在会话内，详情可查看证书。ArkWeb 的 SslErrorEvent 仅提供一个错误枚举和可选证书链，当前代码只在日期错误时进一步区分，其他错误无法直接获得 Android 的完整组合。不得臆造错误或扩大证书豁免范围。
- 本环境无独立 Glob/Grep/Read 工具，已说明使用 PowerShell 和 rg 只读查看，写入用 apply_patch。上阶段使用 hmos-arkui-develop-skill 和 deveco-cli。用户只要求尽可能等价且不要冗余代码。
