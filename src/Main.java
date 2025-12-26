import behavioral.BfsSearchingStrategy;
import engine.Actions;
import engine.Simulation;
import engine.SimulationBuilder;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import model.Grass;
import model.Herbivore;
import model.WorldMap;
import ui.SceneManager;


public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        SceneManager.setStage(stage);
        SceneManager.switchToMain();
        stage.setTitle("Simulation");
        stage.show();
    }


    public static void main(String[] args) {
        ///launch();

        Simulation simulation = new SimulationBuilder()
                .worldMap(new WorldMap(10,10))
                .creatureSpeed(1)
                .hitPoints(10)
                .attackPower(2)
                .attackRange(1)
                .herbivoreSpawnQty(6)
                .predatorSpawnQty(2)
                .rockSpawnQty(10)
                .treeSpawnQty(5)
                .grassSpawnQty(10)
                .build();
        Actions actions = new Actions(simulation);
        actions.initAllObjectsAndEntity(simulation.getWorldMap());
        simulation.getWorldMap().getWorldMap().entrySet().stream().forEach(System.out::println);

    }
}