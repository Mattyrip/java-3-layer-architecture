package Presentation;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class SceneManager {

    private final Stage primaryStage;
    private final Map<String, FXMLLoader> loaders = new HashMap<>();

    public SceneManager(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public void show(String fxmlName) {
        try {
            FXMLLoader loader = loaders.computeIfAbsent(fxmlName, this::loadFXML);
            Scene scene = new Scene(loader.getRoot());
            primaryStage.setScene(scene);
            primaryStage.centerOnScreen();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public <T> T getController(String fxmlName) {
        FXMLLoader loader = loaders.get(fxmlName);
        if (loader == null) return null;
        return loader.getController();
    }

    private FXMLLoader loadFXML(String fxmlName) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/" + fxmlName));
            loader.load();
            return loader;
        } catch (IOException e) {
            throw new RuntimeException("Cannot load FXML: " + fxmlName, e);
        }
    }
}
