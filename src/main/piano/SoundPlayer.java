package main.piano;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.io.File;

public class SoundPlayer {

    private Clip clip;
    private String song;

    // lưu vị trí khi pause
    private long currentFrame = 0;

    public void setSong(String song){
        this.song = song;
    }

    public void play() {
        try {
            AudioInputStream audio = AudioSystem.getAudioInputStream(new File(song));
            clip = AudioSystem.getClip();
            clip.open(audio);

            currentFrame = 0; // reset
            clip.setMicrosecondPosition(0);

            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void pause() {
        if (clip != null && clip.isRunning()) {
            currentFrame = clip.getMicrosecondPosition();
            clip.stop();
        }
    }

    public void resume() {
        if (clip != null) {
            clip.setMicrosecondPosition(currentFrame);
            clip.start();
        }
    }


    public void stop() {
        if (clip != null) {
            clip.stop();
            clip.close();
        }
    }

    public long getDuration() {
        if (clip != null) {
            return clip.getMicrosecondLength() / 1000; // ms
        }
        return 0;
    }

    public long getCurrentTime() {
        if (clip != null) {
            return clip.getMicrosecondPosition() / 1000;
        }
        return 0;
    }

    public boolean isFinished() {
        return clip != null && !clip.isRunning()
                && clip.getMicrosecondPosition() >= clip.getMicrosecondLength();
    }
}