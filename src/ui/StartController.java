package ui;

import javafx.application.Platform;
import javafx.fxml.FXML;


public class StartController {

    @FXML
    public void onStart() throws Exception {
        Main.showSimulationScene();
    }

    @FXML
    public void onExit() {
        Platform.exit();
    }
}