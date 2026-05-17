package main.piano;

import javax.swing.*;
import java.awt.*;
import java.util.List;


public class GamePanel extends JPanel {

    // Danh sách các note cần vẽ
    private List<Note> notes;

    private int score;
    private int combo;
    private Image background;
    private Image noteImage;
    private String fileBackground;
    private String fileNote;


    private final int WIDTH = 1400;
    private final int HEIGHT = 800;
    private final int COLS = 6;
    private final int COL_WIDTH =  160;
    private final int NOTE_WIDTH = 100;
    private final int NOTE_HEIGHT = 100;
    private final int HIT_LINE_Y = 600;

    private int status = -1;
    private double time = 0;
    private double longTime = 1;
    private final String[] KEYS = {"A", "S", "D", "J", "K", "L"};


    public GamePanel(List<Note> notes) {
        this.notes = notes;

        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setFocusable(true);

        setOpaque(false);


    }


    //Cập nhật điểm số
    public void setScore(int score) {
        this.score = score;
    }
    //Cập nhật combo
    public void setCombo(int combo) {this.combo = combo;}



    //Cập nhật note -> lấy địa chỉ note
    public void setNote(String fileNote){
        this.fileNote = fileNote;
        noteImage = new ImageIcon(fileNote).getImage();
    }

    //Hàm vẽ của Swing (được gọi mỗi frame)
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Graphics2D vẽ độ dày cột
        Graphics2D g3 = (Graphics2D) g;

        // LINE CỘT
        g3.setColor(Color.WHITE);
        g3.setStroke(new BasicStroke(3)); // độ dày cột

        int FIRST = (WIDTH - COL_WIDTH * COLS)/2 + 25; // tọa độ cột đầu tiên

        // các line dọc
        for (int i = 0; i < COLS; i++) {
            g3.drawLine(FIRST + i * COL_WIDTH + NOTE_WIDTH / 2, 0,
                    FIRST + i * COL_WIDTH + NOTE_WIDTH / 2, HEIGHT - 100);
        }

        // HIT LINE
        g3.setColor(Color.YELLOW);
        g3.setStroke(new BasicStroke(5)); // dày hơn để nổi bật

        g3.drawLine(FIRST + 50, HIT_LINE_Y,
                FIRST + COL_WIDTH * 5 + 50, HIT_LINE_Y);

        // Vẽ các note
        for (Note n : notes) {
            int x = n.getCol() * COL_WIDTH + FIRST;
            int y = n.getY();

            Graphics2D g2 = (Graphics2D) g.create();

//            Shape circle = new java.awt.geom.Ellipse2D.Float(x, y, NOTE_WIDTH, NOTE_HEIGHT);
//            g2.setClip(circle);
            g2.drawImage(noteImage, x, y, NOTE_WIDTH, NOTE_HEIGHT, this);

            g2.dispose();
        }


        g.setFont(new Font("Arial", Font.BOLD, 28));

        // căn giữa chữ
        FontMetrics fm = g.getFontMetrics();

        for (int i = 0; i < COLS; i++) {
            String key = KEYS[i];

            int x = FIRST + i * COL_WIDTH + 40;
            int y = HIT_LINE_Y + 150;

            // chữ
            g.setColor(Color.WHITE);
            g.drawString(key, x, y);
        }
        // Vẽ điểm số
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 20, 30);
        if(combo < 20)
            g.drawString("+ 10", 20, 60);
        else{
            g.setColor(Color.YELLOW);
            g.drawString("+ " + (combo/10)*10, 20, 60);
        }

        g.setColor(Color.WHITE);
        g.drawString("Space to exit", 1170, 60);

        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString(String.format("%.2f %%", (time / longTime) * 100), 1200, 30);
        if((time / longTime) * 100 >= 50){
            g.setColor(Color.GREEN);
            g.drawString(String.format("%.2f %%", (time / longTime) * 100), 1200, 30);
        }
        if((time / longTime) * 100 >= 90){
            g.setColor(Color.PINK);
            g.drawString(String.format("%.2f %%", (time / longTime) * 100), 1200, 30);
        }


        // miss and correct
        g.setFont(new Font("Arial", Font.BOLD, 30));
        if (status == 1) {
            g.setColor(Color.GREEN);
            g.drawString("Hoàn hảo", WIDTH/2 - 75, 450);
        } else if (status == 0) {
            g.setColor(Color.RED);
            g.drawString("Thất bại", WIDTH/2 - 65, 450);
        }

        // Combo
        g.setFont(new Font("Arial", Font.BOLD, 35));
        if(combo >= 10){
            g.setColor(Color.YELLOW);
            g.drawString("COMBO", WIDTH/2 - 75, 100);
            g.drawString("" + combo, WIDTH/2 - 30, 140);
        }

    }


    // value đúng - good hoặc sai - miss
    public void MissAndCorrect(int value) {
        this.status = value;
    }
    public void lengthOfTime(double value) { this.longTime = value;} // thời gian bài hát
    public void percent(double t){this.time = t;} // thời gian hiện tại

    // Trả về vị trí vạch hit trục Y
    public int getHitLineY() {
        return HIT_LINE_Y;
    }

}
