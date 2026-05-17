package main.piano;

import javax.swing.*;
import java.awt.*;

public class BackgroundPanel extends JPanel {

    private Image background;
    // dùng cho file .gif tránh vỡ hình
    public BackgroundPanel(String file) {
        setOpaque(false);
        this.background = new ImageIcon(file).getImage();
        setBounds(0, 0, 1400, 800);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.drawImage(background, 0, 0, getWidth(), getHeight(), this);

        // overlay tối nhẹ
        g.setColor(new Color(0, 0, 0, 120)); // độ tối 0 -> 225
        g.fillRect(0, 0, getWidth(), getHeight());

        Toolkit.getDefaultToolkit().sync();
    }
}