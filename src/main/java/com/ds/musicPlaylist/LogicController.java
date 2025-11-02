package main.java.com.ds.musicPlaylist;

public class LogicController {

    private static LogicController controller;

    private LogicController() {
    }

    public static LogicController getController() {
        if (controller == null) {
            controller = new LogicController();
        }
        return controller;
    }

}
