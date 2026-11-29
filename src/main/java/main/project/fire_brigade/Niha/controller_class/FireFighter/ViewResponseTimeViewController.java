package main.project.fire_brigade.Niha.controller_class.FireFighter;

import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import main.project.fire_brigade.Niha.model_class.FireFighter.EmergencyUpdate;

import java.awt.event.ActionEvent;

public class ViewResponseTimeViewController
{
    @javafx.fxml.FXML
    private Label ViewResponseTime;
    @javafx.fxml.FXML
    private ComboBox<String> componentComboBox;
    @javafx.fxml.FXML
    private TableView<EmergencyUpdate> eventLogTableView;
    @javafx.fxml.FXML
    private TableColumn<EmergencyUpdate, String> EventLog;
    @javafx.fxml.FXML
    private TextField Refreshdata;
    @javafx.fxml.FXML
    private Label Component;
    @javafx.fxml.FXML
    private Label LogDuration;

    @javafx.fxml.FXML
    public void initialize() {
        componentComboBox.getItems().addAll(
                "Dispatch System",
                "Response Team",
                "Equipment Unit",
                "Control Room"
        );
        componentComboBox.setValue("Dispatch System");
        EventLog.setCellValueFactory(new PropertyValueFactory<>("updateMessage"));
        Refreshdata.setPromptText("Enter log duration or filter note");
        // CREATE INSTANCES HERE to populate the response time event log table
        eventLogTableView.getItems().addAll(
                new EmergencyUpdate("Dispatch System: Alert acknowledged in 18s (INC-101)"),
                new EmergencyUpdate("Response Team: Alpha Squad departed station in 1m 45s"),
                new EmergencyUpdate("Equipment Unit: Truck 01 arrived on scene in 6m 12s"),
                new EmergencyUpdate("Control Room: Backup request verified in 32s")
        );
        // Log a new update instance whenever the user switches component
        componentComboBox.setOnAction(event -> {
            String selectedComponent = componentComboBox.getValue();
            if (selectedComponent != null) {
                eventLogTableView.getItems().add(
                        new EmergencyUpdate(selectedComponent + ": Response time metrics refreshed")
                );
            }
        });
    }

    @javafx.fxml.FXML
    public void RefreshDataOnAction(ActionEvent actionEvent) {
        String selectedComponent = componentComboBox.getValue();
        String durationNote = Refreshdata.getText();

        if (selectedComponent != null) {
            String message = selectedComponent + " - Response Time Logged"
                    + (durationNote.isEmpty() ? "" : " (" + durationNote + ")");
            // CREATE THE INSTANCE HERE
            EmergencyUpdate newLog = new EmergencyUpdate(message);
            eventLogTableView.getItems().add(newLog);

            LogDuration.setText("Log Duration: " + (durationNote.isEmpty() ? "Real-time" : durationNote));
            Refreshdata.clear();
        }
    }

    @javafx.fxml.FXML
    public void BackOnAction(ActionEvent actionEvent) {
    }
}