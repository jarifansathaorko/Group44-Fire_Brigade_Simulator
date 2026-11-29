package main.project.fire_brigade.Niha.controller_class.ControllRoomOperator;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;


import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.cell.PropertyValueFactory;
import main.project.fire_brigade.Niha.model_class.ControllRoomOperator.ResponseTeam;
import main.project.fire_brigade.Niha.model_class.FireFighter.Incident;

import javax.swing.text.View;

public class AssignResponseTeamViewController {

    @javafx.fxml.FXML
    private ComboBox<String> AlphaSquard;

    @javafx.fxml.FXML
    private TextField AssignmentNotes;

    @javafx.fxml.FXML
    private TableColumn<Incident, String> IncidentID;

    @javafx.fxml.FXML
    private TableColumn<Incident, String> Location;

    @javafx.fxml.FXML
    private TableColumn<Incident, String> Type;

    @javafx.fxml.FXML
    private TableColumn<Incident, String> CurrentPriority;

    @javafx.fxml.FXML
    private Button AssignResponseTeam;

    @javafx.fxml.FXML
    public void initialize() {
        AlphaSquard.getItems().addAll("Alpha Squad", "Bravo Squad", "Charlie Squad", "Delta Squad");

        IncidentID.setCellValueFactory(new PropertyValueFactory<>("incidentId"));
        Location.setCellValueFactory(new PropertyValueFactory<>("location"));
        Type.setCellValueFactory(new PropertyValueFactory<>("incidentType"));
        CurrentPriority.setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    @javafx.fxml.FXML
    public void AssignResponseTeamOnAction(ActionEvent actionEvent) {
        String selectedSquad = AlphaSquard.getValue();
        String notes = AssignmentNotes.getText();

        if (selectedSquad == null || notes.isEmpty()) {
            return;
        }

        ResponseTeam assignedTeam = new ResponseTeam("T-01", selectedSquad, 6);
        System.out.println("Assigned: " + assignedTeam + " | Notes: " + notes);
    }

    @javafx.fxml.FXML
    public void BackOnAction(ActionEvent actionEvent) {
    }
}