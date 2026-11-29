# Via 原版 7.4.0 与 7.5.0 逐项差异对比

- 对比对象：`mark.via` 原版 Android 安卓端
  - 7.4.0：versionName `7.4.0.beta`，versionCode `20260920`（解包目录 `via_v7.4.0反编译产物/`）
  - 7.5.0：versionName `7.5.0`，versionCode `20261125`（APK `via_v7.5.0_cn.apk`，解包目录 `via_v7.5.0反编译产物/`）
- 说明：两版均为单 `classes.dex`、无 native so 库；代码经 R8 混淆，大部分顶层包名（a…zb）在两版间整体错位重排，因此包级对比以「功能特征 + 未混淆类名」为准。文中所有结论均来自两版解包产物的实际内容比对；混淆名错位导致的纯改名不列为功能差异。

---

## 一、版本与基础信息

| 项目 | 7.4.0 | 7.5.0 |
|---|---|---|
| versionName | 7.4.0.beta | 7.5.0 |
| versionCode | 20260920 | 20261125 |
| package | mark.via | mark.via（不变） |
| minSdk / targetSdk | 19 / 36 | 19 / 36（不变） |
| compileSdk | 36 (Android 16) | 36（不变） |
| installLocation | auto | auto（不变） |
| Java 类文件总数（jadx 反编译） | 4200 个 | 4360 个（+160） |
| mark.via 主包类数 | 68 个 | 128 个（+60） |
| com.tuyafeng.support 类数 | 23 个 | 52 个（+29） |
| kotlin stdlib 内嵌类数 | 31 个 | 81 个（+50） |
| APK 结构 | 单 dex、无 so | 单 dex、无 so（不变） |

---

## 二、AndroidManifest 差异

权限（uses-permission）、uses-feature、四大组件（activity/service/receiver/provider/activity-alias）、meta-data、uses-library：**两版完全一致，零变化**。

变化仅 4 处：

1. 版本号：`versionCode 20260920 → 20261125`，`versionName 7.4.0.beta → 7.5.0`。
2. `<queries>` 新增可查询包 2 个（外部下载器检测名单扩充）：
   - `io.github.bileizhen.leifetch`（雷风下载）
   - `com.xychr.ghostdownloader`（幽灵下载器）
3. `<queries>` 新增 intent 查询：`android.media.action.IMAGE_CAPTURE`（拍照动作，用于检测设备可用的拍照应用）。
4. 资源引用随资源表重排错位：application `label @string/ce → @string/ch`、`banner @drawable/ea → @drawable/e8`、activity `label @string/t0 → @string/tb`（实际指向的字符串/图片值不变，属混淆重排）。

---

## 三、assets 差异

assets 文件清单两版完全一致（6 个文件），差异如下：

| 文件 | 7.4.0 | 7.5.0 | 差异 |
|---|---|---|---|
| `simple.txt`（内置广告拦截规则） | 61622 B | 61681 B | 新增 1 条白名单例外规则：`@@||googletagmanager.com/gtm.js$domain=merriam-webster.com`，其余规则不变 |
| `opensug2.js`（搜索建议页注入脚本） | 1242 B | 1263 B | 逻辑等价的重新压缩混淆（同为实现 `OpenSuggestion.bind/pushSuggestions`、`via.postMessage(__VIA_SECRET__, action 106)`），无行为变化 |
| `dexopt/baseline.prof` / `.profm` | 1082/163 B | 1162/165 B | Baseline Profile 随代码变化重新生成（启动/渲染预编译清单更新） |
| `error.html`、`logo.svg` | — | — | 逐字节相同，无变化 |

---

## 四、资源（res）差异

资源混淆名在两版间整体错位（如 `cy.xml → cx.xml`），以下均为「按内容比对」后的语义差异。res 文件总数 328 → 324（-4）；按内容哈希：145 个资源完全未变，其余为改名错位、重排与下列真实变化。

### 4.1 字符串（strings.xml，默认英文 1061 → 1090 条，简中 969 → 997 条）

新增字符串（按功能归类）：

