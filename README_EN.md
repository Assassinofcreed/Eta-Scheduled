# Eta-Scheduled

[简体中文](README.md) | **English**

This personal fork of [Mangi-11/Eta 4.0.2](https://github.com/Mangi-11/Eta/tree/2e2b81f55d920a92bc48d6b99aa6991eeaefd9ac) changes how scheduled tasks run on a locked phone, how you follow up on results, and how progress notifications appear.

## Scheduled tasks on a locked phone

When a task needs to interact with an app, Eta checks whether it can use an isolated virtual display. If it cannot create the display, verify isolation, or wake the display, it defers the interaction and explains why. Unlock the phone and tap the reminder to run the task.

Open a scheduled task’s conversation to ask a follow-up in the same thread. For example, after reading a daily report, ask “What was the second item based on?” to keep the context of that run.

## New chats and notifications

- **New chats** can use a preset model and reasoning effort. If the selected model is unavailable, Eta falls back to the current default model.
- **Live Updates** can be switched off with `/fluid off`. Progress and completion alerts still appear as regular notifications. Use `/fluid on` to restore Live Updates.

The app handles these commands locally without calling a model.

| Command | Action |
| --- | --- |
| `/new` or `/clear` | Start a new chat and keep the previous conversation |
| `/rename name` | Rename the current chat |
| `/status` | Show the message count and notification mode |
| `/help` | List all commands |

## Using this fork

Upstream APKs do not include this patch. Build from this repository with `./gradlew assembleDebug` or `.\gradlew.bat assembleDebug` on Windows. Locked virtual displays require a root or LSPosed backend and a system that supports display isolation.

**Privacy** The model provider you configure receives task context, images and tool results. Grant only the permissions you need.

[Upstream features and permissions](https://github.com/Mangi-11/Eta/blob/2e2b81f55d920a92bc48d6b99aa6991eeaefd9ac/README_EN.md) · [Fork changes](https://github.com/Assassinofcreed/Eta-Scheduled/commit/d30e247f0833cb41270ce6e63019699f9ff38ecb)

## References and Acknowledgements

- [Pi Coding Agent](https://github.com/earendil-works/pi): the main reference for Eta's agent runtime, including the agent loop, tool calling, steering, and transcript state management.
- [OmniBot](https://github.com/omnimind-ai/OmniBot): a reference project for AI agents on Android.
- [libxposed API](https://github.com/libxposed/api): the modern Xposed API.
- [Miuix](https://github.com/compose-miuix-ui/miuix): UI component library.

## License

Copyright © 2026 [蛮吉 (Mangi-11)](https://github.com/Mangi-11)

This project is open source under GPL-3.0; see [LICENSE](LICENSE) for details.

<sub>Community: <a href="https://linux.do">LINUX DO</a></sub>
