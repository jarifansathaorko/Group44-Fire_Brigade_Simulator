package main.project.fire_brigade.Niha.controller_class.FireFighter;

import com.sun.net.httpserver.Request;
import javafx.scene.control.ComboBox;
import org.w3c.dom.Text;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.LocalDate;

public class RequestBackupViewController
{
    @javafx.fxml.FXML
    private Label RequestBackUp;
    @javafx.fxml.FXML
    private ComboBox<String> FullBackup;
    @javafx.fxml.FXML
    private ComboBox<String> TeamMates;
    @javafx.fxml.FXML
    private Label BackUpDetails;
    @javafx.fxml.FXML
    private Text ReportSetting;
    @javafx.fxml.FXML
    private Label BackUpDate;
    @javafx.fxml.FXML
    private Label DataSource;
    @javafx.fxml.FXML
    private Label RequestorID;

    @javafx.fxml.FXML
    public void initialize() {
        TeamMates.getItems().addAll(
                "Team Mates",
                "Incident Records",
                "Equipment Records",
                "Response Resources"
        );
        TeamMates.setValue("Team Mates");

        FullBackup.getItems().addAll(
                "Full Backup",
                "Incremental Backup",
                "Differential Backup"
        );
        FullBackup.setValue("Full Backup");
    }
    @javafx.fxml.FXML
    public void SendBackupRequestOnAction(ActionEvent actionEvent) {
        String dataSource = TeamMates.getValue();
        String backupType = FullBackup.getValue();
        String requestorId = requestorIdTextField != null ? requestorIdTextField.getText() : "FF-101";
        String date = (backupDatePicker != null && backupDatePicker.getValue() != null)
                ? backupDatePicker.getValue().toString()
                : LocalDate.now().toString();

        if (dataSource == null || backupType == null) {
            return;
        }

        Request backupRequest = new Request("REQ-101", requestorId, dataSource, backupType + " (" + date + ")", "Pending");

        System.out.println("Backup Request Created: " + backupRequest);
    }

    @javafx.fxml.FXML
    public void BackOnAction(ActionEvent actionEvent) {
    }
}

