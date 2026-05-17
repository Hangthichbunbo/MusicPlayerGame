package main.home;

import main.frame_home;

import javax.swing.*;
import java.awt.*;

public class panel_home extends JPanel {
    private JLabel lblSongName, lblDuration;
    private JLabel lblMainTitle, lblSubTitle;
    private JButton btnPlay, btnPreview;
    private panel_banner banner;
    private boolean isDarkMode = true; // Mặc định là nền tím (Dark)
    private AudioPlayer player = new AudioPlayer(); 
    
    private String currentWavPath = ""; 
    private String currentImagePath = ""; //ĐÃ FIX: Bổ sung biến lưu ảnh bài hát
    
    private SongData defaultGameInfo;
    private frame_home parentFrame;

    private String currentSongId = "";

    public panel_home(frame_home parent) {
        this.parentFrame = parent; 
        
        setLayout(new BorderLayout());
        setOpaque(false); 
        
        banner = new panel_banner(); 
        
        add(createTop(), BorderLayout.NORTH); 
        add(createCenter(), BorderLayout.CENTER);

        defaultGameInfo = new SongData("000",
            "Chào mừng Music Player!", 
            "--:--",                           
            "src/assets/images/backgrounds/default_bg.jpg", 
            "Đây là ứng dụng nghe nhạc trực quan được phát triển bởi Group 2.\n\n" +
            "Hãy nhấn chọn vào bài hát phía dưới để xem được thông tin chi tiết.\n" +
            "Sử dụng nút 'Nghe thử' để nghe trước một đoạn nhạc ngắn.\n" +
            "Chúc bạn có những giây phút thư giãn tuyệt vời!" 
        );

        updateUI(defaultGameInfo);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        Color topColor;
        Color bottomColor;

        if (isDarkMode) {
            topColor = Color.decode("#60447f");
            bottomColor = new Color(15, 15, 30);
        } else {
            topColor = new Color(173, 216, 230); 
            bottomColor = Color.decode("#c3f1f9");
        }

        GradientPaint gp = new GradientPaint(0, 0, topColor, 0, getHeight(), bottomColor);
        g2.setPaint(gp);
        g2.fillRect(0, 0, getWidth(), getHeight());
        super.paintComponent(g);
    }

