package main;
import main.home.*;
import main.piano.UniKeyController;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

import static main.home.docAndLuuFile.docFile;

public class frame_home extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainContainer;

    private String selectedNotePath = "src/assets/images/img_piano/icon1.png";
    private String selectedSongPath = "";
    private panel_level_selection pLevelSelect;

    private panel_home panelHome;

    private ArrayList<SongScore> dsScore = new ArrayList<>();

    public frame_home() {
        setTitle("Music Player");
        setSize(1400, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        cardLayout = new CardLayout();
        mainContainer = new JPanel(cardLayout);


        panelHome = new panel_home(this);
//        panel_home pHome = new panel_home(this);
        panel_note_selection pNote = new panel_note_selection(this);
        pLevelSelect = new panel_level_selection(this);

        mainContainer.add(panelHome, "HOME");
        mainContainer.add(pNote, "NOTE_SELECT");
        mainContainer.add(pLevelSelect, "LEVEL_SELECT");

        setLayout(new BorderLayout());
        add(mainContainer, BorderLayout.CENTER);

        dsScore = docFile("src/assets/data/dataScore.csv");

        for ( SongScore x : dsScore){
            System.out.println(x.getId()+" : "+x.getScore());
        }

        // KHÔNG setVisible(true) ở đây để tránh nháy màn hình
        // vì main() sẽ dùng LoadingScreen trước
    }

    public void switchPanel(String panelName) {
        cardLayout.show(mainContainer, panelName);
    }

    public String getSelectedNotePath() {
        return selectedNotePath;
    }

    public void setSelectedNotePath(String path) {
        this.selectedNotePath = path;
    }

    public String getSelectedSongPath() {
        return selectedSongPath;
    }

    public void setSelectedSongPath(String path) {
        this.selectedSongPath = path;
    }

    public panel_level_selection getLevelSelectionPanel() {
        return pLevelSelect;
    }

    public String getCurrentSongId() {
        return panelHome.getCurrentSongId();
    }

    public ArrayList<SongScore> getDsScore() {
        return dsScore;
    }

    public int getScoreBySongId(String songId) {
        for (SongScore sc : dsScore) {
            if (sc.getId().equals(songId)) {
                return sc.getScore();
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        UniKeyController.init();
        SwingUtilities.invokeLater(() -> {
            frame_home home = new frame_home();

            LoadingScreen loader = new LoadingScreen();
            loader.showLoading(7000, home);
        });
    }
}
