package main.project.fire_brigade.Junayeed.Controller_Class.RescueOfficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import main.project.fire_brigade.Junayeed.GenericDataStore;
import main.project.fire_brigade.Junayeed.HelloApplication;
import main.project.fire_brigade.Junayeed.Model_Class.RescueMission;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;

public class ViewRescueHistoryController {
    @javafx.fxml.FXML
    private TextArea resultTA;
    @javafx.fxml.FXML
    private Button actionButton;
    @javafx.fxml.FXML
    private Label descriptionLabel;
    @javafx.fxml.FXML
    private Label headingLabel;
    @javafx.fxml.FXML
    private TableView<RescueMission> rescueMissionTV;
    @javafx.fxml.FXML
    private TableColumn<RescueMission, String> locationTC;
    @javafx.fxml.FXML
    private TableColumn<RescueMission, String> priorityTC;
    @javafx.fxml.FXML
    private TableColumn<RescueMission, String> missionStatusTC;
    @javafx.fxml.FXML
    private TableColumn<RescueMission, String> missionIdTC;
    @javafx.fxml.FXML
    private TableColumn<RescueMission, String> summaryTC;

    ArrayList<RescueMission> historyList;
    GenericDataStore<RescueMission> missionStore;

    @javafx.fxml.FXML
    public void initialize() {
        historyList = new ArrayList<RescueMission>();
        missionStore = new GenericDataStore<RescueMission>("RescueMission.bin");
        historyList.add(new RescueMission("RM-103",
                "Banani",
                "High",
                "Completed",
                "Two people rescued"));

        missionIdTC.setCellValueFactory(new PropertyValueFactory<RescueMission, String>("missionId"));
        locationTC.setCellValueFactory(new PropertyValueFactory<RescueMission, String>("location"));
        priorityTC.setCellValueFactory(new PropertyValueFactory<RescueMission, String>("priority"));
        missionStatusTC.setCellValueFactory(new PropertyValueFactory<RescueMission, String>("status"));
        summaryTC.setCellValueFactory(new PropertyValueFactory<RescueMission, String>("summary"));
    }

    @javafx.fxml.FXML
    public void backButtonOnAction(ActionEvent actionEvent) {
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("RescueOfficer/rescueOfficerDashboard.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage)((Node)(actionEvent.getSource())).getScene().getWindow();
            stage.setTitle("Fire Brigade Simulator");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            //
        }
    }

    @FXML
    public void actionButtonOnAction(ActionEvent actionEvent) throws IOException {
        rescueMissionTV.getItems().clear();
        String str = "";
        for(RescueMission rm : historyList){
            rescueMissionTV.getItems().add(rm);
            str += rm.toString() + "\n";
        }

        for(RescueMission rm : missionStore.loadAll()){
            if(rm.isCompleted()){
                rescueMissionTV.getItems().add(rm);
                str += rm.toString() + "\n";
            }
        }
        resultTA.setText(str);
    }
}
