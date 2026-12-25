[English](../README.md) · 简体中文

# Chat Slice

打开聊天栏，拖动选择文字，然后按 Ctrl + C 复制。双击可以选中单词。Mac 用户请使用 Command 键。

![Chat Slice](./preview.png)

## 使用方法

按 Ctrl + F 搜索，按回车跳到下一条结果。只有主动保存时，模组才会创建聊天记录文件。

## 构建与测试

开发中，暂未发布安装包。 在客户端安装。使用 Fabric 时，还需安装与游戏版本匹配的 Fabric API。

Minecraft Java Edition 1.20.1 (Fabric, Forge) · 1.21.1, 1.21.11, 26.1.2, 26.2, 26.3, 26.4, 26.4.1 (Fabric, NeoForge)

[Fabric API](https://www.curseforge.com/minecraft/mc-mods/fabric-api) · [Gradle](testing.md)

```sh
./gradlew check
./gradlew -p loaders/fabric -Pmc=1.20.1 build
```

[报告问题](https://github.com/CommonMods/chat-slice/issues) · [MIT](../LICENSE) · [CommonMods](https://github.com/CommonMods)
