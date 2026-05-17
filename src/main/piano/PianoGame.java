package main.piano;

import main.home.SongScore;
import main.home.docAndLuuFile;
import main.frame_home;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;

public class PianoGame extends JFrame {

    private final frame_home homeFrame;
    private Play play;
    private boolean returnedHome = false;
    private String SongId;

    private ArrayList<SongScore> dsScore ;

    public PianoGame(frame_home homeFrame, String song, String background, String note, int level,String SongId) {
        this.homeFrame = homeFrame;
        this.SongId = SongId;

        dsScore = homeFrame.getDsScore();

        setTitle("Piano Game");
        setSize(1400, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        // Ảnh pause và game over
        String playPause = "src/assets/images/img_piano/pause.jpg";
        String gameOver  = "src/assets/images/img_piano/game_over.jpg";

        JPanel root = new JPanel(new BorderLayout()) {
            @Override
            public void remove(Component comp) {
                super.remove(comp);
                // Khi Play tự remove chính nó sau khi game kết thúc
                if (comp == play) {
                    revalidate();
                    repaint();

                    SwingUtilities.invokeLater(() -> returnToHome());
                }
            }
        };


        play = new Play(score -> {
            System.out.println("Final Score: " + score);
            // Nếu muốn lưu điểm / insert database thì làm ở

            docAndLuuFile.capNhatDiem(dsScore, SongId, score);
            docAndLuuFile.ghiFile("src/assets/data/dataScore.csv", dsScore);




        }, song, background, note, playPause, gameOver, level);

        root.add(play, BorderLayout.CENTER);
        setContentPane(root);

        // Nếu người chơi bấm nút X đóng game thì cũng quay về HOME
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                returnToHome();
            }

            @Override
            public void windowClosed(WindowEvent e) {
                returnToHome();
            }
        });

        // Ẩn cửa sổ home khi vào game
        if (homeFrame != null) {
            homeFrame.setVisible(false);
        }

        setVisible(true);
    }



    private void returnToHome() {
        if (returnedHome) return;
        returnedHome = true;

        dispose();

        if (homeFrame != null) {
            homeFrame.setVisible(true);
            homeFrame.switchPanel("HOME");
        }
    }
}