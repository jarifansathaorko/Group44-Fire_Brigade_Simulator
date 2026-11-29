package main.project.fire_brigade.Niha.controller_class.ControllRoomOperator;

import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import main.project.fire_brigade.Niha.model_class.FireFighter.Incident;

import java.awt.*;
import java.awt.event.ActionEvent;

public class MonitorLiveIncidentsViewController
{
    @javafx.fxml.FXML
    private Label MonitorLiveIncident;
    @javafx.fxml.FXML
    private Label TotalActive4;
    @javafx.fxml.FXML
    private TableColumn<Incident, String> Type;
    @javafx.fxml.FXML
    private TableColumn<Incident, String> Priority;
    @javafx.fxml.FXML
    private TableColumn<Incident, String> ID;
    @javafx.fxml.FXML
    private TableColumn<Incident, String> Location;

    @javafx.fxml.FXML
    public void initialize() {
        ID.setCellValueFactory(new PropertyValueFactory<>("id"));
        Type.setCellValueFactory(new PropertyValueFactory<>("type"));
        Location.setCellValueFactory(new PropertyValueFactory<>("location"));
        Priority.setCellValueFactory(new PropertyValueFactory<>("priority"));
        incidentTableView.getItems().addAll(
                new Incident("INC-101", "Building Fire", "Downtown Sector 4", "High"),
                new Incident("INC-102", "Gas Leak", "Industrial Zone B", "Critical"),
                new Incident("INC-103", "Road Accident", "Highway 12", "Medium"),
                new Incident("INC-104", "Electrical Fire", "Market Street", "High")
        );

        TotalActive4.setText("Total Active: " + incidentTableView.getItems().size());
    }




    @javafx.fxml.FXML
    public void ViewDetailsOnAction(ActionEvent actionEvent) {

    }


    @javafx.fxml.FXML
    public void AcknowledgeOnAction(ActionEvent actionEvent) {
        Incident selected = incidentTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setPriority("Acknowledged");
            incidentTableView.refresh();
        }
    }

    @javafx.fxml.FXML
    public void BackOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void UpdateStatusOnAction(ActionEvent actionEvent) {
        Incident selected = incidentTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setPriority("In Progress");
            incidentTableView.refresh();
        }

    }
}