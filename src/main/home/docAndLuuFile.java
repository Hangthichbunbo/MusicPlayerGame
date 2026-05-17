package main.home;

import java.io.*;
import java.util.ArrayList;

public class docAndLuuFile {

    public static ArrayList<SongScore> docFile(String nameFile) {
        ArrayList<SongScore> ds  = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(nameFile))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");

                if (parts.length == 2) {
                    String songId = parts[0];
                    int score = Integer.parseInt(parts[1]);

                    ds.add(new SongScore(songId, score));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return ds;
    }
    public static void ghiFile(String nameFile,ArrayList<SongScore> dsScore){
        try(BufferedWriter bw = new BufferedWriter(
                new FileWriter(nameFile)
        )){
            for (SongScore sc : dsScore){
                bw.write(sc.getId()+ ","+sc.getScore());
                bw.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void capNhatDiem(ArrayList<SongScore> dsScore, String songId, int score) {
        boolean found = false;

        for (SongScore sc : dsScore) {
            if (sc.getId().equals(songId)) {


                if (score > sc.getScore()) {
                    sc.setScore(score);
                }

                found = true;
                break;
            }
        }


        if (!found) {
            dsScore.add(new SongScore(songId, score));
        }
    }

}
