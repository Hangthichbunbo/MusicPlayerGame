package main.home;

import main.frame_home;
import main.piano.PianoGame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class panel_level_selection extends JPanel {

    private frame_home parentFrame;
    private Image bgImage;
    private String songBgPath; // nền bài hát
    private int currentLevel;  // tốc độ rơi note
    private JLabel lblTitle;

//    private String songId = parentFrame.getCurrentSongId();

    private String songId;

    public panel_level_selection(frame_home parent) {
        this.parentFrame = parent;
        setLayout(null);

        // --- 1. TIÊU ĐỀ BÀI HÁT ---
        lblTitle = new JLabel("Tên bài hát");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 55));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitle.setBounds(0, 50, 1400, 70);
        add(lblTitle);

        // --- 2. 3 NÚT MỨC ĐỘ ---
        currentLevel = 1000;

        String imgEasy   = "src/assets/images/img_piano/de.png";
        String imgNormal = "src/assets/images/img_piano/thuong.png";
        String imgHard   = "src/assets/images/img_piano/kho.png";

        JPanel pnlEasy   = createLevelButton(imgEasy,   1000, 175, 180);
        JPanel pnlNormal = createLevelButton(imgNormal, 700,  550, 180);
        JPanel pnlHard   = createLevelButton(imgHard,   400,  925, 180);

        add(pnlEasy);
        add(pnlNormal);
        add(pnlHard);

        // --- 3. NÚT ĐIỀU HƯỚNG ---
        JButton btnHome = createBottomButton("Nhà", new Color(255, 215, 0));
        btnHome.setBounds(500, 650, 160, 50);
        btnHome.addActionListener(e -> parentFrame.switchPanel("HOME"));
        add(btnHome);

        JButton btnPlay = createBottomButton("Chơi", new Color(0, 160, 180));
        btnPlay.setBounds(740, 650, 160, 50);
        btnPlay.addActionListener(e -> {
            String song = parentFrame.getSelectedSongPath();
            String note = parentFrame.getSelectedNotePath();
            String bg = songBgPath;


            int level = currentLevel;

            if (song == null || song.isBlank()) {
                JOptionPane.showMessageDialog(this, "Chưa chọn bài hát!");
                return;
            }

            if (bg == null || bg.isBlank()) {
                JOptionPane.showMessageDialog(this, "Chưa có hình nền bài hát!");
                return;
            }

            if (note == null || note.isBlank()) {
                JOptionPane.showMessageDialog(this, "Chưa chọn nốt nhạc!");
                return;
            }

            new PianoGame(parentFrame, song, bg, note, level,songId);
        });
        add(btnPlay);
    }



    // Nhận tên bài hát + ảnh nền từ panel_home
    public void updateData(String songName, String imgPath, String songId) {
        lblTitle.setText(songName);
        this.songBgPath = imgPath;
        this.songId = songId;

        try {
            bgImage = new ImageIcon(imgPath).getImage();
        } catch (Exception e) {
            bgImage = null;
        }

        repaint();
    }

    private JPanel createLevelButton(String imgPath, int levelValue, int x, int y) {
        JPanel panel = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // nền khung
                g2.setColor(new Color(80, 50, 100, 180));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);

                // viền vàng nếu đang được chọn
                if (currentLevel == levelValue) {
                    g2.setColor(Color.YELLOW);
                    g2.setStroke(new BasicStroke(6f));
                    g2.drawRoundRect(3, 3, getWidth() - 6, getHeight() - 6, 30, 30);
                }
            }
        };

        panel.setBounds(x, y, 300, 400);
        panel.setOpaque(false);
        panel.setCursor(new Cursor(Cursor.HAND_CURSOR));

        panel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                currentLevel = levelValue;

                Container parent = panel.getParent();
                if (parent != null) {
                    parent.repaint();
                } else {
                    repaint();
                }
            }
        });

        JLabel imgLabel = new JLabel();
        try {
            Image img = new ImageIcon(imgPath).getImage()
                    .getScaledInstance(290, 390, Image.SCALE_SMOOTH);
            imgLabel.setIcon(new ImageIcon(img));
        } catch (Exception e) {
            imgLabel.setText("Khung 300x400");
            imgLabel.setForeground(Color.WHITE);
            imgLabel.setHorizontalAlignment(SwingConstants.CENTER);
        }

        imgLabel.setBounds(5, 5, 290, 390);
        panel.add(imgLabel);

        return panel;
    }

    private JButton createBottomButton(String text, Color bgColor) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(bgColor);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);

                g2.setColor(Color.BLACK);
                g2.setFont(new Font("Arial", Font.BOLD, 20));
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

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (bgImage != null) {
            Graphics2D g2 = (Graphics2D) g;
            g2.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);

            // phủ lớp mờ để nổi 3 khung mức độ
            g2.setColor(new Color(0, 0, 0, 150));
            g2.fillRect(0, 0, getWidth(), getHeight());
        }
    }
}