**1) 网页翻译功能重构（内置整页翻译引擎）**
- 新增：`翻译网页`、`翻译源`、`翻译设置`、`打开翻译设置`、`自动翻译该网站`、`双语`、`仅译文`、`恢复原文`、`当前内容翻译完成`、`正在翻译当前内容`、`翻译失败，请稍后重试。`、`无法开始翻译，请重试。`、`连续 5 次 HTTP 请求失败，翻译已暂停。任务已保留，点击"翻译"继续。`、`测试翻译源连通性`、`正在测试翻译源连通性`、`翻译源可用，点击重新测试`、`翻译源不可用，点击重新测试`
- 翻译引擎名单变化：新增 `百度翻译`、`谷歌翻译`；移除 7.4.0 的 `谷歌页内翻译`、`谷歌文本翻译`、`微软翻译`、`拾穗`（Glean）
- （7.4.0 已有 `翻译`、`协助翻译` 菜单项，两版保留）

**2) 视频播放器手势（新增完整引擎与配置项）**
- 新增：`视频播放器手势`、`启用视频播放器手势`（7.4.0 已有同名开关字符串）、`滑动快进快退`、`长按倍速`、`音量调节`、`亮度调节`、`倍速播放中`、`恢复原文`对应的手势恢复、`向上：%1$s\n向下：%2$s\n向左：%3$s\n向右：%4$s`（四方向动作汇总说明）、`显示模式`、`手势`、`工具栏`（设置分区标题）

**3) 悬浮球（全新功能）**
- 新增：`悬浮球`、`向上、下、左、右拖动悬浮球可设置对应动作`

**4) 自由复制 / 页面图片操作**
- 新增：`自由复制`（对应英文 Select text）、`复制图片`、`已复制图片`
- 新增图标名资源：`ic_folder_open`、`ic_player_gesture`（移除 `ic_translate`）

**5) Blob 下载反馈（7.4.0 已有 Blob 下载，7.5.0 补全失败反馈链路）**
- 新增：`Blob 下载失败`、`Blob 传输数据异常`、`Blob 数据传输超时`、`Blob 数据读取失败`、`Blob 缓存文件处理失败`、`无法在来源页面执行下载`、`无法获取 Blob 数据`、`页面变化，Blob 下载已中断`

**6) 密码填充增强**
- 新增：`为 %1$s 填充密码`（按站点匹配填充；7.4.0 已有通用的`填充密码`）

**7) 设置搜索（全新功能，含关键词）**
- 新增：`搜索位置`、`地址栏`（作为设置搜索入口/关键词串）；设置项分区标题 `手势`、`工具栏`、`显示模式`、`搜索` 等

**8) 其他**
- 新增：`浏览器标识（%1$s）`（UA 预设项显示格式）、`展开%1$s`、`收起%1$s`（设置分组折叠）、`%1$s (B%2$02d)`（构建号显示格式）、`点击设置长按动作，长按查看，滑动设置滑动动作`（工具栏自定义提示文案改写）
- 用户脚本文档字符串新增 `@noframes` 标记说明（其余元数据说明不变）

移除字符串（仅 7.4.0 有）：
- `谷歌页内翻译`、`谷歌文本翻译`、`微软翻译`、`拾穗`、`检测语言`、`源语言`、`交换语言`、`粘贴文本`、`联系我们`、`官方网站`
- `向上/向下/向左/向右拖动`、`向左滑动`、`向右滑动`（旧手势提示，被新版四方向动作串取代）
- `第 %1$d 个标签，共 %2$d 个`、`%1$s按钮 · 长按：%2$s`、`%1$s：%2$s`、`ic_translate`、`下载管理`（更名为`下载器`）、旧版工具栏长按提示文案

繁体中文（zh-rTW）与简中同步增删（943 → 972 条），无独立差异。

### 4.2 其余 values 资源

| 文件 | 结论 |
|---|---|
| arrays.xml | 12 个数组两版结构、引用的字符串值完全一致（逐一解析还原后比对），无语义变化 |
| colors.xml（51 条）、dimens.xml（85 条）、integers.xml（5）、bools.xml（2）、fractions.xml（3）、plurals.xml（28 条） | 去除混淆名后值集合完全一致，无语义变化 |
| attrs.xml | 新增 1 个自定义属性 `bq`（format="color"），其余 90 个一致 |
| styles.xml | 主题 `b`（亮色）与 `c`（暗色）各新增 1 个主题项：新 attr（对应 7.5.0 的 `item name="f"`）指向新增的半透明圆角背景 drawable（亮色 `#20808080` 圆角、暗色 `#40808080` 圆角，dimen `ae` 圆角半径）；其余 180+ 条样式一致（差异均为混淆名错位） |
| drawables.xml | 资源文件映射 52 → 50 条（drawable 文件净减 2 个） |
| public.xml | 资源 ID 全表重排，无类型增减 |

