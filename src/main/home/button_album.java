package main.home;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import javax.imageio.ImageIO;

public class button_album extends JButton {

    private Image img; 
    // Hệ màu theo yêu cầu: Trắng trong suốt khi thường, Đen trong suốt khi hover
    Color normal = new Color(255, 255, 255, 40);
    Color hover = new Color(0, 0, 0, 120); // Hover tối để nổi bật trên nền tím

    public button_album(String text, String imagePath) {
        setText(text);
        setForeground(Color.WHITE);
        setFont(new Font("Segoe UI", Font.BOLD, 20));
        
        // Loại bỏ các hiệu ứng mặc định của nút Swing để tự vẽ lại hoàn toàn
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        
        setPreferredSize(new Dimension(120, 120)); 
        setBackground(normal);

        // Tải ảnh bài hát từ thư mục
        try {
            img = ImageIO.read(new File(imagePath));
        } catch (Exception e) {
            System.out.println("Loi: Khong tim thay anh: " + imagePath);
        }

        // Xử lý hiệu ứng đổi màu khi di chuột qua (Hover)
        addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { setBackground(hover); repaint(); }
            public void mouseExited(MouseEvent e) { setBackground(normal); repaint(); }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Bước 1: Vẽ ảnh bài hát làm nền, bo góc 25px
        if (img != null) {
            Shape oldClip = g2.getClip();
            g2.setClip(new java.awt.geom.RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 25, 25));
            g2.drawImage(img, 0, 0, getWidth(), getHeight(), this);
            g2.setClip(oldClip);
        }

        // Bước 2: Vẽ lớp phủ màu (Trắng mờ hoặc Đen mờ khi hover) đè lên ảnh
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);

        // Bước 3: Vẽ tên bài hát ở chính giữa ô vuông
        FontMetrics fm = g2.getFontMetrics();
        int x = (getWidth() - fm.stringWidth(getText())) / 2;
        int y = (getHeight() + fm.getAscent()) / 2 - 2;

        // Vẽ bóng đổ đen nhẹ cho chữ để dễ đọc trên mọi nền ảnh
        g2.setColor(new Color(0, 0, 0, 150));
        g2.drawString(getText(), x + 2, y + 2);
        
        g2.setColor(getForeground());
        g2.drawString(getText(), x, y);
    }
}