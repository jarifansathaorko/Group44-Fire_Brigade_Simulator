package main.project.fire_brigade.Niha.controller_class.ControllRoomOperator;

import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import main.project.fire_brigade.Niha.model_class.FireFighter.Incident;

import java.awt.*;
import java.awt.event.ActionEvent;

public class SetIncidentPriorityViewController
{
    @javafx.fxml.FXML
    private Label SetIncidentPriority;
    @javafx.fxml.FXML
    private Label PriorityAssignment11;
    @javafx.fxml.FXML
    private Label PriorityAssignment1;
    @javafx.fxml.FXML
    private Label PriorityAssignment;
    @javafx.fxml.FXML
    private ComboBox<String> Critical;
    @javafx.fxml.FXML
    private TableColumn<Incident, String> Type;
    @javafx.fxml.FXML
    private TableColumn<Incident, String> CCurrentPriority;
    @javafx.fxml.FXML
    private TableColumn<Incident, String> IncidentId;
    @javafx.fxml.FXML
    private TableColumn<Incident, String> Location;

    @javafx.fxml.FXML
    public void initialize() {
        IncidentId.setCellValueFactory(new PropertyValueFactory<>("incidentId"));
        Type.setCellValueFactory(new PropertyValueFactory<>("type"));
        Location.setCellValueFactory(new PropertyValueFactory<>("location"));
        CCurrentPriority.setCellValueFactory(new PropertyValueFactory<>("currentPriority"));

        Critical.getItems().addAll(
                "Critical",
                "High",
                "Medium",
                "Low"
        );
        Critical.setValue("Critical");

        incidentTableView.getItems().addAll(
                new Incident("INC-101", "Building Fire", "Downtown Sector 4", "High"),
                new Incident("INC-102", "Gas Leak", "Industrial Zone B", "Medium"),
                new Incident("INC-103", "Road Accident", "Highway 12", "Low")
        );
    }


    @javafx.fxml.FXML
    public void ConfirmPriorityUpdateOnAction(ActionEvent actionEvent) {
        Incident selected = incidentTableView.getSelectionModel().getSelectedItem();
        String newPriority = Critical.getValue();

        if (selected != null && newPriority != null) {
            selected.setCurrentPriority(newPriority);
            incidentTableView.refresh();
        }
    }
    @javafx.fxml.FXML
    public void BackOnAction(ActionEvent actionEvent) {
    }
}