### 4.3 drawable / mipmap / layout / raw / xml

- 位图（png）：
  - 7.4.0 独有内容 3 张（`drawable-xxxhdpi` 下 88×88 位图，原 `e3/ct/dv`），7.5.0 独有内容 2 张（`c3/c9`，88×88）——底部操作栏图标从 3 枚改为 2 枚（翻译按钮等图标重绘/精简）；其余全部 png 内容一致（含 `mipmap-xxhdpi/ic_launcher.png` 逐字节相同）。
  - `mipmap-anydpi-v26/ic_launcher.xml`：foreground/monochrome/background 引用结构一致（仅内部引用名错位），图标未更换。
- 布局（layout 40 → 39 个，净减 1 个）：`layout/t.xml`（网页底部操作/查找面板）整体重写：
  - 7.4.0：EditText + 图标按钮（ImageView × 3，含翻译按钮 `@string/aw`）+ ProgressBar；
  - 7.5.0：新增标题 TextView、`textIsSelectable` 可选中文字区（ScrollView 内，配合自由复制）、CheckBox（记忆选择，如自动翻译）、三个文字按钮（TextView，替代原图标按钮）、`mark.via.common.widget.MaxHeightLayout` 包裹的 ListView 候选列表。
  - 其余 39 个布局内容一致（混淆 id 名错位除外）。
- `raw/a.xml`：内容一致。
- `xml/`（9 个配置）：
  - `xml/c.xml`（FileProvider 路径）**新增 2 个 cache-path**：`download_cache → download/`、`upload_photos → uploads/`（为 Blob 下载缓存与图片上传/复制分享供文件）。
  - 其余 8 个（a/b/d/e/f/g/h/i）内容一致（g/h/i 仅内部引用名错位）。
- 图标规范提醒：全部图标资源字节未动（两版均无图标重采样）。

---

## 五、代码（sources）差异

### 5.1 总体

- 总类文件 4200 → 4360（+160）；增长集中在：mark 主包 +60、com.tuyafeng +29、kotlin stdlib +50、org +14、androidx +4。
- 顶层混淆包两版整体错位重排（如 `f2→g2`、`z8→x8`、`x→y`），不计入差异。

### 5.2 全新功能模块（7.5.0 新增）

**1) 设置内搜索（43 个相关类）**
- 新包 `mark.via.settings.search`：`SettingsSearchLocator`（搜索定位 + 高亮动画框架：定位 RecyclerView 目标项、圆角矩形高亮、滚动动画）、`a/b/c/g/h` 等辅助类。
- 内置中文拼音检索（如「长按→CHANG AN」首拼音节匹配表），支持对设置项标题/关键词做全文匹配与跳转定位。
- 配套字符串：设置分区标题（`手势`、`工具栏`、`显示模式`、`搜索位置`、`地址栏` 等）。

**2) 视频播放器手势引擎**
- 新增 `mark.via.data.preference.VideoGesture` 枚举：`SEEK(滑动快进快退)/HOLD(长按倍速)/VOLUME(音量调节)/BRIGHTNESS(亮度调节)`，位标志可组合。
- 新增 `mark.via.browser.sd`：完整的页面视频定位与控制 JS 注入引擎——跨 iframe/全屏容器自动探测"最佳视频元素"（按可见面积加权、过滤 id/class 含 game 的元素）、MutationObserver 跟踪视频变化、`window.__VIA_VIDEO` 命令通道（seek/hold/rate/toggle/lock）、`via2.postMessage(action 116)` 向客户端上报播放状态（时长/倍速/分辨率/暂停态/全屏态）；另有全局媒体暂停/恢复 JS。
- 相关：`u9/k`、`u9/i`、`hb/c8`、`com.tuyafeng.support.widget.a0` 等手势处理与提示 UI（倍速提示等）。

**3) 悬浮球**
- 新增 `mark.via.settings.helper.FabPreferenceViewDelegate` + 设置页 `hb/v4`：悬浮球开关、四方向拖动动作配置（`向上/向下/向左/向右拖动悬浮球可设置对应动作`）。
- 新增通用控件 `mark.via.common.widget.p1`（动画展开/收起的悬浮菜单容器）、`q1`（Matrix 缩放可拖动 ImageView）；主题新增半透明圆角背景 drawable（见 4.2）。

