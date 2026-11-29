## 对齐原版 Via 7.5.0 升级计划

### 背景
基于《Via_7.4.0_vs_7.5.0_逐项差异对比.md》，将 Uia（当前 7.4.6 / 74600019）对齐到原版 7.5.0 功能形态。已确认决策：**版本升至 7.5.0（75000000 起步，每功能迭代 +1）、全量对齐、悬浮球本次实装、密码填充跳过、长按图片「保存图片」改为写入系统相册**。每阶段完成后必须 devecocli 编译通过再报告，真机验证由你自行决定；提交需另行指示。

### 已确认的「不做/已有等价」清单
- 设置搜索、UA 预设、工具栏滑动动作、划词翻译面板：已有，不动
- 第三方下载器枚举（鸿蒙限制，现有「其它应用打开」+ 协议解链等价）、FileProvider 路径、IMAGE_CAPTURE 查询：不适用
- 密码站点填充（PassController）：跳过，维持系统密码保险箱托管 + 备份互通

---

### 阶段 0：小项批量对齐（versionCode 75000001）
1. 用户脚本 `@noframes`：`common/ScriptMatch.ets` 解析 @noframes 元数据；`components/TabWeb.ets` 桥 JS（USER_SCRIPT_BRIDGE_JS）增加 `window.top===window` 主 frame 标记，`runUserScripts` 按 frame 过滤
2. 广告规则：diff `entry/src/main/resources/rawfile/simple.txt` 与原版 7.5.0 assets/simple.txt，补 1 条白名单 `@@||googletagmanager.com/gtm.js$domain=merriam-webster.com`
3. 文案对齐：`下载管理→下载器`（DownloadPage/MenuSheet 标题）；UA 设置项显示「浏览器标识（%1$s）」格式；设置分区标题（手势/工具栏/显示模式）与 7.5.0 字符串核对
4. 版本号：`AppScope/app.json5` → 7.5.0 / 75000001

### 阶段 1：内置整页翻译引擎（75000002）— 最大项
1. 新 `common/TranslateEngine.ets`：百度/谷歌双翻译源 HTTP 批量翻译（实施时从 7.5.0 反编译产物 grep 原版请求端点与协议对照实现）；段落提取→分批请求→回填 DOM
2. 三态渲染：双语对照 / 仅译文 / 恢复原文；进度与失败提示（正在翻译当前内容 / 当前内容翻译完成 / 翻译失败，请稍后重试 / 无法开始翻译，请重试 / 连续 5 次 HTTP 失败暂停，任务保留点击继续）
3. 自动翻译该站：站点记忆（复用 SiteConf 体系），页面加载自动触发
4. 翻译源连通性测试：设置页内测试按钮 + 翻译源可用/不可用提示
5. 新 `view/SettingsTranslatePage.ets`：翻译源（百度/谷歌）、双语开关、目标语言、连通性测试；`common/SettingsSearchIndex.ets` 增索引
6. `components/TranslateMenu.ets` 改造：7.4.0 五项菜单 → 7.5.0 形态（翻译 + 自动翻译该站 + 打开翻译设置）；移除微软/谷歌页内/谷歌文本入口（保留划词翻译面板不动）

### 阶段 2：Blob URL 下载（75000003）
1. `components/TabWeb.ets` 下载链路识别 `blob:` 源 → JS 分块读取（FileReader + base64 分片经 `uia` 桥回传，扩展 action 号）
2. `common/Downloads.ets`（DownloadCoordinator）增加 Blob 接收落盘通道，复用 DownloadEngine 落盘/通知/下载页
3. 8 类错误反馈对齐（Blob 下载失败/传输数据异常/传输超时/读取失败/缓存文件处理失败/无法在来源页面执行下载/无法获取 Blob 数据/页面变化下载已中断），含页面切换中断检测

### 阶段 3：悬浮球实装（75000004）
1. 新 `components/Fab.ets`：悬浮球本体（半透明圆角背景 #20/#40808080 对应 7.5.0 新主题 drawable）；拖动/贴边吸附复用 `pages/Index.ets` 1955-2084 行现有还原悬浮钮的拖动+九宫吸附逻辑
2. 点击与四向滑动触发已配置动作（`fab/fableftaction/fabrightaction/fabupaction/fabdownaction` 键与 `view/SettingsToolbarPage.ets` 预览已有），动作分派复用 MenuSheet `menuAction`/工具栏动作执行器
3. 展开动画菜单；`view/SettingsToolbarPage.ets` FAB 开关转正式 + 设置搜索索引同步

### 阶段 4：自由复制（75000005）
1. 新 `common/FreeSelect.ets` + 注入 JS：进入选择模式 → 拦截触摸自定义选区 → 跨块收集文本 → 底部面板展示
2. 底部面板对齐 7.5.0 t.xml 形态：标题 + 可选中文本区（textIsSelectable）+ 文字按钮（复制/全选/翻译/搜索/退出）
3. 入口：菜单「自由复制」动作 + 划词菜单「选择文本」项；`common/MenuItems.ets` 增动作 id 映射

### 阶段 5：视频手势增强（75000006）
1. 长按倍速：`components/VideoPlayerOverlay.ets` 长按手势按住加速、松手恢复 + 「倍速播放中」提示（复用 setSpeed）
2. 音量改系统媒体流：应用音量（AppVolumePercentage）→ 系统媒体音量（AudioKit VolumeManager MUSIC 流）
3. 手势细分开关对齐原版 VideoGesture 位掩码：滑动快进快退/长按倍速/音量/亮度四项独立开关（`view/SettingsGesturePage.ets`）

### 阶段 6：图片动作（75000007）
1. `components/TabWeb.ets` showImageMenu 增「复制图片」：图片拉取 → pasteboard 非文本数据（MIMETYPE_PIXELMAP）→「已复制图片」提示
2. 「保存图片」从下载管线沙箱改为 photoAccessHelper 写入系统相册：`module.json5` 声明 `ohos.permission.WRITE_IMAGEVIDEO`（调试期 ACL 授权，上架需审批），实施时按 API 26 授权规范处理
3. `view/SettingsLongPressPage.ets` 增「复制图片」可隐藏配置

### 通用要求
- 每阶段：改完即 devecocli 编译，通过后报告停手；版本号仅在对应阶段一并更新
- 新增字符串：base string.json（中文）+ en_US 同步；图标只从 `HarmonyOS图标库/` 选 SVG
- 全程不卸载、不清数据；真机操作仅限你明确说「需要验证」时

### 验证
- 每阶段编译通过即交付；真机验证（翻译双源实际翻译、Blob 下载大文件、悬浮球四向动作、自由复制选区、长按倍速、复制图片粘贴、保存图片入相册）由你自行安排
- 完成后可在对话输出本轮更新日志（纯文本编号格式，不落盘）