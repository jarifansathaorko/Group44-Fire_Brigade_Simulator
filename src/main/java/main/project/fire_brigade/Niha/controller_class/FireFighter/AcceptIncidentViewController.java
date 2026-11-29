package main.project.fire_brigade.Niha.controller_class.FireFighter;

import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import main.project.fire_brigade.Niha.model_class.FireFighter.Incident;

import java.awt.event.ActionEvent;

public class AcceptIncidentViewController
{
    @javafx.fxml.FXML
    private TableColumn<Incident, String> CurrentPriority;
    @javafx.fxml.FXML
    private TableColumn<Incident, String> Type;
    @javafx.fxml.FXML
    private TextField AcceptSelectedIncident;
    @javafx.fxml.FXML
    private TableColumn<Incident, String> IncidentID;
    @javafx.fxml.FXML
    private TableColumn<Incident, String> Location;

    @javafx.fxml.FXML
    public void initialize() {
        IncidentID.setCellValueFactory(new PropertyValueFactory<>("incidentId"));
        Type.setCellValueFactory(new PropertyValueFactory<>("type"));
        Location.setCellValueFactory(new PropertyValueFactory<>("location"));
        CurrentPriority.setCellValueFactory(new PropertyValueFactory<>("currentPriority"));

        AcceptSelectedIncident.setPromptText("Accept selected Incident");

        incidentTableView.getItems().addAll(
                new Incident("INC-101", "Building Fire", "Downtown Sector 4", "High"),
                new Incident("INC-102", "Gas Leak", "Industrial Zone B", "Critical"),
                new Incident("INC-103", "Road Accident", "Highway 12", "Medium")
        );
    }

    @javafx.fxml.FXML
    public void AcceptIncidentOnAction(ActionEvent actionEvent) {
        Incident selected = incidentTableView.getSelectionModel().getSelectedItem();
        String note = AcceptSelectedIncident.getText();

        if (selected != null) {
            selected.setCurrentPriority("Accepted" + (note.isEmpty() ? "" : " (" + note + ")"));
            incidentTableView.refresh();
            AcceptSelectedIncident.clear();
        }

    }

    @javafx.fxml.FXML
    public void BackOnAction(ActionEvent actionEvent) {
    }
}