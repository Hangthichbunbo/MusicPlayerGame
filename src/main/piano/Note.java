package main.piano;

public class Note {

    // Cột mà note xuất hiện (1 → 6)
    private int col;

    // Tọa độ Y hiện tại (vị trí theo chiều dọc)
    private int y;

    // tạo note mới → truyền vào cột xuất hiện
    // Vị trí Y bắt đầu luôn bằng 0 (trên cùng màn hình)
    public Note(int col) {
        this.col = col;
        this.y = 0;
    }

    // Di chuyển note xuống dưới theo tốc độ truyền vào
    public void update(int speed) {
        y += speed;
    }

    // Kiểm tra note đã rơi khỏi màn hình chưa
    public boolean isOut(int height) {
        return y > height;
    }

    // Kiểm tra note có đang đi qua vạch hit không
    public boolean isHittable(int hitLineY) {
        return Math.abs(y - hitLineY) <= 100;//chiều cao note = 100
    }


    public int getCol() {
        return col;
    }
    public int getY() {
        return y;
    }
}