**4) 网页翻译重构为内置引擎**
- 7.4.0：菜单跳转式——`百度/谷歌/谷歌页内/谷歌文本/微软/拾穗` 等外部翻译。
- 7.5.0：整页翻译引擎（翻译源 `百度翻译/谷歌翻译` 双选），支持：整页翻译、双语对照、仅译文、恢复原文、自动翻译该网站（站点记忆）、翻译进度与失败提示、连续 5 次 HTTP 失败自动暂停并可手动恢复、翻译源连通性测试、独立翻译设置页（`翻译设置`/`打开翻译设置`）。

**5) `com.tuyafeng.wormhole` 新 Kotlin 模块（7.4.0 无此包）**
- `UserAgentPreset`：UA 预设枚举化（默认/安卓手机/安卓平板/Windows Chrome/IE/Mac Chrome/iPhone/iPad/塞班，Chrome 148、iOS 18.5 字串与 7.4.0 相同——属重构非内容更新）。
- `AndroidBookmarkHtml`：书签 HTML 导入/导出（Kotlin 重写，407 行）。
- `AndroidPasswordCsv`：密码 CSV 导入解析（配套 7.4.0 已有的密码导出）。
- `ScriptRules`：用户脚本规则解析/编译（Kotlin 重写）。
- `AdMarkingBridge`（LEGACY/FRAME/WEBKIT）、`HttpTextEncoding`（UTF8/GB2312）。

**6) 广告拦截匹配库**
- 新增 `org.ahocorasick.interval`（Aho-Corasick 区间树：IntervalNode 等）+ `dc` 匹配辅助类（区间树构建、重叠消除排序）——规则匹配加速用库（静态引用少，可能供规则引擎后续/动态使用）。

### 5.3 主流程重构（mark.via.browser 新增控制器层）

7.5.0 把原先集中于浏览器 Fragment 的职责拆分为显式命名控制器（7.4.0 中对应逻辑混在混淆类内）：
- `FreeSelectController`：自由复制/页面文字自由选择（结合布局新增的 textIsSelectable 区域）。
- `ReadModeController`、`ReadAloudController`：阅读模式、朗读（朗读功能 7.4.0 已有 `ReadAloudService/ReadAloudReceiver`，此处为控制器化重构）。
- `PassController`：密码填充（新增按站点 `为 %1$s 填充密码` 的匹配列表 UI）。
- `PageImageActions`：页面图片操作（复制图片到剪贴板/相册、`已复制图片` 反馈）。
- `DownloadController`：下载交互（含 APK 包安装确认、外部下载器回调链路）。
- `q9`：Blob 下载器（blob: URL 分块传输协议 + 页面切换检测 + 完整错误反馈，对应新增的 8 条 Blob 字符串）。
- 新增 47 个混淆命名的浏览器辅助类（a0、a6、ab…zc），多与翻译/手势/底部面板相关。

### 5.4 下载模块

- 外部下载器检测清单 14 → 16 个：新增 `com.xychr.ghostdownloader`（幽灵下载器）、`io.github.bileizhen.leifetch`（雷风下载）；原有 ADM/1DM/FDM/Gopeed/Aria2/Tachibana/Vanda/AB Download Manager/FluxDown 等保持。
- 下载包 `mark.via.download` 类重组（7.4.0 的 a/b/b1/c…z1 → 7.5.0 的 a2/b2/c2/d2/g2/h2/i2/j2/i/k/l/n/o/p/w/m1/o1/t1/u1 等），配合 `DownloadController` 与 Blob 反馈链路。
- FileProvider 新增 `download/`、`uploads/` 两个缓存路径（见 4.3）。
- `下载管理` 字符串更名 `下载器`。

### 5.5 工具栏自定义

- 长按/滑动动作设置提示文案更新：`点击下列按钮来设置它的长按事件，长按查看它的事件…` → `点击设置长按动作，长按查看，滑动设置滑动动作`（明确支持滑动动作）。
- 新增 `展开%1$s / 收起%1$s`（工具栏按钮组展开收起态标签）。
- 7.4.0 的 `ToolbarsViewDelegate` → 7.5.0 重构为 `FabPreferenceViewDelegate` 等设置代理体系。

