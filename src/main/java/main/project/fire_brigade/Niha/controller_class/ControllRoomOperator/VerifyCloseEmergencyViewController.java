package main.project.fire_brigade.Niha.controller_class.ControllRoomOperator;

import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import main.project.fire_brigade.Niha.model_class.FireFighter.Incident;

import java.awt.event.ActionEvent;

public class VerifyCloseEmergencyViewController
{
    @javafx.fxml.FXML
    private Label VerifyCloseEmergency;
    @javafx.fxml.FXML
    private Label ActiveIncidents;
    @javafx.fxml.FXML
    private TableColumn<Object, String> Status;
    @javafx.fxml.FXML
    private TableColumn<Object, String> Type;
    @javafx.fxml.FXML
    private TextField ClosureNote;
    @javafx.fxml.FXML
    private TableColumn<Object, String> IncidenID;
    @javafx.fxml.FXML
    private Label ClosureVerification;
    @javafx.fxml.FXML
    private TableColumn<Object, String> Location;

    @javafx.fxml.FXML
    public void initialize() {
        IncidenID.setCellValueFactory(new PropertyValueFactory<>("incidentId"));
        Type.setCellValueFactory(new PropertyValueFactory<>("type"));
        Location.setCellValueFactory(new PropertyValueFactory<>("location"));
        Status.setCellValueFactory(new PropertyValueFactory<>("status"));

        ClosureNote.setPromptText("Enter closure note here");
        incidentTableView.getItems().addAll(
                new Incident("INC-101", "Building Fire", "Downtown Sector 4", "Active"),
                new Incident("INC-102", "Gas Leak", "Industrial Zone B", "Controlled"),
                new Incident("INC-103", "Road Accident", "Highway 12", "Active")
        );
    }

    @javafx.fxml.FXML
    public void VarifyandCloseIncidentOnAction(ActionEvent actionEvent) {
        Incident selected = incidentTableView.getSelectionModel().getSelectedItem();
        String note = ClosureNote.getText();

        if (selected != null && !note.isEmpty()) {
            selected.setStatus("Closed (" + note + ")");
            incidentTableView.refresh();
            ClosureNote.clear();
        }

    }

    @javafx.fxml.FXML
    public void BackOnAction(ActionEvent actionEvent) {

    }
}