package main.java.com.ds.musicPlaylist;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CsvReader {

        private static final String CSV_FILE_PATH = "musics.csv";

        public List<MusicNode> loadMusicNodes() {
            List<MusicNode> musicList = new ArrayList<>();
            String line;
            String csvSplitBy = ",";

            try (BufferedReader br = new BufferedReader(new FileReader(CSV_FILE_PATH))) {

                br.readLine();

                while ((line = br.readLine()) != null) {

                    String[] data = line.split(csvSplitBy);

                    if (data.length >= 6) {
                        try {
                            MusicNode newNode = new MusicNode(
                                    data[0].trim(), // artist_name
                                    data[1].trim(), // track_name
                                    data[2].trim(), // release_date
                                    data[3].trim(), // genre
                                    data[4].trim(), // len
                                    data[5].trim()  // topic
                            );
                            musicList.add(newNode);
                        } catch (Exception e) {
                            System.err.println("error in creating arraylist");
                        }
                    } else {
                        System.err.println("SKIPPED: Incomplete line with less than 6 columns");
                    }
                }

            } catch (IOException e) {
                System.err.println("ERROR: Could not find or read the file " + "musics.csv");
                e.printStackTrace();
            }

            return musicList;
        }

}
