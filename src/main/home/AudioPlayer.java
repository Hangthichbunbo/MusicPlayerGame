package main.home;

import javax.sound.sampled.*;
import java.io.File;

// Trong file AudioPlayer.java
public class AudioPlayer {
    private Clip clip;

    public void playPreview(String filePath, int seconds) {
        try {
            stop(); // Luôn dừng cái cũ trước khi phát cái mới

            File musicPath = new File(filePath);
            if (musicPath.exists()) {
                AudioInputStream audioInput = AudioSystem.getAudioInputStream(musicPath);
                clip = AudioSystem.getClip();
                clip.open(audioInput);
                clip.start();

                // Luồng tự động dừng sau X giây
                new Thread(() -> {
                    try {
                        Thread.sleep(seconds * 1000); // Đổi thành 1000 cho đúng mili giây
                        if (clip != null && clip.isRunning()) {
                            clip.stop();
                        }
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }).start();
            }
        } catch (Exception e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    public void stop() {
        if (clip != null) {
            if (clip.isRunning()) {
                clip.stop();
            }
            clip.close();
            clip = null; // Giải phóng bộ nhớ
        }
    }

    public boolean isPlaying() {
        return clip != null && clip.isRunning();
    }
}