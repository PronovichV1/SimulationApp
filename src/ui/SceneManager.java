package ui;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneManager {
    private static Stage stage;

    public static void setStage(Stage primaryStage) {
        stage = primaryStage;
    }

    public static void switchToMain() {
        loadScene("/ui/main-view.fxml");
    }

    public static void switchToSimulation() {
        loadScene("/ui/simulation-view.fxml");
    }

    private static void loadScene(String fxml) {
        try {
            Scene scene = new Scene(
                    FXMLLoader.load(SceneManager.class.getResource(fxml))
            );
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
