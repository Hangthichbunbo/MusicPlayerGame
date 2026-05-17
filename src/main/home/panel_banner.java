package main.home;

import javax.swing.*;
import java.awt.*;

public class panel_banner extends JPanel {
    private String title = "";
    private Image bgImage;
    private JTextArea txtDesc; // Dùng JTextArea để tự động xuống dòng mượt mà

    public panel_banner() {
        setPreferredSize(new Dimension(800, 350));
        setOpaque(false);
        setLayout(null); 

        // Khởi tạo khu vực hiển thị mô tả bài hát
        txtDesc = new JTextArea();
        txtDesc.setEditable(false);
        txtDesc.setOpaque(false); // Quan trọng: Để nhìn xuyên qua ảnh nền
        txtDesc.setFocusable(false);
        txtDesc.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txtDesc.setForeground(Color.WHITE);
        
        // Cấu hình tự động xuống dòng
        txtDesc.setLineWrap(true);       
        txtDesc.setWrapStyleWord(true);  
        
        // Đặt vị trí và kích thước khung chữ trong Banner
        txtDesc.setBounds(60, 140, 700, 180); 
        add(txtDesc);
    }

    public void updateData(String title, String desc, String imgPath) {
        this.title = title;
        // Loại bỏ các thẻ HTML nếu có, chỉ dùng văn bản thuần túy
        this.txtDesc.setText(desc); 
        try {
            // Nạp ảnh bằng ImageIcon để đảm bảo hiển thị ổn định
            this.bgImage = new ImageIcon(imgPath).getImage();
        } catch (Exception e) {
            System.err.println("Loi tai anh banner: " + imgPath);
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Vẽ ảnh nền và lớp phủ tối
        if (bgImage != null) {
            Shape oldClip = g2.getClip();
            // Bo góc 40px cho đồng bộ giao diện
            g2.setClip(new java.awt.geom.RoundRectangle2D.Float(20, 20, getWidth()-40, getHeight()-40, 40, 40));
            g2.drawImage(bgImage, 20, 20, getWidth()-40, getHeight()-40, null);
            g2.setClip(oldClip);
            
            // Lớp phủ đen mờ (Alpha 150) để làm nổi bật văn bản trắng
            g2.setColor(new Color(0, 0, 0, 150));
            g2.fillRoundRect(20, 20, getWidth()-40, getHeight()-40, 40, 40);
        }

        // Vẽ tiêu đề bài hát lớn
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Segoe UI", Font.BOLD, 32));
        g2.drawString(title, 60, 100);
    }
}