package ui;

import javafx.fxml.FXML;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class SimulationController {

    private SimulationManager simulationManager = new SimulationManager();

    @FXML
    private GridPane grid;

    @FXML
    public void initialize() {
        buildGrid();
    }

    private void buildGrid() {
        /// Create UI Grid in Future
    }

    public void onStart() {
        simulationManager.start();
    }

    public void onPause() {
        simulationManager.pause();
    }

    public void onReturn() {
        simulationManager.stop();
        SceneManager.switchToMain();
    }
}
