package ui;

import javafx.application.Platform;

public class MainController {

    public void onStart() {
        SceneManager.switchToSimulation();
    }

    public void onExit() {
        Platform.exit();
    }
}