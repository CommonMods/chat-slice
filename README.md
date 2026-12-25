<img src="common/src/main/resources/assets/chat_slice/icon.png" width="72" align="right" alt="">

# Chat Slice

Select and copy part of a Minecraft chat message without copying the entire line. Drag across a line wrap or several messages, then search the text already on screen.

[日本語](docs/ja.md) · [Português do Brasil](docs/pt-BR.md) · [Deutsch](docs/de.md) · [Español](docs/es.md) · [Français](docs/fr.md) · [简体中文](docs/zh-CN.md) · [한국어](docs/ko.md) · [Русский](docs/ru.md) · [Tiếng Việt](docs/vi.md)

![Searching Minecraft chat and selecting just the coordinates](docs/demo.gif)

[View a still screenshot](docs/preview.png)

## Keyboard and mouse

| Action | Control |
| --- | --- |
| Select text | Open chat, then drag |
| Select a word | Double-click |
| Copy | Ctrl + C |
| Find | Ctrl + F |
| Next or previous match | Enter or Shift + Enter |
| Close search | Esc |

Use Command instead of Ctrl on macOS. A click without dragging still follows a normal chat link.

**Save chat** writes a single local snapshot to `chat-slice-history.txt` in the game directory. Saving again replaces it. **Delete file** asks for confirmation. This snapshot is separate from Minecraft's own logs. It may contain private messages and server details.

## Installation and development status

| Minecraft Java Edition | Build targets |
| --- | --- |
| 1.20.1 | Fabric, Forge |
| 1.21.1, 1.21.11 | Fabric, NeoForge |
| 26.1.2, 26.2, 26.3 | Fabric, NeoForge |
| 26.4, 26.4.1 | Fabric, NeoForge (beta loader) |

These are development builds. No public release is available yet. A green build confirms compilation and packaging. Check [the test notes](docs/testing.md) before trying a development JAR.

Use an isolated game instance with the matching loader. Place the matching JAR in its `mods` folder. Fabric also requires [Fabric API](https://www.curseforge.com/minecraft/mc-mods/fabric-api) for the same game version. This client mod does not require a server installation. See [Quilt compatibility notes for 1.20.1](docs/testing.md#tested-combinations).

Run `./gradlew check` for unit tests. To build the 1.20.1 Fabric client, run `./gradlew -p loaders/fabric -Pmc=1.20.1 build` with Gradle running on JDK 25 and a JDK 17 toolchain available. On Windows use `gradlew.bat` in place of `./gradlew`. The JAR appears in `loaders/fabric/build/libs`.

## Feedback and license

[Report a problem](https://github.com/CommonMods/chat-slice/issues) with the game version and steps to reproduce it. [Contributions](https://github.com/CommonMods/.github/blob/main/CONTRIBUTING.md) are welcome.

[MIT](LICENSE) · [CommonMods](https://github.com/CommonMods) · Modpacks may include this mod with its license notice.

*Not an official Minecraft product. Not approved by or associated with Mojang or Microsoft.*
