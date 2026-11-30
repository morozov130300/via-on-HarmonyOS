## Context

全项目存在两套弹窗样式。用户已确认：所有居中模态弹窗统一对齐「原版 7.4.0 卡片样式」（= 设置-通用-清除数据弹窗当前样式），依据反编译资源（layout `u.xml` + drawable `t/u` + dimen ae=18dp + colors m/n/o）：白底 `dialog_bg`、圆角 18、1dp 描边 `#30808080`、蒙层 0.4、标题 16sp 加粗、正文/条目 14sp、按钮 14sp 蓝字 `#6F8DE1` 右对齐、按下灰底圆角。锚定菜单、底部面板不在范围内。

## 改动

### 1. 共享组件（一处改、150+ 调用点生效）
- `entry/src/main/ets/components/ViaConfirmDialog.ets`：`showViaConfirm` 的 `openCustomDialog` 补 `maskColor: 'rgba(0,0,0,0.4)'`，与设置页一致。卡片本体已达标，不动。
- `UiaDialogButton`、`UiaDialogCard`、`ViaDialogCard` 已符合基准，不动。

### 2. MenuSheet.ets 全部自绘弹窗重做卡片（重点偏离区）
文件 `entry/src/main/ets/components/MenuSheet.ets` 内约 10 个弹窗（UaDialog、FontSizeDialog、ClearDataDialog、ImageModeDialog、DlManagerDialog、ReportDialog、OrientationDialog、AddHomeFavDialog、AddBookmarkDialog 等）：现为全宽 `menu_bg`/圆角20/阴影/无描边/蒙层0.2/17、15 字号/自绘文字按钮。统一改为基准卡片：
- 卡片：`.width(computeDialogWidthVp())`（MenuSheet 已 import ViaDialogCard，可直接用该函数）、`padding({top:12,bottom:12})`、`dialog_bg`、`borderRadius(18)`、`border({width:1, color:dialog_border})`，去掉 shadow；
- 蒙层：`rgba(0,0,0,0.2)` → `rgba(0,0,0,0.4)`；
- 标题 16 Bold、左右 margin 16；条目/正文 14sp、行 padding left/right 16 top/bottom 12；多选圈 16、strokeWidth 2；
- 底部按钮统一换 `UiaDialogButton`（蓝字 14、右对齐）。

### 3. 全项目剩余居中弹窗扫尾（统一字体/底色偏差）
对以下文件中 dialog_bg 自绘卡片逐个核对，凡 15/17 字号、radius 20、menu_bg、无描边、自绘文字按钮者改为基准数值并换 `UiaDialogButton`：
`AiPanel.ets`、`TabWeb.ets`、`TranslatePanel.ets`、`ReadAloudPanel.ets`、`SearchEngineDialog.ets`、`BookmarkPickerDialog.ets`、`RulesPage.ets`、`SettingsGeneralPage.ets`、`SettingsSearchPage.ets`、`SettingsToolbarPage.ets`、`UserScriptsPage.ets`、`SettingsCustomPage.ets`、`SettingsAdvancedPage.ets` 等中所有居中弹窗。
（HistoryPage `ClearGroupsMenu` 锚定菜单、MenuSheet 主面板、TabPanel 等底部/锚定浮层不动。）

### 4. 版本号
`AppScope/app.json5`：versionCode 75000010 → 75000011（不覆盖用户未提交的其他改动）。

## 收尾
- devecocli 编译通过后报告；不做真机验证（由用户进行）。
- 会话改名（计划模式拦截未成，执行阶段补一次改名「全部弹窗对齐原版卡片」）。