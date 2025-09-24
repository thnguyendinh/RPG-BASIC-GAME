# 🎮 RPG Game Java

Một game nhập vai đơn giản được viết bằng Java với hệ thống chiến đấu, cửa hàng và lưu game.

## ✨ Tính năng

- 🎯 **Hệ thống chiến đấu** - Đánh quái vật, lên cấp, nhận kinh nghiệm
- 🏪 **Cửa hàng** - Mua bán vật phẩm, thuốc hồi máu
- 💾 **Lưu/Load game** - Hệ thống lưu game toàn diện
- 🎒 **Túi đồ** - Quản lý vật phẩm với giới hạn slot
- ⚔️ **Quái vật đa dạng** - Thường, Hiếm, Elite, Boss
- 🎁 **Sự kiện ngẫu nhiên** - Tìm vật phẩm, rương báu

## 🚀 Cách chạy game

### Yêu cầu hệ thống
- Java JDK 8+
- Windows/Linux/macOS

### Compile và chạy
```bash
# Clone repository
git clone https://github.com/yourusername/rpg-game-java.git
cd rpg-game-java/src

# Compile tất cả file
javac Item.java UI.java Player.java Enemy.java Shop.java GameSaveData.java SaveSystem.java GameLogic.java Main.java

# Chạy game
java Main
```

### Hoặc dùng file batch (Windows)
```bash
# Chạy file compile và run tự động
RUN.bat
```

## 🎮 Hướng dẫn chơi

1. **Tạo nhân vật** - Nhập tên nhân vật khi bắt đầu
2. **Đi phiêu lưu** - Gặp quái vật, tìm vật phẩm ngẫu nhiên
3. **Chiến đấu** - Tấn công, dùng vật phẩm, hoặc chạy trốn
4. **Lên cấp** - Tăng chỉ số khi đủ kinh nghiệm
5. **Vào cửa hàng** - Mua vật phẩm hồi máu và dụng cụ
6. **Lưu game** - Lưu tiến trình để chơi tiếp sau

## 📁 Cấu trúc project

```
src/
├── Main.java          # Lớp chính khởi chạy game
├── Player.java        # Quản lý nhân vật người chơi
├── Enemy.java         # Quái vật với độ hiếm khác nhau
├── GameLogic.java     # Logic game chính
├── Item.java          # Vật phẩm trong game
├── Shop.java          # Hệ thống cửa hàng
├── SaveSystem.java    # Lưu và load game
├── GameSaveData.java  # Dữ liệu lưu game
└── UI.java            # Giao diện người dùng
```

## 🛠️ Công nghệ sử dụng

- **Java Core** - Ngôn ngữ lập trình chính
- **OOP** - Lập trình hướng đối tượng
- **File I/O** - Lưu trữ dữ liệu game
- **Collections** - Quản lý danh sách vật phẩm

## 👥 Đóng góp

Mọi đóng góp đều được chào đón! Hãy:
1. Fork project
2. Tạo branch mới (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to branch (`git push origin feature/AmazingFeature`)
5. Tạo Pull Request

## 📄 License

Distributed under the MIT License. See `LICENSE` for more information.

## 📞 Liên hệ

Telegram: @thnguyendinh
---

⭐️ Star project nếu bạn thấy hữu ích!