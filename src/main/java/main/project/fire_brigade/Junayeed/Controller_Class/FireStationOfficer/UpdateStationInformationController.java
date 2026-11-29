package main.project.fire_brigade.Junayeed.Controller_Class.FireStationOfficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import main.project.fire_brigade.Junayeed.GenericDataStore;
import main.project.fire_brigade.Junayeed.HelloApplication;
import main.project.fire_brigade.Junayeed.Model_Class.StationResource;

import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;

public class UpdateStationInformationController {
    @javafx.fxml.FXML
    private TextField fieldOneTF;
    @javafx.fxml.FXML
    private Label fieldTwoLabel;
    @javafx.fxml.FXML
    private TextArea resultTA;
    @javafx.fxml.FXML
    private Button actionButton;
    @javafx.fxml.FXML
    private Label fieldOneLabel;
    @javafx.fxml.FXML
    private TextField fieldTwoTF;
    @javafx.fxml.FXML
    private Label descriptionLabel;
    @javafx.fxml.FXML
    private Label headingLabel;

    ArrayList<StationResource> stationInfoList;
    GenericDataStore<StationResource> stationStore;

    @javafx.fxml.FXML
    public void initialize() {
        stationInfoList = new ArrayList<StationResource>();
        stationStore = new GenericDataStore<StationResource>("StationInfo.bin");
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
        if(fieldOneTF.getText().isEmpty() || fieldTwoTF.getText().isEmpty()){
            Alert errorAlert = new Alert(Alert.AlertType.ERROR);
            errorAlert.setContentText("Fill up the form properly");
            errorAlert.show();
        }
        else{
            StationResource sr = new StationResource("All Resources",
                    "Active",
                    fieldOneTF.getText(),
                    fieldTwoTF.getText());
            stationInfoList.add(sr);
            stationStore.saveItem(sr);

            try{
                File f = new File("StationInfo.txt");
                FileWriter fw = new FileWriter(f, true);
                fw.write(sr.toString() + " \n ");
                fw.close();
            } catch (Exception e) {
                //
            }

            resultTA.setText("Station Updated: " + sr.toString());
            fieldOneTF.clear();
            fieldTwoTF.clear();

            Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
            successAlert.setContentText("Station Information Updated");
            successAlert.show();
        }
    }
}
