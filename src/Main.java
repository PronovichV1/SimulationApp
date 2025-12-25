import engine.Actions;
import engine.Simulation;
import engine.SimulationBuilder;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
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
                .creatureSpeed(2)
                .hitPoints(100)
                .attackPower(20)
                .attackRange(1)
                .herbivoreSpawnQty(10)
                .predatorSpawnQty(5)
                .rockSpawnQty(15)
                .treeSpawnQty(22)
                .grassSpawnQty(55)
                .build();
        Actions actions = new Actions(simulation);
        actions.initAllObjectsAndEntity(simulation.getWorldMap());
        simulation.getWorldMap().getWorldMap().entrySet().stream().forEach(System.out::println);
    }
}