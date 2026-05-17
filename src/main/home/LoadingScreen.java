package main.home;

import javax.swing.*;
import java.awt.*;

public class LoadingScreen extends JWindow {
    
    public LoadingScreen() {
        // 1. Kích thước chuẩn 1400x800
        setSize(1400, 800);
        setLocationRelativeTo(null);

        ImageIcon bgIcon = new ImageIcon("src/assets/images/LoadingScreen/picture.jpg");
        Image scaledBG = bgIcon.getImage().getScaledInstance(1400, 800, Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(scaledBG));
        background.setLayout(new GridBagLayout());

        // 3. Tạo Label chứa GIF
        ImageIcon loadingIcon = new ImageIcon("src/assets/images/LoadingScreen/Loading Screen GIF.gif");
        JLabel lblGif = new JLabel(loadingIcon);

        // 4. Thêm GIF vào giữa nhãn nền
        background.add(lblGif, new GridBagConstraints());

        // 5. Thêm nhãn nền vào cửa sổ JWindow
        setContentPane(background);
    }

    public void showLoading(int durationMs, JFrame nextFrame) {
        setVisible(true);
        
        new Thread(() -> {
            try {
                // 1. Chờ hết thời gian loading chính (7 giây) trước khi bắt đầu hiệu ứng mờ dần
                Thread.sleep(durationMs);

                // 2. Bắt đầu hiệu ứng mờ dần (Fade Out)
                // Chạy Timer mỗi 20ms để giảm độ mờ
                Timer timer = new Timer(20, null);
                final float[] opacity = {1.0f}; // Độ mờ ban đầu

                timer.addActionListener(e -> {
                    opacity[0] -= 0.05f; // Mỗi bước giảm 5% độ mờ
                    if (opacity[0] <= 0.0f) {
                        opacity[0] = 0.0f;
                        timer.stop();
                        
                        // 3. Sau khi mờ hẳn thì mới đóng Loading và hiện Home
                        SwingUtilities.invokeLater(() -> {
                            dispose();
                            nextFrame.setVisible(true);
                        });
                    }
                    setOpacity(opacity[0]); // Áp dụng độ mờ cho cửa sổ
                });
                
                timer.start();
                
            } catch (Exception e) {
                e.printStackTrace();
                // Nếu lỗi thì hiện thẳng Home để không treo app
                SwingUtilities.invokeLater(() -> {
                    dispose();
                    nextFrame.setVisible(true);
                });
            }
        }).start();
    }
}