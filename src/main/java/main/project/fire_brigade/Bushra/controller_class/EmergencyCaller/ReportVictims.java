package main.project.fire_brigade.Bushra.controller_class.EmergencyCaller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import main.project.fire_brigade.HelloApplication;

import java.io.IOException;

public class ReportVictims
{
    @javafx.fxml.FXML
    private TextField injuredpeopletextfield;
    @javafx.fxml.FXML
    private ComboBox <String>victimconditioncombobox;
    @javafx.fxml.FXML
    private TextField victiminformationtextfeild;
    @javafx.fxml.FXML
    private TextArea victioninformationtextarea;

    @javafx.fxml.FXML
    public void initialize() {
        victimconditioncombobox.getItems().addAll("Conscious", "Unconscious", "Minor Injury", "Serious Injury", "Critical Condition", "Trapped", "Missing", "No Victim Found");
    }

    @javafx.fxml.FXML
    public void clearonaction() {
        victiminformationtextfeild.clear();
        injuredpeopletextfield.clear();
        victimconditioncombobox.setValue(null);
        victioninformationtextarea.clear();
    }

    @javafx.fxml.FXML
    public void SubmitVictimReportonaction() {
        String info = victiminformationtextfeild.getText();
        String injured = injuredpeopletextfield.getText();
        String condition = victimconditioncombobox.getValue();
        String additional = victioninformationtextarea.getText();

        if (info.isEmpty() || injured.isEmpty() || condition == null) {
            new Alert(Alert.AlertType.WARNING, "Please fill in all required fields.").show();
            return;
        }

        new Alert(Alert.AlertType.INFORMATION, "Victim report submitted!").show();
        clearonaction();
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