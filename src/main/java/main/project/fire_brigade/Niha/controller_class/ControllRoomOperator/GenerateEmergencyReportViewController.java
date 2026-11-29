package main.project.fire_brigade.Niha.controller_class.ControllRoomOperator;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.ComboBox;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.TextField;
import main.project.fire_brigade.Niha.model_class.ControllRoomOperator.EmergencyReport;
import main.project.fire_brigade.Niha.model_class.FireFighter.Incident;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.LocalDate;

public class GenerateEmergencyReportViewController
{
    @javafx.fxml.FXML
    private TextField ReportSummaryPreview;
    @javafx.fxml.FXML
    private Label GenerateEmergencyReport;
    @javafx.fxml.FXML
    private ComboBox<String> DailySummaryReport;
    @FXML
    private TableColumn<Incident, String> Status;
    @FXML
    private TableColumn<Incident, String> Type;
    @FXML
    private TableColumn<Incident, String> IncidentID;
    @FXML
    private TableColumn<Incident, String> Date;
    @FXML
    private TableColumn<Incident, String> Location;

    @javafx.fxml.FXML
    public void initialize() {
            IncidentID.setCellValueFactory(
                    new PropertyValueFactory<>("incidentId")
            );

            Type.setCellValueFactory(
                    new PropertyValueFactory<>("type")
            );

            Location.setCellValueFactory(
                    new PropertyValueFactory<>("location")
            );

            Date.setCellValueFactory(
                    new PropertyValueFactory<>("date")
            );

            Status.setCellValueFactory(
                    new PropertyValueFactory<>("status")
            );

            DailySummaryReport.getItems().addAll(
                    "Daily Summary Report",
                    "Weekly Summary Report",
                    "Monthly Summary Report"
            );

            DailySummaryReport.setValue("Daily Summary Report");
        }


    }

    @javafx.fxml.FXML
    public void BackOnAction(ActionEvent ActionEvent) {

    }

    @javafx.fxml.FXML
    public void GenerateReportOnAction(ActionEvent actionEvent) {
        String reportType = DailySummaryReport.getValue();
        String summaryText = ReportSummaryPreview.getText();

        if (reportType == null) {
            return;
        }

        EmergencyReport newReport = new EmergencyReport("REP-101", reportType, LocalDate.now().toString(), summaryText);
        ReportSummaryPreview.setText("Generated: " + reportType + " | " + newReport);

    }
}