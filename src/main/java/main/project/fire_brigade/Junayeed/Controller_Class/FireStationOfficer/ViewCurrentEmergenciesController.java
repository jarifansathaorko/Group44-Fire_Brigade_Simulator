package main.project.fire_brigade.Junayeed.Controller_Class.FireStationOfficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import main.project.fire_brigade.Junayeed.GenericDataStore;
import main.project.fire_brigade.Junayeed.HelloApplication;
import main.project.fire_brigade.Junayeed.Model_Class.StationIncident;

import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class ViewCurrentEmergenciesController {
    @javafx.fxml.FXML
    private TextArea resultTA;
    @javafx.fxml.FXML
    private Button actionButton;
    @javafx.fxml.FXML
    private Label descriptionLabel;
    @javafx.fxml.FXML
    private Label headingLabel;

    ArrayList<StationIncident> emergencyList;
    GenericDataStore<StationIncident> incidentStore;

    @javafx.fxml.FXML
    public void initialize() {
        emergencyList = new ArrayList<StationIncident>();
        incidentStore = new GenericDataStore<StationIncident>("StationIncidents.bin");
        emergencyList.add(new StationIncident("EM-2026-01", "Mirpur", "Active", "Fire", "FT-102"));
        emergencyList.add(new StationIncident("EM-2026-02", "Dhanmondi", "Active", "Gas Leak", "FT-102"));
    }

    @javafx.fxml.FXML
    public void backButtonOnAction(ActionEvent actionEvent) {
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("FireStationOfficer/fireStationOfficerDashboard.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage)((Node)(actionEvent.getSource())).getScene().getWindow();
            stage.setTitle("Fire Brigade Simulator");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            //
        }
    }

    @javafx.fxml.FXML
    public void actionButtonOnAction(ActionEvent actionEvent) {
        String str = "";
        ArrayList<StationIncident> allEmergencies = new ArrayList<StationIncident>(emergencyList);
        allEmergencies.addAll(incidentStore.loadAll());
        for(StationIncident si : allEmergencies){
            if(si.isActive()){
                str += si.toString() + "/n";
            }
        }
        resultTA.setText(str);
    }

}
