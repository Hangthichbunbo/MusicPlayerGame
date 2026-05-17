package main.home;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class CustomMessageDialog extends JDialog {

    public CustomMessageDialog(Frame parent, String message) {
        super(parent, true);
        setUndecorated(true);
        setSize(1400, 800); // Kích thước bằng toàn bộ màn hình chính
        setLocationRelativeTo(parent);

        // Thiết lập Dialog trong suốt hoàn toàn để làm nền mờ
        setBackground(new Color(0, 0, 0, 0));

        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                // Vẽ lớp phủ đen mờ toàn màn hình để vẫn thấy màn hình chính ở dưới
                g2.setColor(new Color(0, 0, 0, 100));
                g2.fillRect(0, 0, getWidth(), getHeight());

                // Vẽ khung thông báo ở giữa
                int boxW = 500;
                int boxH = 250;
                int x = (getWidth() - boxW) / 2;
                int y = (getHeight() - boxH) / 2;

                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(68, 48, 91)); // Màu tím của box
                g2.fillRoundRect(x, y, boxW, boxH, 30, 30);
                g2.dispose();
            }
        };
        mainPanel.setOpaque(false);
        mainPanel.setLayout(null);
        setContentPane(mainPanel);

        // Chỉnh lại vị trí các thành phần vào giữa box
        int centerX = 1400 / 2;
        int centerY = 800 / 2;

        JLabel lblTitle = new JLabel("THÔNG BÁO", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setBounds(centerX - 250, centerY - 90, 500, 40);
        mainPanel.add(lblTitle);

        JLabel lblMsg = new JLabel(message, SwingConstants.CENTER);
        lblMsg.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        lblMsg.setForeground(Color.WHITE);
        lblMsg.setBounds(centerX - 230, centerY - 30, 460, 30);
        mainPanel.add(lblMsg);

        JButton btnClose = new JButton("Thoát") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(255, 219, 88));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                g2.setColor(Color.BLACK);
                g2.setFont(new Font("Segoe UI", Font.BOLD, 16));
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(getText(), (getWidth()-fm.stringWidth(getText()))/2, (getHeight()+fm.getAscent())/2-4);
                g2.dispose();
            }
        };
        btnClose.setBounds(centerX - 75, centerY + 40, 150, 45);
        btnClose.setContentAreaFilled(false);
        btnClose.setBorderPainted(false);
        btnClose.addActionListener(e -> dispose());
        mainPanel.add(btnClose);
    }
}