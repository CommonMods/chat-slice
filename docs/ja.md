[English](../README.md) · 日本語

# Chat Slice

チャットを開き、文字をドラッグして Ctrl + C でコピーします。ダブルクリックで単語を選択できます。Mac では Command を使います。

![Chat Slice](./preview.png)

## 使い方

Ctrl + F で検索し、Enter で次の一致箇所に移動します。チャットを保存した場合だけ、専用の履歴ファイルを作成します。

## ビルドと動作確認

開発版です。公開用ファイルはまだ配布していません。 クライアント側に導入します。Fabric では対象バージョンの Fabric API も必要です。

Minecraft Java Edition 1.20.1 (Fabric, Forge) · 1.21.1, 1.21.11, 26.1.2, 26.2, 26.3, 26.4, 26.4.1 (Fabric, NeoForge)

[Fabric API](https://www.curseforge.com/minecraft/mc-mods/fabric-api) · [Gradle](testing.md)

```sh
./gradlew check
./gradlew -p loaders/fabric -Pmc=1.20.1 build
```

[不具合を報告](https://github.com/CommonMods/chat-slice/issues) · [MIT](../LICENSE) · [CommonMods](https://github.com/CommonMods)
