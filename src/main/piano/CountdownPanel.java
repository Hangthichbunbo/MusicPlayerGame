package main.piano;

import javax.swing.*;
import java.awt.*;


public class CountdownPanel extends JPanel {

    private int count = 3;
    private Timer timer;
    private Runnable onFinish; // callback

    public CountdownPanel(Runnable onFinish) {
        this.onFinish = onFinish;

        setOpaque(false);
        setFocusable(false);

        timer = new Timer(1000, e -> {
            count--;
            repaint();

            if (count == 0) {
                timer.stop();

                // gọi callback
                if (onFinish != null) {
                    onFinish.run();
                }

                // xóa panel
                Container parent = getParent();
                if (parent != null) {
                    parent.remove(this);
                    parent.repaint();
                }
            }
        });

        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        // nền đen mờ (alpha = 120/255)
        g2.setColor(new Color(0, 0, 0, 120));
        g2.fillRect(0, 0, getWidth(), getHeight());

        // chữ đếm ngược
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 150));

        String text = String.valueOf(count);
        FontMetrics fm = g2.getFontMetrics();

        int x = (getWidth() - fm.stringWidth(text)) / 2;
        int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();

        g2.drawString(text, x, y);
//        g2.setFont(new Font("Arial", Font.BOLD, 40));
//        g2.drawString("Vui lòng tắt Unikey để trải nghiệm !!!", 330, 550);

        g2.dispose();
    }
}