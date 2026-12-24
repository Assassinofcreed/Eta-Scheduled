# Eta-Scheduled

**简体中文** | [English](README_EN.md)

基于 [Mangi-11/Eta 4.0.2](https://github.com/Mangi-11/Eta/tree/2e2b81f55d920a92bc48d6b99aa6991eeaefd9ac) 的个人分支，主要改动集中在锁屏时执行定时任务、任务结束后继续对话，以及控制流体云通知。

## 锁屏时，定时任务怎么执行？

需要操作应用界面的定时任务会先检查虚拟屏能否独立运行。若虚拟屏创建失败、无法确认它与锁屏隔离，或无法唤醒，Eta 会暂停本次界面操作并提示原因。解锁后点按提醒即可执行。

打开定时任务的历史对话，可以在原会话里接着问。例如，看到一份定时生成的日报后，直接追问「第二条的依据是什么？」就能沿用这次任务的上下文。

## 新会话和通知

- **新建对话**可以单独指定默认模型和思考程度。所选模型不可用时，回退到当前默认模型。
- **流体云**可以在聊天框里切换。输入 `/fluid off` 后，任务进度和完成提醒仍会显示在通知栏。输入 `/fluid on` 可恢复流体云模式。

以下命令由客户端直接处理，无需调用模型。

| 命令 | 用途 |
| --- | --- |
| `/new` 或 `/clear` | 新建会话，保留原会话记录 |
| `/rename 名称` | 重命名当前会话 |
| `/status` | 查看消息数和当前通知模式 |
| `/help` | 查看全部命令 |

## 使用这个版本

上游发布的 APK 不包含本分支的改动。要体验这些功能，请在本仓库根目录运行 `./gradlew assembleDebug`（Windows 使用 `.\gradlew.bat assembleDebug`）。锁屏虚拟屏功能需要可用的 Root 或 LSPosed 后端，且系统须支持虚拟屏隔离。

**隐私提示**　任务所需的上下文、图片和工具结果会发送给你配置的模型服务。请按需授予权限。

[上游功能与权限说明](https://github.com/Mangi-11/Eta/blob/2e2b81f55d920a92bc48d6b99aa6991eeaefd9ac/README.md) · [本分支代码改动](https://github.com/Assassinofcreed/Eta-Scheduled/commit/d30e247f0833cb41270ce6e63019699f9ff38ecb)

## 参考与致谢

- [Pi Coding Agent](https://github.com/earendil-works/pi)：Eta Agent Runtime 的核心参考，包括 Agent Loop、Tool Calling、steering 与 transcript 状态管理。
- [OmniBot](https://github.com/omnimind-ai/OmniBot)：Android AI Agent 方向的参考项目。
- [libxposed API](https://github.com/libxposed/api)：现代 Xposed API。
- [Miuix](https://github.com/compose-miuix-ui/miuix)：UI 组件库。

## 许可证

Copyright © 2026 [蛮吉 (Mangi-11)](https://github.com/Mangi-11)

本项目基于 GPL-3.0 开源，详情请参阅 [LICENSE](LICENSE)。

<sub>社区：<a href="https://linux.do">LINUX DO</a></sub>
