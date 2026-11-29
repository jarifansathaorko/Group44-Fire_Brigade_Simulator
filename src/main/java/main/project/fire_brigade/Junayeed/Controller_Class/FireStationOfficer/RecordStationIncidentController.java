package main.project.fire_brigade.Junayeed.Controller_Class.FireStationOfficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import main.project.fire_brigade.Junayeed.GenericDataStore;
import main.project.fire_brigade.Junayeed.HelloApplication;
import main.project.fire_brigade.Junayeed.Model_Class.StationIncident;

import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;

public class RecordStationIncidentController {
    @javafx.fxml.FXML
    private TextField fieldOneTF;
    @javafx.fxml.FXML
    private Label fieldTwoLabel;
    @javafx.fxml.FXML
    private Label fieldThreeLabel;
    @javafx.fxml.FXML
    private TextArea resultTA;
    @javafx.fxml.FXML
    private Button actionButton;
    @javafx.fxml.FXML
    private TextField fieldThreeTF;
    @javafx.fxml.FXML
    private Label fieldOneLabel;
    @javafx.fxml.FXML
    private TextField fieldTwoTF;
    @javafx.fxml.FXML
    private Label descriptionLabel;
    @javafx.fxml.FXML
    private Label headingLabel;


    ArrayList<StationIncident> incidentList;
    GenericDataStore<StationIncident> incidentStore;

    @javafx.fxml.FXML
    public void initialize() {
        incidentList = new ArrayList<StationIncident>();
        incidentStore = new GenericDataStore<StationIncident>("StationIncidents.bin");
        incidentList.addAll(incidentStore.loadAll());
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
        if(fieldOneTF.getText().isEmpty() || fieldTwoTF.getText().isEmpty() || fieldThreeTF.getText().isEmpty()){
            Alert errorAlert = new Alert(Alert.AlertType.ERROR);
            errorAlert.setContentText("Fill up the form properly");
            errorAlert.show();
        }
        else{
            String generatedId = "INC-" + (101 + incidentList.size());
            StationIncident si = new StationIncident(
                    generatedId,
                    fieldOneTF.getText(),
                    "Active",
                    fieldThreeTF.getText() + " (" + fieldTwoTF.getText() + ")",
                    "Pending"
            );
            incidentList.add(si);
            incidentStore.saveItem(si);

            try{
                File f = new File("StationIncidents.txt");
                FileWriter fw = new FileWriter(f, true);
                fw.write(si.getIncidentId() + "," + si.getLocation() + "," + si.getDetails() + "," + si.getIncidentType() + "," + si.getAssignedTruck() + " \n ");
                fw.close();
            } catch (Exception e) {
                //
            }

            resultTA.setText("Incident Recorded: " + si.toString());
            fieldOneTF.clear();
            fieldTwoTF.clear();
            fieldThreeTF.clear();

            Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
            successAlert.setContentText("Incident Recorded");
            successAlert.show();
        }
    }
}