    JPanel createTop() {
        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.setPreferredSize(new Dimension(1400, 110));
        top.setBorder(BorderFactory.createEmptyBorder(20, 30, 0, 40));

        JPanel pnlLeft = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        pnlLeft.setOpaque(false);

        JPanel pnlIcon = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0, 200, 100)); 
                g2.setStroke(new BasicStroke(4, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g2.drawLine(25, 5, 20, 35);
                g2.fill(new java.awt.geom.Ellipse2D.Double(5, 30, 20, 15));
                g2.drawArc(15, 5, 20, 20, 0, 90);
            }
        };
        pnlIcon.setPreferredSize(new Dimension(40, 50));
        pnlIcon.setOpaque(false);

        JPanel pnlBrandText = new JPanel();
        pnlBrandText.setLayout(new BoxLayout(pnlBrandText, BoxLayout.Y_AXIS));
        pnlBrandText.setOpaque(false);

        lblMainTitle = new JLabel("Music Player");
        lblMainTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblMainTitle.setForeground(isDarkMode ? Color.WHITE : Color.BLACK);

        lblSubTitle = new JLabel("by group 2");
        lblSubTitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSubTitle.setForeground(isDarkMode ? new Color(200, 200, 200) : new Color(60, 60, 60));

        pnlBrandText.add(lblMainTitle);
        pnlBrandText.add(lblSubTitle);
        pnlLeft.add(pnlIcon);
        pnlLeft.add(pnlBrandText);

        JPanel pnlRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        pnlRight.setOpaque(false);

        JButton btnChooseNote = new JButton("Chọn Nốt Nhạc") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.decode("#9D5CFF")); 
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Segoe UI", Font.BOLD, 15));
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent()) / 2 - 4;
                g2.drawString(getText(), x, y);
            }
        };
        btnChooseNote.setPreferredSize(new Dimension(150, 45));
        btnChooseNote.setContentAreaFilled(false);
        btnChooseNote.setBorderPainted(false);
        btnChooseNote.setFocusPainted(false);
        btnChooseNote.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnChooseNote.addActionListener(e -> {
            if(parentFrame != null) {
                parentFrame.switchPanel("NOTE_SELECT");
            }
        });

        JButton btnToggle = new JButton(isDarkMode ? "Dark" : "Light") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(isDarkMode ? Color.decode("#639ab3") : Color.decode("#0097b2")); 
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                
                g2.setColor(isDarkMode ? Color.BLACK : Color.WHITE);
                g2.setFont(new Font("Segoe UI", Font.BOLD, 15));
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent()) / 2 - 4;
                g2.drawString(getText(), x, y);
            }
        };
        btnToggle.setPreferredSize(new Dimension(110, 45));
        btnToggle.setContentAreaFilled(false);
        btnToggle.setBorderPainted(false);
        btnToggle.setFocusPainted(false);
        btnToggle.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnToggle.addActionListener(e -> {
            isDarkMode = !isDarkMode;
            btnToggle.setText(isDarkMode ? "Dark" : "Light");
            lblMainTitle.setForeground(isDarkMode ? Color.WHITE : Color.BLACK);
            lblSubTitle.setForeground(isDarkMode ? new Color(200, 200, 200) : new Color(60, 60, 60));
            repaint(); 
        });

        pnlRight.add(btnChooseNote);
        pnlRight.add(btnToggle);

        top.add(pnlLeft, BorderLayout.WEST);
        top.add(pnlRight, BorderLayout.EAST);

        return top;
    }

    JPanel createCenter() {
        JPanel center = new JPanel(new BorderLayout());
        center.setOpaque(false);
        
        center.add(createSongInfo(), BorderLayout.WEST); 
        banner.setPreferredSize(new Dimension(800, 350)); 
        center.add(banner, BorderLayout.CENTER);
        center.add(createAlbums(), BorderLayout.SOUTH);
        
        return center;
    }

    JPanel createSongInfo() {
        JPanel left = new JPanel(new GridLayout(3, 1, 10, 20));
        left.setPreferredSize(new Dimension(350, 400));
        left.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        left.setOpaque(false);

        lblSongName = new JLabel("Tên bài hát", SwingConstants.CENTER) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(isDarkMode ? Color.decode("#E1AAF5") : Color.decode("#0097B2"));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                super.paintComponent(g);
            }
        };
        lblSongName.setForeground(isDarkMode ? Color.BLACK : Color.WHITE);
        lblSongName.setFont(new Font("Segoe UI", Font.BOLD, 18));

        lblDuration = new JLabel("Time: 00:00", SwingConstants.CENTER) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(isDarkMode ? Color.decode("#E1AAF5") : Color.decode("#0097B2"));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                super.paintComponent(g);
            }
        };
        lblDuration.setForeground(isDarkMode ? Color.BLACK : Color.WHITE);
        lblDuration.setFont(new Font("Segoe UI", Font.BOLD, 18));

        JPanel pnlButtons = new JPanel(new GridLayout(1, 2, 15, 0)); 
        pnlButtons.setOpaque(false);

        btnPlay = new JButton("Chơi") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0, 180, 100)); 
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                
                g2.setColor(Color.BLACK);
                g2.setFont(new Font("Segoe UI", Font.BOLD, 16));
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent()) / 2 - 4;
                g2.drawString(getText(), x, y);
            }
        };
        btnPlay.setContentAreaFilled(false);
        btnPlay.setBorderPainted(false);
        btnPlay.setFocusPainted(false);
        btnPlay.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnPlay.addActionListener(e -> {
            if (currentWavPath == null || currentWavPath.isEmpty() || currentWavPath.contains("default_bg")) {
                Frame topFrame = (Frame) SwingUtilities.getWindowAncestor(this);
                CustomMessageDialog dialog = new CustomMessageDialog(topFrame, "Xin hãy chọn bài hát bên dưới trước khi chơi!");
                dialog.setVisible(true);
                return;
            }

            if (player != null && player.isPlaying()) {
                player.stop();
                if(btnPreview != null) btnPreview.setText("Nghe thử");
            }

            String songId = parentFrame.getCurrentSongId();

            parentFrame.setSelectedSongPath(currentWavPath);

            // Dòng code giờ sẽ chạy mượt mà không còn bị báo đỏ nữa
            parentFrame.getLevelSelectionPanel().updateData(lblSongName.getText(), currentImagePath,songId);
            parentFrame.switchPanel("LEVEL_SELECT");
        });

        btnPreview = new JButton("Nghe thử") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.decode("#FFC13D"));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                
                g2.setColor(Color.BLACK);
                g2.setFont(new Font("Segoe UI", Font.BOLD, 16));
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent()) / 2 - 4;
                g2.drawString(getText(), x, y);
            }
        };
        btnPreview.setContentAreaFilled(false);
        btnPreview.setBorderPainted(false);
        btnPreview.setFocusPainted(false);
        btnPreview.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnPreview.addActionListener(e -> {
            if (currentWavPath == null || currentWavPath.isEmpty() || currentWavPath.contains("default_bg")) {
                JOptionPane.showMessageDialog(this, "Xin hãy chọn bài hát bên dưới trước!");
                return; 
            }

            if (player.isPlaying()) {
                player.stop();
                btnPreview.setText("Nghe thử");
            } else {
                player.playPreview(currentWavPath, 20);
                btnPreview.setText("Dừng nghe");

                Timer timer = new Timer(20000, event -> {
                    if (btnPreview.getText().equals("Dừng nghe")) {
                        btnPreview.setText("Nghe thử");
                        btnPreview.repaint();
                    }
                });
                timer.setRepeats(false);
                timer.start();
            }
            btnPreview.repaint();
        });

        pnlButtons.add(btnPlay);
        pnlButtons.add(btnPreview);

        left.add(lblSongName);
        left.add(lblDuration);
        left.add(pnlButtons);

        return left;
    }
    
    public void updateUI(SongData data) {
        int score = parentFrame.getScoreBySongId(data.id);
        lblDuration.setText("Time: " + data.duration + " | Score: " + score);
        lblSongName.setText(data.name);
//        lblDuration.setText("Thời gian: " + data.duration);
        banner.updateData(data.name, data.description, data.imagePath);

        currentSongId = data.id;

        currentWavPath = data.imagePath.replace("images/backgrounds", "music").replace(".jpg", ".wav");
        
        currentImagePath = data.imagePath;

        if (player != null) {
            player.stop(); 
        }
        if (btnPreview != null) {
            btnPreview.setText("Nghe thử"); 
            btnPreview.repaint();
        }
    }

    public String getCurrentSongId() {
        return currentSongId;
    }

    JPanel createAlbums() {
        JPanel albums = new JPanel(new GridLayout(2, 6, 15, 15));
        albums.setOpaque(false);
        albums.setBorder(BorderFactory.createEmptyBorder(20, 40, 40, 40));

        SongData[] mySongs = {
            new SongData("001","Stay With Me", "03:12", "src/assets/images/backgrounds/song1.jpg", "Ca sĩ: Chanyeol (EXO) & Punch."),
            new SongData("002","Coming Soon", "04:23", "src/assets/images/backgrounds/song2.jpg", " "),
            new SongData("003","Coming Soon", "03:22", "src/assets/images/backgrounds/song3.jpg", " "),
            new SongData("004","Coming Soon", "03:48", "src/assets/images/backgrounds/song4.jpg", " "),
            new SongData("005","Coming Soon", "03:17", "src/assets/images/backgrounds/song5.jpg", " "),
            new SongData("006","Coming Soon", "04:23", "src/assets/images/backgrounds/song6.jpg", " "),
            new SongData("007","Coming Soon", "02:05", "src/assets/images/backgrounds/song7.jpg", " "),
            new SongData("008","Coming Soon", "03:48", "src/assets/images/backgrounds/song8.jpg", " "),
            new SongData("009","Coming Soon", "03:17", "src/assets/images/backgrounds/song9.jpg", " "),
            new SongData("010","Coming Soon", "04:23", "src/assets/images/backgrounds/song10.jpg", " "),
            new SongData("011","Coming Soon", "02:05", "src/assets/images/backgrounds/song11.jpg", " "),
            new SongData("012","Coming Soon", "03:48", "src/assets/images/backgrounds/song12.jpg", " ")
        };

        for (SongData data : mySongs) {
            button_album btn = new button_album(data.name, data.imagePath);
            btn.addActionListener(e -> updateUI(data));
            albums.add(btn);
        }

        return albums;
    }
}