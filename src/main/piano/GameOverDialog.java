package main.piano;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class GameOverDialog extends JDialog {

    private Image background;
    private String gameOverImage;
    private int result = -1;

    public GameOverDialog(Frame parent, int score) {
        super(parent, true);

        setSize(400, 220);
        setLocationRelativeTo(parent);
        setUndecorated(true);

        setShape(new RoundRectangle2D.Double(0, 0, 400, 220, 30, 30));

//        background = new ImageIcon("src/img/38.jpg").getImage();

        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();

                // background
                g2.drawImage(background, 0, 0, getWidth(), getHeight(), this);

                // overlay tối
                g2.setColor(new Color(0, 0, 0, 120));
                g2.fillRect(0, 0, getWidth(), getHeight());

                g2.dispose();
            }
        };

        panel.setLayout(null);
        setContentPane(panel);

        // ===== SCORE =====
        JLabel scoreLabel = new JLabel("Score: " + score, SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 28));
        scoreLabel.setForeground(Color.WHITE);
        scoreLabel.setBounds(0, 60, 400, 40);
        panel.add(scoreLabel);


        JButton okButton = new JButton("OK") {

            private boolean hover = false;
            private boolean press = false;

            {
                setContentAreaFilled(false);
                setFocusPainted(false);
                setBorderPainted(false);

                addMouseListener(new java.awt.event.MouseAdapter() {
                    public void mouseEntered(java.awt.event.MouseEvent e) {
                        hover = true;
                        repaint();
                    }

                    public void mouseExited(java.awt.event.MouseEvent e) {
                        hover = false;
                        repaint();
                    }

                    public void mousePressed(java.awt.event.MouseEvent e) {
                        press = true;
                        repaint();
                    }

                    public void mouseReleased(java.awt.event.MouseEvent e) {
                        press = false;
                        repaint();
                    }
                });
            }

            @Override
            protected void paintComponent(Graphics g) {

                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                Color color = press ? new Color(0,100,200)
                        : hover ? new Color(0,180,255)
                        : new Color(0,150,255);

                g2.setColor(color);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);

                // text center
                g2.setColor(Color.WHITE);
                g2.setFont(getFont().deriveFont(Font.BOLD, 16f));

                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();

                g2.drawString(getText(), x, y);

                // border
                g2.setColor(Color.WHITE);
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 20, 20);

                g2.dispose();
            }
        };

        okButton.setBounds(150, 130, 100, 40);

        okButton.addActionListener(e -> {
            result = 0;
            dispose();
        });

        panel.add(okButton);
    }

    public void setGameOver(String gameOverImage){
        this.gameOverImage = gameOverImage;
        background = new ImageIcon(gameOverImage).getImage();
    }

    public int showDialog() {
        setVisible(true);
        return result;
    }
}