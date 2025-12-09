package Presentation;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    public static SceneManager sceneManager;

    @Override
    public void start(Stage stage) {
        sceneManager = new SceneManager(stage);
        sceneManager.show("login-view.fxml");  // Start from login
        stage.setTitle("School App");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
