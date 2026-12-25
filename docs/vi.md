[English](../README.md) · Tiếng Việt

# Chat Slice

Mở khung trò chuyện, kéo để chọn chữ rồi nhấn Ctrl + C. Nhấp đúp để chọn một từ. Trên Mac, dùng phím Command.

![Chat Slice](./preview.png)

## Cách dùng

Nhấn Ctrl + F để tìm kiếm và Enter để đến kết quả tiếp theo. Mod chỉ tạo tệp lịch sử khi bạn chọn lưu.

## Biên dịch và kiểm thử

Đang phát triển. Chưa có bản phát hành. Cài trên máy người chơi. Nếu dùng Fabric, hãy cài thêm Fabric API đúng phiên bản trò chơi.

Minecraft Java Edition 1.20.1 (Fabric, Forge) · 1.21.1, 1.21.11, 26.1.2, 26.2, 26.3, 26.4, 26.4.1 (Fabric, NeoForge)

[Fabric API](https://www.curseforge.com/minecraft/mc-mods/fabric-api) · [Gradle](testing.md)

```sh
./gradlew check
./gradlew -p loaders/fabric -Pmc=1.20.1 build
```

[Báo lỗi](https://github.com/CommonMods/chat-slice/issues) · [MIT](../LICENSE) · [CommonMods](https://github.com/CommonMods)
