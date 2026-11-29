package main.project.fire_brigade.Niha.controller_class.FireFighter;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import main.project.fire_brigade.HelloApplication;
import org.w3c.dom.Node;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.IOException;

public class FireFighterViewController
{
    @javafx.fxml.FXML
    private Label FireFighterDashBoard;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void SendEmergencyBackupOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Niha/ControllRoomOperator/ControlRoomOperatorDashboard.SendEmergencyBackUp.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    } {
    }

    @javafx.fxml.FXML
    public void ReportOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void SubmitEquipmentReportOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Niha/ControllRoomOperator/ControlRoomOperatorDashboard.SubmitequipmentReport.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }


    @javafx.fxml.FXML
    public void RequestBackupOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Niha/ControllRoomOperator/ControlRoomOperatorDashboard.RequestBackup.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }


    @javafx.fxml.FXML
    public void AcceptIncidentOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Niha/ControllRoomOperator/ControlRoomOperatorDashboard.AcceptIncident.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }


    @javafx.fxml.FXML
    public void LogOutOnAction(ActionEvent actionEvent)  {
    }

    @javafx.fxml.FXML
    public void ViewIncidentDetailsOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Niha/ControllRoomOperator/ControlRoomOperatorDashboard.ViewIncidentDetails.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }


    @javafx.fxml.FXML
    public void UpdateDutyStatusOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Niha/ControllRoomOperator/ControlRoomOperatorDashboard.UpdateDutyStatus.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }


    @javafx.fxml.FXML
    public void CheckEquipmentConditionOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Niha/ControllRoomOperator/ControlRoomOperatorDashboard.CheckEquipmentCondition.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }

}