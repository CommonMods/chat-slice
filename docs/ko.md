[English](../README.md) · 한국어

# Chat Slice

채팅을 열고 글자를 드래그한 뒤 Ctrl + C로 복사하세요. 단어를 선택하려면 두 번 클릭하세요. Mac에서는 Command 키를 사용하세요.

![Chat Slice](./preview.png)

## 사용 방법

Ctrl + F로 검색하고 Enter로 다음 결과를 확인하세요. 직접 저장할 때만 별도의 채팅 기록 파일을 만듭니다.

## 빌드 및 테스트

개발 중이며 아직 배포 파일이 없습니다. 클라이언트에 설치하세요. Fabric을 사용한다면 게임 버전에 맞는 Fabric API도 설치하세요.

Minecraft Java Edition 1.20.1 (Fabric, Forge) · 1.21.1, 1.21.11, 26.1.2, 26.2, 26.3, 26.4, 26.4.1 (Fabric, NeoForge)

[Fabric API](https://www.curseforge.com/minecraft/mc-mods/fabric-api) · [Gradle](testing.md)

```sh
./gradlew check
./gradlew -p loaders/fabric -Pmc=1.20.1 build
```

[문제 신고](https://github.com/CommonMods/chat-slice/issues) · [MIT](../LICENSE) · [CommonMods](https://github.com/CommonMods)
