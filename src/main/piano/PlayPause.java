package main.piano;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class PlayPause extends JPanel implements ActionListener {
    private RoundedButton play;
    private RoundedButton exit;
    private Image image;
    private String fileImage;

    private Runnable onPlay;
    private Runnable onExit;


    public PlayPause(Runnable onPlay, Runnable onExit) {
        this.onPlay = onPlay;
        this.onExit = onExit;

        setLayout(null); // dùng layout tự do
        setOpaque(false);

        play = new RoundedButton("PLAY");
        exit = new RoundedButton("EXIT");

        // set vị trí thủ công (giữa màn hình 1400x800)
        play.setBounds(550, 300, 300, 70);
        exit.setBounds(550, 400, 300, 70);

        add(play);
        add(exit);

        play.addActionListener(this);
        exit.addActionListener(this);

    }

    public void setImage(String fileImage){
        this.fileImage = fileImage;
        image = new ImageIcon(fileImage).getImage();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // nền mờ
        g.setColor(new Color(0, 0, 0, 120));
        g.fillRect(0, 0, getWidth(), getHeight());
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        if (cmd.equals("PLAY")) {
            if (onPlay != null) onPlay.run();
        }

        if (cmd.equals("EXIT")) {
            if (onExit != null) onExit.run();
        }
    }


    class RoundedButton extends JButton {


        public RoundedButton(String text) {
            super(text);
            //image = new ImageIcon("src/img/tải xuống.jpg").getImage();

            setFocusPainted(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setForeground(Color.WHITE);
            setFont(new Font("Arial", Font.BOLD, 20));


        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();

            // khử răng cưa
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            // bo góc thật bằng clip
            g2.setClip(new java.awt.geom.RoundRectangle2D.Float(
                    0, 0, getWidth(), getHeight(), 30, 30));

            // vẽ ảnh nền
            g2.drawImage(image, 0, 0, getWidth(), getHeight(), this);

            g2.dispose();

            // vẽ chữ (sau cùng)
            super.paintComponent(g);
        }
    }
}