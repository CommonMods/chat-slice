[English](../README.md) · Français

# Chat Slice

Ouvrez le chat, sélectionnez du texte à la souris et appuyez sur Ctrl + C. Un double clic sélectionne un mot. Sur Mac, utilisez la touche Commande.

![Chat Slice](./preview.png)

## Utilisation

Lancez une recherche avec Ctrl + F et passez au résultat suivant avec Entrée. Le mod crée un fichier d’historique uniquement à votre demande.

## Compilation et tests

En développement. Aucun fichier n’est encore publié. Installez le mod côté client. Avec Fabric, ajoutez la version de Fabric API qui correspond à votre jeu.

Minecraft Java Edition 1.20.1 (Fabric, Forge) · 1.21.1, 1.21.11, 26.1.2, 26.2, 26.3, 26.4, 26.4.1 (Fabric, NeoForge)

[Fabric API](https://www.curseforge.com/minecraft/mc-mods/fabric-api) · [Gradle](testing.md)

```sh
./gradlew check
./gradlew -p loaders/fabric -Pmc=1.20.1 build
```

[Signaler un problème](https://github.com/CommonMods/chat-slice/issues) · [MIT](../LICENSE) · [CommonMods](https://github.com/CommonMods)
