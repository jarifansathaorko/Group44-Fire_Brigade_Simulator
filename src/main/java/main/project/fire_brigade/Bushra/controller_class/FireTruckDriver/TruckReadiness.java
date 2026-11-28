package main.project.fire_brigade.Bushra.controller_class.FireTruckDriver;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;

public class TruckReadiness
{
    @javafx.fxml.FXML
    private ComboBox <String>fuellevelcombobox;
    @javafx.fxml.FXML
    private ComboBox <String>sirencombobox;
    @javafx.fxml.FXML
    private ComboBox <String>hoseconditioncombobox;
    @javafx.fxml.FXML
    private ComboBox <String>equipmentcombobox;
    @javafx.fxml.FXML
    private ComboBox <String>communicationcombobox;
    @javafx.fxml.FXML
    private ComboBox <String>lightcombobox;
    @javafx.fxml.FXML
    private ComboBox <String>pumpconditioncombobox;
    @javafx.fxml.FXML
    private ComboBox <String>watersupplycombobox;
    @javafx.fxml.FXML
    private ComboBox <String>engineconditioncombobox;

    @javafx.fxml.FXML
    public void initialize() {
        fuellevelcombobox.getItems().addAll("Full", "75%", "50%", "25%", "Low", "Empty");
        engineconditioncombobox.getItems().addAll("Excellent", "Good", "Fair", "Poor", "Not Working");
        watersupplycombobox.getItems().addAll("Full", "Adequate", "Low", "Empty");
        hoseconditioncombobox.getItems().addAll("Excellent", "Good", "Damaged", "Not Working");
        pumpconditioncombobox.getItems().addAll("Working", "Partially Working", "Not Working");
        equipmentcombobox.getItems().addAll("Complete", "Incomplete", "Missing", "Damaged");
        lightcombobox.getItems().addAll("Working", "Partially Working", "Not Working");
        sirencombobox.getItems().addAll("Working", "Partially Working", "Not Working");
        communicationcombobox.getItems().addAll("Working", "Partially Working", "Not Working");
    }

    @javafx.fxml.FXML
    public void clearonaction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void submitreadinessonaction(ActionEvent actionEvent) {
    }
}