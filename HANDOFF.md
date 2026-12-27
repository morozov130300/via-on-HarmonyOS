# 7.7.0 真机调试与 PiP 验证交接

> 更新于：2026-12-27
> 已成功调试设备：Mate X7，HDC 目标 `10.82.231.201:64685`

## 1. 当前总目标与验收标准

完成 HarmonyOS NEXT API 26 上 Uia 7.7.0 的真机调试和网页视频画中画验证。调试验收标准是编译成功、覆盖安装成功并启动 `cn.edu.whut.uia`。PiP 验收标准是确认进入和退出、系统控制条播放/暂停及快进/快退、退出后网页播放与 `VideoOverlayState.pictureInPictureActive` 恢复。

## 2. 已完成改动清单

- 本次没有修改源码。
- 已删除根目录无后续用途的 PiP 诊断快照 `uia_layout*.json`、`pip_layout_window.json`、`pip_overlay_layout.json`、`pip_screen_*.png` 和 `uia_screen.png`。
- 已删除 `_qq_task_20261225_7` 中的两张临时图片和空的 `.diag` 目录。
- 已更新本文件以记录本次调试和清理结果。
- 7.7.0 功能对齐改动此前已由提交 `bc2e9648 feat: 完成 Via 7.7.0 功能对齐` 推送到 `origin/main`。

## 3. 已运行验证与真实结果

- 连接地址纠正为 `AGENTS.md` 中登记的手机地址 `10.82.231.201:64685`。该地址 `hdc tconn` 返回 `Connect OK`。
- `10.79.231.117:64685` 和 `192.168.3.4:64685` 仍返回 `Connect failed`。本次调试使用成功连接的 `10.82.231.201:64685`。
- `devecocli build` 通过，结果为 `BUILD SUCCESSFUL`。
- 构建产物为 `entry/build/default/outputs/default/entry-default-signed.hap`，文件大小约 12 MB。
- `hdc -t 10.82.231.201:64685 install -r entry/build/default/outputs/default/entry-default-signed.hap` 返回 `install bundle successfully`。
- `hdc -t 10.82.231.201:64685 shell aa start -a EntryAbility -b cn.edu.whut.uia` 返回 `start ability successfully.`
- 未卸载应用，未清除用户数据。调试启动完成后未代替用户继续点击或截图验证。
- 之前的 PiP 入口验证已确认可进入系统小窗，视频 HLS 地址为 `https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8`。系统控制条和退出路径仍未完成。

## 4. 未完成事项与下一步第一条指令

如果继续真机验证，先确认成功设备仍在线，再从当前应用状态进入网页视频 PiP，测试系统控制条暂停/播放、快进/快退，以及恢复网页和关闭 PiP 两种退出方式。记录 AVSession 状态、播放位置、PiP 窗口是否消失和 `VideoOverlayState.pictureInPictureActive` 是否复位。

下一步第一条指令：

```powershell
hdc list targets -v
hdc -t 10.82.231.201:64685 shell aa start -a EntryAbility -b cn.edu.whut.uia
```

若只需继续调试，修改源码后先运行 `devecocli build`，再使用同一目标执行 `hdc install -r` 并启动。

## 5. 关键约束与已排雷结论

- 手机地址以 `AGENTS.md` 为准，之前的 `192.168.3.201` 和 `192.168.3.117` 写法是错误地址。
- 调试流程必须先编译，再 `hdc install -r` 覆盖安装，最后启动应用。
- 禁止卸载应用和清除用户数据。
- 真机调试启动完成后立即报告并停止，不自动追加交互验证。
- 连接多个设备时，每个 `hdc tconn` 必须使用独立命令。
- 诊断快照和截图属于临时文件，使用后立即清理。
- `AGENTS.md` 当前显示为工作区修改，本次没有写入该文件，继续保留。
- 当前工作区的诊断快照删除会在 `git status` 中显示为 `D`，不要自动恢复。
