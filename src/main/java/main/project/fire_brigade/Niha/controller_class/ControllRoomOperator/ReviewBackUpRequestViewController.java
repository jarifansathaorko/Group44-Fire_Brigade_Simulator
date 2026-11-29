package main.project.fire_brigade.Niha.controller_class.ControllRoomOperator;
import javafx.event.ActionEvent;
import com.sun.net.httpserver.Request;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;

import java.awt.*;
import javafx.event.ActionEvent;

public class ReviewBackUpRequestViewController
{
    @javafx.fxml.FXML
    private Label ReviewBackupRequests;
    @javafx.fxml.FXML
    private Label PendingBackupRequests;
    @javafx.fxml.FXML
    private TableColumn<Request, String> Status;
    @javafx.fxml.FXML
    private TableColumn<Request, String> RequestID;
    @javafx.fxml.FXML
    private TableColumn<Request, String> RequestingUnit;
    @javafx.fxml.FXML
    private Label VBox;
    @javafx.fxml.FXML
    private TableColumn<Request, String> IncidentId;
    @javafx.fxml.FXML
    private TableColumn<Request, String> Location;

    @javafx.fxml.FXML
    public void initialize() {
        RequestID.setCellValueFactory(
                new PropertyValueFactory<>("requestId")
        );

        IncidentId.setCellValueFactory(
                new PropertyValueFactory<>("incidentId")
        );

        RequestingUnit.setCellValueFactory(
                new PropertyValueFactory<>("requestingUnit")
        );

        Location.setCellValueFactory(
                new PropertyValueFactory<>("location")
        );

        Status.setCellValueFactory(
                new PropertyValueFactory<>("status")
        );

    }
    }

    @javafx.fxml.FXML
    @FXML
    public void BackOnAction(ActionEvent actionEvent) {

    }

    @javafx.fxml.FXML
    public void ApproveRequestOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void EscalateOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void DenyRequestOnAction(ActionEvent actionEvent) {
    }
}public class ReviewBackUpRequestViewController
{
    @javafx.fxml.FXML
    private Label ReviewBackupRequests;
    @javafx.fxml.FXML
    private Label PendingBackupRequests;
    @javafx.fxml.FXML
    private TableColumn<Request, String> Status;
    @javafx.fxml.FXML
    private TableColumn<Request, String> RequestID;
    @javafx.fxml.FXML
    private TableColumn<Request, String> RequestingUnit;
    @javafx.fxml.FXML
    private Label VBox;
    @javafx.fxml.FXML
    private TableColumn<Request, String> IncidentId;
    @javafx.fxml.FXML
    private TableColumn<Request, String> Location;

    @javafx.fxml.FXML
    public void initialize() {
        RequestID.setCellValueFactory(new PropertyValueFactory<>("requestId"));
        IncidentId.setCellValueFactory(new PropertyValueFactory<>("incidentId"));
        RequestingUnit.setCellValueFactory(new PropertyValueFactory<>("requestingUnit"));
        Location.setCellValueFactory(new PropertyValueFactory<>("location"));
        Status.setCellValueFactory(new PropertyValueFactory<>("status"));
        backupRequestTableView.getItems().addAll(
                new Request("REQ-01", "INC-101", "Alpha Squad", "Downtown Sector 4", "Pending"),
                new Request("REQ-02", "INC-102", "Bravo Squad", "Industrial Zone B", "Pending"),
                new Request("REQ-03", "INC-103", "Charlie Squad", "Highway 12", "Pending")
        );
    }

    @FXML


    @javafx.fxml.FXML
    public void ApproveRequestOnAction(ActionEvent actionEvent) {
        Request selected = backupRequestTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setStatus("Approved");
            backupRequestTableView.refresh();
        }
    }

    @javafx.fxml.FXML
    public void EscalateOnAction(ActionEvent actionEvent) {
        public void EscalateOnAction(ActionEvent actionEvent) {
            Request selected = backupRequestTableView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                selected.setStatus("Escalated");
                backupRequestTableView.refresh();
            }
        }
    }

    @javafx.fxml.FXML
    public void DenyRequestOnAction(ActionEvent actionEvent) {
        Request selected = backupRequestTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setStatus("Denied");
            backupRequestTableView.refresh();
        }
    }
    @javafx.fxml.FXML
    public void BackOnAction(ActionEvent actionEvent) {
    }
}
