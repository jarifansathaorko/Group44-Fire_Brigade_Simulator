package main.project.fire_brigade.Bushra.controller_class.EmergencyCaller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
import main.project.fire_brigade.HelloApplication;

import java.io.IOException;

public class DispatcherQueries
{
    @javafx.fxml.FXML
    private TextArea additionalinformationtextarea;
    @javafx.fxml.FXML
    private TextArea yourresponsetextarea;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void SubmitResponseonaction() {
        String response = yourresponsetextarea.getText();
        String extraInfo = additionalinformationtextarea.getText();

        if (response.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please write your response.").show();
            return;
        }

        new Alert(Alert.AlertType.INFORMATION, "Response submitted!").show();
        clearonaction();

    }

    @javafx.fxml.FXML
    public void clearonaction() {
        yourresponsetextarea.clear();
        additionalinformationtextarea.clear();
    }

    @javafx.fxml.FXML
    public void backonaction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Bushra/EmergencyCaller/EmergencyCallerDashboard.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();

    }
}