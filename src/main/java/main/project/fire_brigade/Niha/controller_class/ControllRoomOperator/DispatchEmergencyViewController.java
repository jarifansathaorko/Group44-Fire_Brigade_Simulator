package main.project.fire_brigade.Niha.controller_class.ControllRoomOperator;

import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import main.project.fire_brigade.Niha.model_class.ControllRoomOperator.Dispatch;
import org.w3c.dom.Text;

import java.awt.event.ActionEvent;
import java.time.LocalDateTime;

public class DispatchEmergencyViewController
{
    @javafx.fxml.FXML
    private ComboBox<String> AlphaSquad;
    @javafx.fxml.FXML
    private TableColumn<Dispatch, String> DispatchStatus;
    @javafx.fxml.FXML
    private TableColumn<Dispatch, String> DispatchTime;
    @javafx.fxml.FXML
    private Text IncidentId;
    @javafx.fxml.FXML
    private TableColumn<Dispatch, String> DispatchID;
    @javafx.fxml.FXML
    private TableColumn<Dispatch, String> IncidentID;
    @javafx.fxml.FXML
    private Text DispatchEmergency;
    @javafx.fxml.FXML
    private Text DispatchId;

    @javafx.fxml.FXML
    public void initialize() {
        responseTeamComboBox.getItems().addAll("Alpha Squad", "Bravo Squad", "Charlie Squad", "Delta Squad");
    }

    @javafx.fxml.FXML
    public void SendDispatchOnAction(ActionEvent actionEvent) {
        String dispatchId = dispatchIdTextField.getText();
        String incidentId = incidentIdTextField.getText();
        String selectedTeam = AlphaSquad.getValue();

        if (dispatchId.isEmpty() || incidentId.isEmpty() || selectedTeam == null) {
            return;
        }
        Dispatch newDispatch = new Dispatch(dispatchId, incidentId, LocalDateTime.now(), "Dispatched (" + selectedTeam + ")");
        dispatchTableView.getItems().add(newDispatch);
    }

    }

    @javafx.fxml.FXML
    public void BackOnAction(ActionEvent actionEvent) {
    }
}