---
feature: zip-backup-export
status: draft
---

# Feature Specification: ZIP 备份导出全量对齐

## Overview
修复 Uia 的 ZIP 数据备份导出，使导出档案与 Android Via 7.5.0 的条目、顺序、内容和密码格式互通。确保用户通过系统文件选择器指定保存位置后得到完整、非空的 ZIP，并在 Mate X7 上编译、覆盖安装、启动与检查导出结果。

## User Scenarios & Testing

### User Story 1 - 导出可互通的备份（Priority: P1）
用户选择备份范围并保存后，生成的 ZIP 可由 Android Via 7.5.0 识别，且 Android 导出的同类 ZIP 可保持现有恢复兼容。

Acceptance Scenarios:
1. 给定各类备份数据，用户选择导出后，ZIP 中条目名称、条目顺序及内容与 Android 7.5.0 对应行为一致。
2. 给定密码备份选项，ZIP 中密码元数据与加密数据可按 Android 7.5.0 格式互通。

### User Story 2 - 保存完整 ZIP（Priority: P1）
用户通过系统 Picker 选择目标后，导出文件完整且非零，成功提示仅在写入完成并校验成功后出现。

Acceptance Scenarios:
1. 给定用户选定的目标文件，导出完成后文件大小大于零，且 ZIP 目录及条目可正常读取。
2. 给定目标不可写或写入中断，界面显示失败而不报告成功。

### Edge Cases
- 用户取消 Picker：不生成成功提示。
- 空数据范围：ZIP 仍须为合法且非零的归档。
- 大体积条目或部分写入：需完整写入或明确失败。
- 目标 URI 读写失败：不报告成功。

## Requirements

### Functional Requirements
- **FR-001**：导出条目集合、顺序、内容必须与 Android Via 7.5.0 的对应导出处理一致。
- **FR-002**：密码元数据、密钥派生参数、加密内容与 Android 7.5.0 兼容。
- **FR-003**：通过 Picker URI 保存完整归档，并验证写入长度与目标文件长度。
- **FR-004**：仅在归档成功写入及校验后提示导出成功；任何失败均提示失败。
- **FR-005**：遵循现有用户数据保护要求，不卸载应用、不清除应用数据。
- **FR-006**：仅修改实现此目标所需文件，保留无关未提交修改。

### Key Entities
- **ZIP 备份**：包含备份数据条目、可选密码元数据及加密密码条目的归档。
- **Picker 保存目标**：用户在系统文件选择器中确定的文档 URI。

## Success Criteria
- **SC-001**：Mate X7 上完成一次完整导出，目标文件大小非零，归档可读取且条目符合 Android 7.5.0 格式。
- **SC-002**：至少覆盖一次密码项导出，元数据及密文符合互通格式。
- **SC-003**：写入失败时成功提示次数为零。
- **SC-004**：HarmonyOS 工程构建成功，且调试流程不卸载应用、不清除用户数据。

## Assumptions
- Android Via 7.5.0 的反编译源码是格式和业务行为基准。
- 使用已配置的华为 Mate X7 作为真机调试目标。
- 本任务包含用户明确要求的编译、覆盖安装、启动及导出检查。

## Open Questions
- None.
