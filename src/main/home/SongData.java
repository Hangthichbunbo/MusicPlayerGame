// File: SongData.java
package main.home;

public class SongData {
    public String id;
    public String name;
    public String duration;
    public String imagePath;
    public String description;

    public SongData(String id, String name, String duration, String imagePath, String description) {
        this.id = id;
        this.name = name;
        this.duration = duration;
        this.imagePath = imagePath;
        this.description = description;
    }
}