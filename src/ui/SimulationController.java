package ui;


import engine.Simulation;
import engine.SimulationBuilder;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import model.WorldMap;

public class SimulationController {

    @FXML
    private GridPane mapGrid;

    private Timeline renderLoop;

    private Simulation simulation;
    private Thread simulationThread;

    private volatile boolean running = false;



    @FXML
    public void initialize() {
        simulation = new SimulationBuilder()
                .worldMap(new WorldMap(10,10))
                .creatureSpeed(1)
                .hitPoints(10)
                .attackPower(2)
                .attackRange(2)
                .herbivoreSpawnQty(1)
                .predatorSpawnQty(1)
                .rockSpawnQty(5)
                .treeSpawnQty(5)
                .grassSpawnQty(10)
                .build();

        simulationThread = new Thread(simulation);
        simulationThread.setDaemon(true);
        simulationThread.start();

        renderLoop = new Timeline(
                new KeyFrame(Duration.millis(500), e -> renderGrid()));
        renderLoop.setCycleCount(Animation.INDEFINITE);
        renderLoop.play();
    }

    private void renderGrid() {
        WorldMap map = simulation.getWorldMap();
        int height = map.getHeight();
        int width = map.getWidth();
        mapGrid.getChildren().clear();

        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {

                CellType cellType = map.getCellType(row,col);

                Pane cell = new Pane();
                cell.setPrefSize(30, 30);

                cell.setStyle("-fx-background-color: " + cellType.getColor());
                mapGrid.add(cell, col, row);
            }
        }

    }


    @FXML
    public void onPause() {
        simulation.pause();
    }

    /*
    Add fxml settings for it
    @FXML
    public void onResume() {
        simulation.resume();
    }
     */


    @FXML
    public void onExit() {
        simulation.stop();
        Platform.exit();
    }


}
