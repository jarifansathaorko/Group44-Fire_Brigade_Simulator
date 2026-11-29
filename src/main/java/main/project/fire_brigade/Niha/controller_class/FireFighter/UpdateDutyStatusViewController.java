package main.project.fire_brigade.Niha.controller_class.FireFighter;

import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import main.project.fire_brigade.Niha.model_class.ControllRoomOperator.ResponseTeam;
import org.w3c.dom.Text;

import java.awt.event.ActionEvent;

public class UpdateDutyStatusViewController
{
    @javafx.fxml.FXML
    private ComboBox<String> ActiveDuty;
    @javafx.fxml.FXML
    private Label UpdateDutyStatus;
    @javafx.fxml.FXML
    private ComboBox<String> OnLeave;
    @javafx.fxml.FXML
    private TextField SubmitStatusChange;
    @javafx.fxml.FXML
    private Label CurrentStatus;
    @javafx.fxml.FXML
    private Text StatusHistory;
    @javafx.fxml.FXML
    private Label NewDutyAssignment;
    @javafx.fxml.FXML
    private Label EffectiveDate;

    @javafx.fxml.FXML
    public void initialize() {
        ActiveDuty.getItems().addAll("Active Duty", "On Standby", "Off Duty", "On Leave");
        ActiveDuty.setValue("Active Duty");

        OnLeave.getItems().addAll("On Leave", "Active Duty", "Emergency Response", "Training", "Sick Leave");
        OnLeave.setValue("On Leave");

        SubmitStatusChange.setPromptText("Enter reason or effective date");
    }
    @javafx.fxml.FXML
    public void SubmitStatusChangeOnAction(ActionEvent actionEvent) {
        // 1. Read values from UI
        String currentStatus = ActiveDuty.getValue();
        String newAssignment = OnLeave.getValue();
        String noteOrDate = SubmitStatusChange.getText();

        if (currentStatus == null || newAssignment == null) {
            return;
        }
        String currentStatus = ActiveDuty.getValue();
        String newAssignment = OnLeave.getValue();
        String noteOrDate = SubmitStatusChange.getText();

        if (currentStatus == null || newAssignment == null) {
            return;
        }

        ResponseTeam updatedDuty = new ResponseTeam("FF-101", "Alpha Squad", newAssignment, currentStatus);

        CurrentStatus.setText("Current Status: " + newAssignment);
        StatusHistory.setText("Updated from " + currentStatus + " to " + newAssignment
                + (noteOrDate.isEmpty() ? "" : " (" + noteOrDate + ")"));
        SubmitStatusChange.clear();

        System.out.println("Duty Status Updated: " + updatedDuty);
    }


    @javafx.fxml.FXML
    public void ViewPersonalRoasterOnAction(ActionEvent actionEvent) {


    }

    @javafx.fxml.FXML
    public void BackOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void DutyLogsOnAction(ActionEvent actionEvent) {
    }

}