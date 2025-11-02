package main.java.com.ds.musicPlaylist;

import java.util.Scanner;

public class CommandLineController {

    private static CommandLineController controller;

    private CommandLineController() {
    }

    public static CommandLineController getController() {
        if (controller == null) {
            controller = new CommandLineController();
        }
        return controller;
    }

    public void startCLI(Logic logic) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("------------------");
        System.out.println("! Welcome to the Music Playlist!");
        System.out.println("Enter 'HELP' for a list of commands.");
        System.out.println("------------------");

        while (true) {
            String input = scanner.nextLine().trim();
            parseCommand(input , logic);
            if (input.equalsIgnoreCase("EXIT")) {
                System.out.println("Thank you for using the playlist manager.Goodbye!");
                break;
            }

        }
        scanner.close();
    }

    private void parseCommand(String input , Logic logic) {

        try {
            switch (input) {
                case "HELP":
                    System.out.println("Available commands: CreatePlaylist, Merge,ShuffleMerge , SortByName,SortByArtist,SortByRelease, Dislike, Like, NormalPlay,ShufflePlay , EXIT, AddToPlaylist, RemoveFromPlaylist, FilterByRelease, FilterByArtist, FilterByGenre ");
                    break;

                case "CreatePlaylist":
                    PlaylistManager.getManager().createPlaylist(logic);
                    System.out.println("Playlist created successfully.");
                    break;

                case "Like":
                    PlaylistManager.getManager().likeSong(logic);
                    System.out.println("Song liked and added to LikedSongs.");
                    break;

                case "Dislike":
                    PlaylistManager.getManager().disLikeSong(logic);
                    System.out.println("Song Disliked and removed from LikedSongs.");
                    break;

                case "RemoveFromPlaylist":
                    PlaylistManager.getManager().removeFromPlaylist(logic);
                    break;

                case "AddToPlaylist":
                    PlaylistManager.getManager().addToPlaylist(logic);
                    break;


                case "Merge":
                    PlaylistOperations.getOperations().mergePlaylists(logic);
                    System.out.println("Playlists merged successfully");
                    break;

                case "ShuffleMerge":
                    PlaylistOperations.getOperations().shuffleMerge(logic);
                    System.out.println("Playlists merged successfully");
                    break;

                case "SortByName":
                    PlaylistOperations.getOperations().sortNamePlaylist(logic);
                    System.out.println("Playlist sorted successfully");
                    break;

                case "SortByArtist":
                    PlaylistOperations.getOperations().sortArtistPlaylist(logic);
                    System.out.println("Playlist sorted successfully");
                    break;

                case "SortByRelease":
                    PlaylistOperations.getOperations().sortReleasePlaylist(logic);
                    System.out.println("Playlist sorted successfully");
                    break;

                case "FilterByRelease":
                    PlaylistOperations.getOperations().filterByRelease(logic);
                    System.out.println("Playlist filtered successfully");
                    break;

                case "FilterByArtist":
                    PlaylistOperations.getOperations().filterByArtist(logic);
                    System.out.println("Playlist filtered successfully");
                    break;

                case "FilterByGenre":
                    PlaylistOperations.getOperations().filterByGenre(logic);
                    System.out.println("Playlist filtered successfully");
                    break;

                case "NormalPlay":
                    PlaylistOperations.getOperations().normalPlay(logic);
                    System.out.println("Playlist played successfully");
                    break;

                case "ShufflePlay":
                    PlaylistOperations.getOperations().shufflePlay(logic);
                    System.out.println("Playlist played in shuffle mode successfully");
                    break;

                default:
                    throw new IllegalArgumentException("Unknown command: " + input + ". Enter 'HELP' for options.");
            }
        } catch (IllegalArgumentException e) {
            System.err.println("Error: unknown command! " );
        } catch (Exception e) {
            System.err.println("An internal error occurred. Try again.");
        }
    }
}