package main.project.fire_brigade.Bushra.controller_class.EmergencyCaller;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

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
    public void clearonaction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void SubmitVictimReportonaction(ActionEvent actionEvent) {
    }
}