package main.piano;

import javax.swing.*;
import javax.swing.Timer;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.*;
import java.util.List;

public class Play extends JPanel implements ActionListener, KeyListener {
    private List<Note> notes = new ArrayList<>();
    private GamePanel panel;
    private BackgroundPanel back;
    private PlayPause playPause;
    private boolean isPaused = false;
    private String gameOverImage;

    // Timer tạo game loop (~60 FPS)
    private Timer timer;
    private Random random = new Random();
    private int score = 0;
    private int combo = 0;
    private Score listener;


    // map nhanh key
    private final int[] keyMap = new int[256];
    // chống giữ phím
    private final boolean[] keyPressed = new boolean[256];

    // Tốc độ rơi
    private final int SPEED = 5;
    int lastColumn = -1; // lưu cột của note trước

    // file nhạc .wav
    private SoundPlayer music;
    private long startTime;
    private long duration;
    private boolean gameRunning = true;


    private long lastSpawnTime = 0;
    private int level = 100;


    public Play(Score listener, String song, String background, String note, String playPauseImage, String gameOverImage, int level) {
        this.listener = listener; // interface để truyền điểm ra ngoài
        this.level = level;
        this.gameOverImage = gameOverImage;
        // layout null để overlay
        setLayout(null);


        // tăng tốc xử lí khi nhấn
        Arrays.fill(keyMap, -1);

        keyMap[KeyEvent.VK_A] = 0;
        keyMap[KeyEvent.VK_S] = 1;
        keyMap[KeyEvent.VK_D] = 2;
        keyMap[KeyEvent.VK_J] = 3;
        keyMap[KeyEvent.VK_K] = 4;
        keyMap[KeyEvent.VK_L] = 5;

        back = new BackgroundPanel(background);


        panel = new GamePanel(notes);
        panel.setBounds(0, 0, 1400, 800);
        panel.setNote(note);



        panel.addKeyListener(this);
        panel.setFocusable(true);

        // game loop
        timer = new Timer(16, this); // khoang 60FPS
        timer.stop();

        CountdownPanel countdown = new CountdownPanel(() -> {

            System.out.println("Start Game!");

            music = new SoundPlayer();
            music.setSong(song);
            music.play();

            duration = music.getDuration();
            startTime = System.currentTimeMillis();

            panel.lengthOfTime(duration);

            timer.start();

            // FIX FOCUS
            panel.requestFocusInWindow();
        });

        countdown.setBounds(0, 0, 1400, 800);

        playPause = new PlayPause(
                () -> resumeGame(),
                () -> {
                    gameRunning = false;
                    timer.stop();

                    if (listener != null) {
                        listener.onGameOver(score);
                    }

                    SwingUtilities.invokeLater(() -> {
                        Frame frame = (Frame) SwingUtilities.getWindowAncestor(this);
                        // hiển thị dialog kết thúc khi exit
                        GameOverDialog dialog = new GameOverDialog(frame, score);
                        dialog.setGameOver(gameOverImage);
                        int ret = dialog.showDialog();

                        if (ret == 0) {
                            Container parent = getParent();

                            if (parent != null) {
                                parent.remove(this); //xóa Play
                                parent.revalidate();      // cập nhật layout
                                parent.repaint();        // vẽ lại UI
                            }
                        }
                    });

                }
        );
        playPause.setImage(playPauseImage);
        playPause.setBounds(0, 0, 1400, 800);

        add(back);        // dưới
        add(panel);      // giữa
        add(countdown); // trên cùng

        // đảm bảo thứ tự hiển thị
        setComponentZOrder(back, getComponentCount() - 1); // dưới cùng
        setComponentZOrder(panel, 1);
        setComponentZOrder(countdown, 0); // trên cùng
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if (isPaused) return; // chặn toàn bộ game
        // xóa panel khi kết thúc
        if (!gameRunning) return;

        long currentTime = music.getCurrentTime();
        if (currentTime >= duration) {
            gameRunning = false;
            timer.stop();

            if (listener != null) {
                listener.onGameOver(score);
            }

            SwingUtilities.invokeLater(() -> {
                Frame frame = (Frame) SwingUtilities.getWindowAncestor(this);

                // hiển thị dialog khi kết thúc
                GameOverDialog dialog = new GameOverDialog(frame, score);
                dialog.setGameOver(gameOverImage);
                int ret = dialog.showDialog();

                if (ret == 0) {
                    //frame.dispose();//tắt cả frame khi kết thúc
                    Container parent = getParent();

                    if (parent != null) {
                        parent.remove(this); //xóa Play
                        parent.revalidate();      // cập nhật layout
                        parent.repaint();        // vẽ lại UI
                    }
                }
            });

            return;
        }

        panel.percent(currentTime);


        //random theo thời gian mili giây
        //if (random.nextInt(80) == 0) {//FPS : 2 note sát nhau
        if (currentTime - lastSpawnTime > level) { //Time
            int column;
            do {
                column = random.nextInt(6);
            } while (column == lastColumn);// ko cho 2 note liên tiếp cùng cột

            notes.add(new Note(column));
//            panel.MissAndCorrect(-1);
            lastColumn = column;

            lastSpawnTime = currentTime;
        }

        // cập nhật vị trí note
        for (Note n : notes) {
            n.update(SPEED);
        }


        // note đi qua mà không nhấn + xóa note khi qua vạch
        Iterator<Note> it = notes.iterator();

        while (it.hasNext()) {
            Note n = it.next();

            // Nếu note đã đi qua hit line mà chưa được hit
            if (n.isOut(panel.getHitLineY() + 5)) {
                panel.MissAndCorrect(0); // MISS
                if (score > 0) score -= 10;
                combo = 0;
                it.remove();

            }


        }

        panel.setScore(score);
        panel.setCombo(combo);
        panel.repaint();
    }



