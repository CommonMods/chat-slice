[English](../README.md) · Deutsch

# Chat Slice

Öffne den Chat, markiere Text mit der Maus und drücke Strg + C. Ein Doppelklick markiert ein Wort. Auf dem Mac verwendest du die Befehlstaste.

![Chat Slice](./preview.png)

## Bedienung

Strg + F öffnet die Suche. Mit der Eingabetaste springst du zum nächsten Treffer. Die Mod speichert den Verlauf nur auf Wunsch in einer Datei.

## Bauen und testen

In Entwicklung. Es gibt noch keine veröffentlichten Dateien. Installiere die Mod auf dem Client. Für Fabric brauchst du auch die zur Spielversion passende Fabric API.

Minecraft Java Edition 1.20.1 (Fabric, Forge) · 1.21.1, 1.21.11, 26.1.2, 26.2, 26.3, 26.4, 26.4.1 (Fabric, NeoForge)

[Fabric API](https://www.curseforge.com/minecraft/mc-mods/fabric-api) · [Gradle](testing.md)

```sh
./gradlew check
./gradlew -p loaders/fabric -Pmc=1.20.1 build
```

[Fehler melden](https://github.com/CommonMods/chat-slice/issues) · [MIT](../LICENSE) · [CommonMods](https://github.com/CommonMods)
