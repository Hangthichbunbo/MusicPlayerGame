package main.home;

public class SongScore {
    private String id;
    private int Score;

    public SongScore(String id ,int Score){
        this.id = id;
        this.Score = Score;
    }

    public void setScore(int score) {
        Score = score;
    }

    public String getId() {
        return id;
    }

    public int getScore() {
        return Score;
    }

    public void save(){
        System.out.println(id + " : " + Score);
    }
}