    // tăng tốc độ xử lí, bỏ hàm for để check
    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        // space - tạm dừng
        if (code == KeyEvent.VK_SPACE) {
            if (!isPaused) pauseGame();
            else resumeGame();
            return;
        }

        // nếu đang pause thì KHÔNG cho chơi
        if (isPaused) return;

        // chống giữ phím
        if (!keyPressed[code]) {
            keyPressed[code] = true;

            int index = keyMap[code];
            if (index != -1) {
                checkHit(index);
            }
        }
    }


    // Trả về score
    public int getScore(){return score;}

    //Kiểm tra note trúng vạch hit
    private void checkHit(int col) {
        int tmp; // hệ số điểm
        Iterator<Note> it = notes.iterator();

        while (it.hasNext()) {
            Note n = it.next();
            if (n.getCol() == col &&
                    n.isHittable(panel.getHitLineY())) {
                tmp = combo;
                if(tmp > 10)
                    score += 10*(tmp/10);
                else
                    score += 10;
                combo ++;

                panel.MissAndCorrect(1);
                it.remove();
                break;
            }

            if (n.getCol() == col &&
                    n.isHittable(panel.getHitLineY()) == false) {
                panel.MissAndCorrect(0);
                if(score > 0) score -= 10;// trừ điểm khi miss, min = 0
                combo = 0;
                it.remove();
                break;
            }


        }
        panel.repaint();


    }

    private void pauseGame() {
        isPaused = true;
        timer.stop();
        music.pause();

        playPause.setBounds(0, 0, 1400, 800);
        add(playPause);
        setComponentZOrder(playPause, 0);

        repaint();
    }

    private void resumeGame() {
        isPaused = false;
        timer.start();
        music.resume();

        remove(playPause);
        repaint();

        panel.requestFocusInWindow(); // lấy lại focus
    }

    @Override public void keyReleased(KeyEvent e) {
        // reset nút sau khi nhấn
        keyPressed[e.getKeyCode()] = false;
    }
    @Override public void keyTyped(KeyEvent e) {}
}
