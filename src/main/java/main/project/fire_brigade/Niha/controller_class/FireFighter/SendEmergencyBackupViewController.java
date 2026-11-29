package main.project.fire_brigade.Niha.controller_class.FireFighter;

import com.sun.net.httpserver.Request;
import javafx.scene.control.ComboBox;
import main.project.fire_brigade.Niha.model_class.FireFighter.Incident;

import java.awt.*;
import java.awt.event.ActionEvent;

public class SendEmergencyBackupViewController
{
    @javafx.fxml.FXML
    private ComboBox<String> PersonalDB;
    @javafx.fxml.FXML
    private ComboBox<String> EmergencyRestoration;
    @javafx.fxml.FXML
    private Label SendEmergencyBackUp;
    @javafx.fxml.FXML
    private Label ReasonForRequest;
    @javafx.fxml.FXML
    private Label EmergencyAction;
    @javafx.fxml.FXML
    private Label EmergancyBackupSummary;
    @javafx.fxml.FXML
    private Label Component;

    @javafx.fxml.FXML
    public void initialize() {
            PersonalDB.getItems().addAll(
                    "Personal DB",
                    "Incident Records",
                    "Equipment Inventory",
                    "Dispatch Logs"
            );
            PersonalDB.setValue("Personal DB");

            EmergencyRestoration.getItems().addAll(
                    "Emergency Restoration",
                    "System Crash",
                    "Data Corruption",
                    "Critical Backup"
            );
            EmergencyRestoration.setValue("Emergency Restoration");
        }
    public void SendEmergencyBackupOnAction(ActionEvent actionEvent) {
        String selectedComponent = PersonalDB.getValue();
        String selectedReason = EmergencyRestoration.getValue();

        if (selectedComponent == null || selectedReason == null) {
            return;
        }

        Request emergencyBackup = new Request("REQ-201", "FF-101", selectedComponent, selectedReason, "Sent");

        EmergancyBackupSummary.setText("Emergency Backup Sent: " + selectedComponent + " | Reason: " + selectedReason);
    }

    @javafx.fxml.FXML
    public void BackOnAction(ActionEvent actionEvent) {
    }
}