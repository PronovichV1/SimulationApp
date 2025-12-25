package ui;

import javafx.fxml.FXML;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class SimulationController {

    private SimulationManager simulationManager = new SimulationManager();
    private static final int TILE_SIZE = 30;
    private int width;
    private int height;

    @FXML
    private GridPane grid;

    @FXML
    public void initialize() {
        width = simulationManager.getMapWidth();
        height = simulationManager.getMapHeight();
        buildGrid();
    }


    private void buildGrid() {
        /// Create UI Grid in Future
        grid.getChildren().clear();
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {

                Pane cell = new Pane();
                cell.setPrefSize(TILE_SIZE, TILE_SIZE);

                cell.setStyle(
                        "-fx-border-color: black;" +
                                "-fx-background-color: lightgray;"
                );
                grid.add(cell, col, row);
            }
        }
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
