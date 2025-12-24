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
        WorldMap worldMap = new WorldMap(12,12);
        WorldMap.getInstance().getCell(11);
    }
}