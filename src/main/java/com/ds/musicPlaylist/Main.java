package main.java.com.ds.musicPlaylist;// Main.java یا cli/MainCLI.java

import java.util.List;

public class Main {
    public static void main(String[] args) {
        CsvReader reader = new CsvReader();
        List<MusicNode> allSongs = reader.loadMusicNodes();
        Logic logic = new Logic();
        for (MusicNode musicNode : allSongs){
            logic.getMusics().add(musicNode);
        }
        if (!allSongs.isEmpty()) {
            System.out.println("Successfully loaded " + allSongs.size() + " songs.");

        } else {
            System.out.println("No songs loaded. Check CSV file or path.");
        }

        CommandLineController.getController().startCLI(logic);
    }
}