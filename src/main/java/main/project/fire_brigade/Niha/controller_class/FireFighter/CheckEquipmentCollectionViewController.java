package main.project.fire_brigade.Niha.controller_class.FireFighter;

import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import main.project.fire_brigade.Niha.model_class.ControllRoomOperator.EmergencyReport;

import java.awt.event.ActionEvent;

public class CheckEquipmentCollectionViewController
{
    @javafx.fxml.FXML
    private TableColumn<Object, String> Status;
    @javafx.fxml.FXML
    private TableColumn<Object, String> Type;
    @javafx.fxml.FXML
    private Label CheckEquipmentCollection;
    @javafx.fxml.FXML
    private Label ReportSettings;
    @javafx.fxml.FXML
    private TableColumn<Object, String> EquipmentID;
    @javafx.fxml.FXML
    private TableColumn<Object, String> Date;
    @javafx.fxml.FXML
    private TableColumn<Object, String> Location;

    @javafx.fxml.FXML
    public void initialize() {
        EquipmentID.setCellValueFactory(new PropertyValueFactory<>("equipmentId"));
        Type.setCellValueFactory(new PropertyValueFactory<>("type"));
        Location.setCellValueFactory(new PropertyValueFactory<>("location"));
        Date.setCellValueFactory(new PropertyValueFactory<>("date"));
        Status.setCellValueFactory(new PropertyValueFactory<>("status"));

        equipmentTableView.getItems().addAll(
                new Equipment("EQ-101", "Breathing Apparatus", "Truck 01", "2026-11-29", "Checked"),
                new Equipment("EQ-102", "Thermal Camera", "Station Bay A", "2026-11-29", "Ready"),
                new Equipment("EQ-103", "Fire Hose 50m", "Truck 02", "2026-11-29", "Needs Inspection")
        );
    }

    @Deprecated
    public void IncidentOrDamageNoteOnAction(ActionEvent actionEvent) {
        Equipment selected = equipmentTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setStatus("Damaged / Incident Noted");
            equipmentTableView.refresh();
        }
    }

    @javafx.fxml.FXML
    public void GenerateReportOnAction(ActionEvent actionEvent) {
        EmergencyReport report = new EmergencyReport("REP-201", "Equipment Collection Report", "2026-11-29", "Total items checked: " + equipmentTableView.getItems().size());
        System.out.println("Generated: " + report);

    }
    @javafx.fxml.FXML
    public void BackOnAction(ActionEvent actionEvent) {

    }

}