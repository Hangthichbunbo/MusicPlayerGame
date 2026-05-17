package main.home;

import main.frame_home;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class panel_note_selection extends JPanel {

    private frame_home parentFrame;
    private Image bgImage;
    private String currentNotePath; // Lưu lại nốt nhạc để truyền vào Game
    private JLabel lblPreview;      // Khung chứa ảnh Demo của bạn

    public panel_note_selection(frame_home parent) {
        this.parentFrame = parent;
        this.currentNotePath = parent.getSelectedNotePath(); 

        setLayout(null); 

        // Load ảnh nền
        try {
            bgImage = new ImageIcon("src/assets/images/backgrounds/bg.png").getImage();
        } catch (Exception e) {}

        // --- 1. TIÊU ĐỀ ---
        JLabel lblTitle = new JLabel("Chọn nốt nhạc");
        lblTitle.setFont(new Font("Arial", Font.ITALIC | Font.BOLD, 45));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setBounds(70, 40, 450, 80);
        add(lblTitle);

        // --- 2. TẠO KHUNG ẢNH XEM TRƯỚC (PREVIEW) BÊN PHẢI ---
        lblPreview = new JLabel();
        
        lblPreview.setBounds(510, 130, 768, 520); 
        
        // Thêm viền trắng mờ để tạo thành cái "Khung" bo tròn đẹp mắt
        // lblPreview.setBorder(BorderFactory.createCompoundBorder(
        //         new LineBorder(new Color(255, 255, 255, 150), 4, true),
        //         BorderFactory.createEmptyBorder(5, 5, 5, 5) 
        // ));
        lblPreview.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblPreview);

        // --- 3. CÁC NÚT CHỌN BÊN TRÁI ---
        // Đường dẫn icon nốt nhạc (Dùng để chơi game)
        String starPath = "src/assets/images/img_piano/icon1.png";
        String catPath = "src/assets/images/img_piano/icon2.png"; 
        String chickPath = "src/assets/images/img_piano/icon3.png";

        // CHÈN ĐƯỜNG DẪN ẢNH DEMO TOÀN MÀN HÌNH Ở ĐÂY
        String demoStar  = "src/assets/images/img_piano/demoicon1.png";
        String demoCat   = "src/assets/images/img_piano/demoicon2.png";
        String demoChick = "src/assets/images/img_piano/demoicon3.png";

        // ĐÃ DỊCH XUỐNG 30px: Tọa độ Y đổi thành 180, 290, 400
        JPanel btnStar = createPickButton("Ngôi sao", starPath, 120, 180, starPath, demoStar);
        JPanel btnCat = createPickButton("Mèo vàng", catPath, 120, 290, catPath, demoCat);
        JPanel btnChick = createPickButton("Gà hoa", chickPath, 120, 400, chickPath, demoChick);

        add(btnStar);
        add(btnCat);
        add(btnChick);

        // --- 4. HIỂN THỊ ẢNH DEMO MẶC ĐỊNH LÚC MỚI VÀO TRANG ---
        if (currentNotePath != null) {
            if (currentNotePath.contains("icon3")) setPreview(currentNotePath, demoChick);
            else if (currentNotePath.contains("icon1")) setPreview(currentNotePath, demoStar);
            else setPreview(currentNotePath, demoCat);
        }

        // --- 5. NÚT ĐIỀU HƯỚNG BÊN DƯỚI ---
        JButton btnHome = createBottomButton("Nhà", new Color(255, 215, 0)); 
        btnHome.setBounds(100, 600, 140, 50);
        btnHome.addActionListener(e -> parentFrame.switchPanel("HOME"));
        add(btnHome);

        JButton btnSelect = createBottomButton("Chọn", new Color(0, 180, 180)); 
        btnSelect.setBounds(260, 600, 140, 50);
        btnSelect.addActionListener(e -> {
            parentFrame.setSelectedNotePath(currentNotePath); 
            parentFrame.switchPanel("HOME"); 
        });
        add(btnSelect);
    }

    // --- HÀM CẬP NHẬT ẢNH VÀO KHUNG PREVIEW ---
    private void setPreview(String notePath, String demoImgPath) {
        this.currentNotePath = notePath;
        
        try {
            ImageIcon icon = new ImageIcon(demoImgPath);
            // Ép chính xác kích thước ảnh thành 768x520
            Image img = icon.getImage().getScaledInstance(768, 520, Image.SCALE_SMOOTH);
            lblPreview.setIcon(new ImageIcon(img));
            lblPreview.setText(""); 
        } catch (Exception e) {
            lblPreview.setIcon(null);
            lblPreview.setText("Chưa tìm thấy ảnh Demo tại: " + demoImgPath);
            lblPreview.setForeground(Color.WHITE);
            lblPreview.setFont(new Font("Arial", Font.BOLD, 14));
        }
        
        repaint(); 
    }

    // --- HÀM TẠO NÚT NHÀ & CHỌN ---
    private JButton createBottomButton(String text, Color bgColor) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(bgColor);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40); 
                g2.setColor(Color.BLACK);
                g2.setFont(new Font("Arial", Font.BOLD, 18));
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent()) / 2 - 4;
                g2.drawString(getText(), x, y);
            }
        };
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    // --- HÀM TẠO NÚT MŨI TÊN CHỌN NỐT NHẠC (ĐÃ CẬP NHẬT ĐỂ ICON TO HƠN) ---
    private JPanel createPickButton(String text, String iconPath, int x, int y, String notePath, String demoImgPath) {
        JPanel panel = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                boolean isSelected = (currentNotePath != null && currentNotePath.equals(notePath));

                // Dịch nền tím sang phải (x=45) và thụt xuống (y=15) để nhường không gian cho icon to
                int[] xPoints = {45, 245, 275, 245, 45}; 
                int[] yPoints = {15, 15, 50, 85, 85};

                if (isSelected) g2.setColor(new Color(220, 180, 255, 255)); 
                else g2.setColor(new Color(160, 130, 220, 180)); 
                g2.fillPolygon(xPoints, yPoints, 5);

                g2.setColor(Color.WHITE);
                g2.setStroke(new BasicStroke(isSelected ? 3.5f : 1.5f)); 
                g2.drawPolygon(xPoints, yPoints, 5);
            }
        };
        // Tăng chiều cao khung Panel lên 100px để không bị xén mất icon
        panel.setBounds(x, y - 15, 300, 100);
        panel.setOpaque(false);
        panel.setCursor(new Cursor(Cursor.HAND_CURSOR));

        panel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { 
                setPreview(notePath, demoImgPath); 
            }
        });

        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Arial", Font.BOLD, 22));
        lbl.setForeground(new Color(60, 20, 100)); 
        // Dịch chữ sang phải một xíu để không bị icon che khuất
        lbl.setBounds(125, 15, 150, 70);
        panel.add(lbl);

        JLabel icon = new JLabel();
        try {
            // 🌟 ĐÃ TĂNG KÍCH THƯỚC ICON TỪ 70x70 LÊN 100x100
            Image img = new ImageIcon(iconPath).getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
            icon.setIcon(new ImageIcon(img));
        } catch(Exception e) {}
        
        // Đặt icon nhô ra ngoài viền tạo hiệu ứng 3D
        icon.setBounds(0, 0, 100, 100); 
        panel.add(icon);

        return panel;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (bgImage != null) {
            g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
        } else {
            g.setColor(new Color(50, 20, 80));
            g.fillRect(0, 0, getWidth(), getHeight());
        }
    }
}