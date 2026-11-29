package main.project.fire_brigade.Niha.controller_class.FireFighter;

import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import main.project.fire_brigade.Niha.model_class.FireFighter.Incident;

import java.awt.event.ActionEvent;

public class ViewIncidentDetailsViewController
{
    @javafx.fxml.FXML
    private Label ViewIncidentDetails;
    @javafx.fxml.FXML
    private ComboBox<String> selectIncidentComboBox;
    @javafx.fxml.FXML
    private TextField GererateIncidentReport;
    @javafx.fxml.FXML
    private Label TimeLine;
    @javafx.fxml.FXML
    private Label FilterEvents;
    @javafx.fxml.FXML
    private Label selectIncident;
    @javafx.fxml.FXML
    private Label DetailDescripstion;
    @javafx.fxml.FXML
    private TextField IncidentAction;

    @javafx.fxml.FXML
    public void initialize() {
        selectIncidentComboBox.getItems().addAll(
                "INC-101 - Building Fire",
                "INC-102 - Gas Leak",
                "INC-103 - Road Accident",
                "INC-104 - Electrical Hazard"
        );
        selectIncidentComboBox.setValue("INC-101 - Building Fire");

        IncidentAction.setPromptText("Enter action note");
        GererateIncidentReport.setPromptText("Report summary");
        selectIncidentComboBox.setOnAction(event -> {
            String selected = selectIncidentComboBox.getValue();
            if (selected != null) {
                Incident currentIncident = new Incident(
                        selected.split(" - ")[0], // incidentId
                        "Sector 4",                     // location
                        selected.split(" - ")[1], // incidentType
                        "Active",                      // status
                        "High"                        // priority
                );
                DetailDescripstion.setText("Incident: " + currentIncident.getIncidentId()
                        + " | Type: " + currentIncident.getType()
                        + " | Location: " + currentIncident.getLocation());
            }
        });
    }

    @javafx.fxml.FXML
    public void BackOnAction(ActionEvent actionEvent) {
    }

}