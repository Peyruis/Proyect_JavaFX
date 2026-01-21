package org.example.bankingapp.Apply;

import Pathz.PATH;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import org.example.bankingapp.Scenes.SceneManager;

import java.io.IOException;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;


public class App extends Application {


    public static void main(String[] args) {

        launch();
    }


    public void start(Stage stage) {
        SceneManager.init(stage);
        SceneManager.switchScenes(PATH.FXML_LOGIN_RESOURCE,"LOGIN");

    }

    public static void showMessage(String title, String content, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }



/*
*
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(PATH.FXML_LOGIN_RESOURCE));

            Parent root = loader.load();

            Scene scene = new Scene(root,740,680);

            scene.getStylesheets().add(getClass().getResource(PATH.CSS_LOGIN_RESOURCE).toExternalForm());


            stage.setTitle("Hello!");
            stage.setScene(scene);
            stage.show();

        } catch (IOException ex) {
            ex.printStackTrace();
        }
*
* */

}
