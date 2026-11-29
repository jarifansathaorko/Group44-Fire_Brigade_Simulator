package main.project.fire_brigade.Bushra;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class test extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/main/project/fire_brigade/Bushra/EmergencyCaller/ContactInformation.fxml")
        );
        Scene scene = new Scene(loader.load());
        stage.setTitle("Contact Information Test");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}