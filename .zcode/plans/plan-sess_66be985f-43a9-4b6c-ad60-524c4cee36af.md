# 搜索设置项功能对齐原版 7.5.0

## Context
鸿蒙侧已有设置内搜索（`entry/src/main/ets/view/SettingsPage.ets:74` 顶部搜索框 + `entry/src/main/ets/common/SettingsSearchIndex.ets` 集中索引），但与原版 7.5.0 的实现（7.4.0 无此功能）存在差距。用户确认**全量对齐**：面包屑副标题、关键词+多词 AND 匹配、拼音匹配（全拼/首字母/多音字）、点击定位+1800ms 高亮、索引按原版 294 条逐条核对补全、返回键优先清空搜索词。

## 原版对照要点（已探明）
- 索引在代码硬编码（48 个 provider，约 294 条），条目 = uniqueId / title / 面包屑数组 / 目标页 / bundle / targetId / keywords
- 匹配：空白分词后逐 token 全命中（AND）；中文转拼音，支持全拼/首字母/多音字（长按→CHANG AN、调试→TIAO SHI 等）
- 结果行 = 标题 + `TextUtils.join(" → ", 面包屑)`
- 点击跳目标页带 `settings_search_target`，目标页滚动定位该行 + 圆角矩形高亮（1800ms，alpha 85→25→85→0，圆角 18dp，主题色亮 #617ac1 / 暗 #6f8de1），`settings_search_consumed` 防重复
- 二级定位：定制页按 `settings_search_section` 选中 RadioGroup 分区后向子页透传；同步页按 `settings_search_sync_mode` 选 WebDAV/云同步 tab
- 搜索词/滚动位置在返回后保留；返回键非空时先清空搜索词

## 实施步骤

### 1. 索引数据层重构 — `common/SettingsSearchIndex.ets`
- `SettingsIndexEntry` 扩展：`crumbs: ResourceStr[]`（面包屑）、`keywords: string[]`（额外关键词）、`targetId: string`（条目定位 id，形如 `settingsGeneral_26`）
- 对照原版 48 个 provider（`via_v7.5.0反编译产物/sources/hb/b4.java`、`l7.java` 等）逐条核对现有 22 组函数：补缺条目、补每条的 keywords（含别名如 "UA"/"user agent"/"浏览器标识"、数组选项值，对应 `arrays.xml` array `d` 等）、补面包屑（通用/定制/隐私/高级/脚本/实验/关于/网站设定→各子页/广告拦截/工具栏设置/夜间模式/阅读模式/搜索工具栏/同步等层级）
- 跳转 route/params 机制保持现状（permissionPage kind 参数等）

### 2. 匹配层增强 — 同文件
- 新增拼音工具：从原版 TinyPinyin 变体（`mark/via/settings/search/a.java` + `a1.c` 码表）提取拼音码表与多音字词典，转成 ArkTS 数据文件（含全拼/首字母 + 多音字词典：长按/调试/弹出/收藏/隐藏/重置等），非 zh 环境剔除含中文 keywords
- `searchSettingsEntries` 重写：查询按空白分词，每个 token 对 label/desc/keywords 及其拼音形式（含首字母）全命中才收录

### 3. 结果行面包屑 — `view/SettingsPage.ets`
- 搜索结果行副标题改为面包屑 `join(" → ")`（替换现 rowValue=desc；desc 仍参与匹配）
- 返回键对齐：`NavDestination.onBackPressed` 中搜索词非空则清空并 return true
- 返回本页时保留搜索词与搜索滚动位置（与原版 settings_query / settings_search_scroll 一致；现有实现词已保留，确认滚动位置不被重置）

### 4. 点击定位+高亮
- `SettingRows.ets`：`SettingNavRow`/`SettingCheckRow`/`SettingRadioRow` 增加可选 `searchId` 参数，设置在行容器 `.id(searchId)` 上
- 各设置子页（`SettingsGeneralPage.ets` 等全部涉及页）给被索引的行传 `searchId`（与索引 targetId 一一对应）；`SettingsGeneralPage.ets`（1508 行）覆盖条目最多
- 新增 `common/SettingsSearchLocator.ets`：目标页 onReady 时从 params 解析 `settings_search_target`（沿用现有 params JSON 传递方式，加 `consumed` 标记防重复）；按行 id 用 `getComponentUtils().getRectangleById()` 测量行位置，`Scroll`/`Scroller.scrollTo` 滚动定位，再在该位置覆盖圆角矩形 Overlay，animateTo 做 1800ms alpha 85→25→85→0 渐隐后移除；颜色亮 #617ac1 / 暗 #6f8de1 按当前主题
- 定制页 `SettingsCustomPage.ets` 支持 section 参数先切分区再向子页透传；同步页按 mode 选 tab 后透传
- 已有 `entry.params` JSON 机制复用，不动路由注册

### 5. 版本号
`AppScope/app.json5`（当前有未提交改动）：功能迭代 +1 → `74600019`，`versionName` 同步修改

### 6. 编译
devecocli 全量编译通过后报告即停；不做真机操作，验证由用户进行。

## 验证
- 编译通过
- 用户真机自验：搜索"yonghuagent"/"浏览器标识"命中浏览器标识；多词"下载 目录"命中；点击结果跳目标页定位高亮；返回键先清词；英文环境含中文关键词不干扰