### 5.6 支持库（com.tuyafeng.support）

- 23 → 52 个类：新增 `utils/FragmentUtils` 及大量 utils/widget 辅助类（a…x），配合控制器化重构；widget 包 v/w/x/y/z → b0/c0/d0/e0/f0 重排替换。

### 5.7 依赖库变化

- kotlin stdlib 内嵌部分 +50 类（新增 `text`、`enums`、`collections/builders`、`coroutines/intrinsics`）——wormhole 等 Kotlin 代码引入。
- org 包 +14：新增 `org.ahocorasick`（见 5.2-6）。
- androidx +4、com +29：随新功能带入的支持类。
- okhttp3/okio/io/commonmark/simpleframework/chromium 等包保持存在，无版本级更换迹象。

### 5.8 移除项

- `mark.via.common.SoftInputAssistObserver`（软键盘观察辅助）在 7.5.0 中移除。
- `mark.via.download` 旧一批混淆类（a/b/b1/c/d/e/f/i1/j1/p1…z1 共 20 个）被新结构取代。
- `support/widget` 旧 v/w/x/y/z 5 类被 b0…f0 取代。

---

## 六、功能级差异总表（结论速览）

| 功能域 | 7.4.0 | 7.5.0 |
|---|---|---|
| 网页翻译 | 外部翻译菜单（百度/谷歌页内/谷歌文本/微软/拾穗跳转） | 内置整页翻译引擎：百度/谷歌双翻译源、双语/仅译文、自动翻译该站、连通性测试、失败暂停恢复、独立设置页；移除微软/拾穗/谷歌页内/文本翻译 |
| 视频手势 | 仅「启用视频播放器手势」开关字符串（无引擎） | 完整引擎：跨 iframe 视频探测、滑动快进快退、长按倍速、音量/亮度调节、倍速提示、四方向动作可配置 |
| 悬浮球 | 无 | 全新：悬浮球 + 四方向拖动自定义动作 + 动画菜单控件 |
| 设置搜索 | 无 | 全新：设置内搜索（拼音匹配、定位高亮、跳转） |
| 自由复制 | 无 | 全新：页面自由选择文本（FreeSelectController + textIsSelectable 面板） |
| 图片操作 | 常规长按菜单 | 新增复制图片（复制到剪贴板/相册）与 `已复制图片` 反馈 |
| Blob 下载 | 有 Blob 下载基础链路 | 传输协议强化：分块传输、页面变化中断检测、8 类失败原因提示 |
| 密码 | 密码导入/导出/填充已有 | 新增按站点匹配填充（为 %1$s 填充密码） |
| 用户脚本 | @match/@include/@exclude/@run-at/@grant 等 | 新增 `@noframes` 标记（仅顶层页面运行）；其余不变 |
| UA 预设 | 预设清单（Chrome 148 等） | 重构为 UserAgentPreset 枚举，UA 内容不变；设置项显示 `浏览器标识（%1$s）` |
| 外部下载器 | 14 个（ADM/1DM/FDM/Gopeed/Aria2/Tachibana/Vanda/ABDM/FluxDown…） | 16 个：+幽灵下载器、+雷风下载 |
| 广告拦截 | simple.txt 内置规则 + 自研匹配 | 内置规则 +1 条白名单；新增 Aho-Corasick 区间树匹配库 |
| 工具栏 | 长按动作自定义 | 长按 + 滑动动作自定义（提示与实现更新）、展开/收起标签 |
| 底部操作面板 | EditText + 3 图标按钮（含翻译） | 重写：标题、可选中文本区、CheckBox、3 文字按钮 |
| FileProvider | paths 基础项 | +download/、+uploads/ 缓存路径 |
| 查询可见性 | queries 包 18 个 + 3 intent | +雷风下载、+幽灵下载器、+IMAGE_CAPTURE intent |
| 权限/组件 | — | 完全不变 |
| 图标/启动图 | — | 未更换（ic_launcher 逐字节相同；底部栏 3 图标→2 图标重绘） |
| 内置规则 assets | simple.txt | +1 条 merriam-webster gtm.js 白名单 |

---

*依据：`via_v7.4.0反编译产物/`（含 resources_全量解码）与 `via_v7.5.0反编译产物/`（res/sources）逐文件内容比对；混淆名错位类纯重命名未列为差异。*
