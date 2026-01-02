package ui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) throws Exception {
        primaryStage = stage;
        showStartScene();
        stage.show();



    }

    public static void showStartScene() throws Exception {
        FXMLLoader loader = new FXMLLoader(
                Main.class.getResource("/resources/start.fxml")
        );

        Scene scene = new Scene(loader.load(), 600, 400);
        primaryStage.setTitle("Simulation");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void showSimulationScene() throws Exception {
        FXMLLoader loader = new FXMLLoader(
                Main.class.getResource("/resources/simulation.fxml")
        );
        Scene scene = new Scene(loader.load(), 600, 400);
        primaryStage.setScene(scene);
    }

    public static void main(String[] args) {
        launch(args);
    }
}