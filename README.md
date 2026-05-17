# 🎹 Music Player & Piano Rhythm Game 🎵

[![Java Version](https://img.shields.io/badge/Java-11%2B-blue.svg)](https://www.oracle.com/java/)
[![Framework](https://img.shields.io/badge/UI-Java%20Swing%20%2F%20AWT-orange.svg)](https://docs.oracle.com/javase/tutorial/uiswing/)
[![Architecture](https://img.shields.io/badge/Architecture-Event--Driven%20%2F%20MVC-green.svg)]()

Một ứng dụng trò chơi âm nhạc và nhịp điệu (Rhythm Game) tương tác trực quan được xây dựng trên nền tảng **Java Swing** và **Java AWT**. Dự án sở hữu giao diện đồ họa hiện đại (Modern UI/UX), cơ chế xử lý đa luồng (Multithreading) tối ưu và hệ thống quản lý trạng thái trò chơi linh hoạt trước khi khởi chạy màn chơi chính.

Tài liệu này tập trung phân tích cấu trúc, thiết kế đồ họa nâng cao và logic lập trình của phân vùng trung tâm điều hướng: **Package `main.home`**.

---

## 🚀 Tính Năng Nổi Bật (Package `main.home`)

* **⚡ Hệ thống chuyển cảnh phi trạng thái (`CardLayout`):** Quản lý tập trung các phân cảnh màn hình (`JPanel`) trên một cửa sổ (`JFrame`) duy nhất mà không cần tạo mới hay hủy thực thể, giúp tiết kiệm tối đa tài nguyên RAM và chuyển đổi mượt mà.
* **🎨 Đồ họa Custom 2D nâng cao:** Tận dụng triệt để `Graphics2D` kết hợp kỹ thuật khử răng cưa (`Anti-aliasing`), đổ màu chuyển sắc (`GradientPaint`), và các lớp phủ trong suốt (`Alpha Transparency`) tạo cảm giác hiện đại (Hỗ trợ Dark/Light mode).
* **⏱️ Loading Screen hiệu ứng Fade-Out:** Sử dụng `JWindow` phi tiêu đề kết hợp luồng xử lý nền (`Thread`) và bộ đếm thời gian (`javax.swing.Timer`) để tạo hiệu ứng mờ dần tinh tế khi vào ứng dụng.
* **🎵 Bộ phát thử âm thanh độc lập (`AudioPlayer`):** Tích hợp thư viện `javax.sound.sampled` hỗ trợ phát thử một đoạn ngắn bài hát (20 giây) trên một tiến trình chạy ngầm riêng biệt để tránh gây nghẽn luồng xử lý giao diện chính (UI Thread).
* **⚙️ Cá nhân hóa cấu hình màn chơi:** Cho phép người dùng tùy chọn bài hát, thay đổi giao diện nốt nhạc (Preview trực quan) và ánh xạ mức độ khó (Dễ, Thường, Khó) thành các tham số thời gian thực (`ms`) để truyền thẳng vào Engine game.

---

## 🏗️ Kiến Trúc Luồng Hoạt Động (Application Workflow)

Dưới đây là sơ đồ chuỗi sự kiện và luồng chuyển đổi giao diện từ lúc khởi động cho đến khi vào màn chơi chính:

```mermaid
graph TD
    A[LoadingScreen.java] -->|Fade-out 7000ms| B(frame_home.java)
    B -->|Mặc định hiển thị Card: HOME| C[panel_home.java]
    C -->|Tương tác Album / Nghe thử bài hát| C
    C -->|Bấm Tiếp tục -> Card: NOTE_SELECT| D[panel_note_selection.java]
    D -->|Chọn skin nốt nhạc & Preview Shape| E[panel_level_selection.java]
    E -->|Chọn Độ khó & Ánh xạ tốc độ| F[PianoGame Engine]
