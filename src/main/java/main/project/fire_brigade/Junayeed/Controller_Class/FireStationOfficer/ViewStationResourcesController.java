package main.project.fire_brigade.Junayeed.Controller_Class.FireStationOfficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
import main.project.fire_brigade.Junayeed.GenericDataStore;
import main.project.fire_brigade.Junayeed.HelloApplication;
import main.project.fire_brigade.Junayeed.Model_Class.StationResource;

import java.util.ArrayList;

public class ViewStationResourcesController {
    @javafx.fxml.FXML
    private TextArea resultTA;
    @javafx.fxml.FXML
    private Button actionButton;
    @javafx.fxml.FXML
    private Label descriptionLabel;
    @javafx.fxml.FXML
    private Label headingLabel;

    ArrayList<StationResource> resourceList;
    GenericDataStore<StationResource> stationStore;

    @javafx.fxml.FXML
    public void initialize() {
        resourceList = new ArrayList<StationResource>();
        stationStore = new GenericDataStore<StationResource>("StationInfo.bin");
        resourceList.add(new StationResource("Water", "5000 litres", "Central Station", "Mirpur"));
        resourceList.add(new StationResource("Foam", "250 litres", "Central Station", "Mirpur"));
        resourceList.add(new StationResource("First-aid kits", "12", "Central Station", "Mirpur"));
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
        ArrayList<StationResource> allResources = new ArrayList<StationResource>(resourceList);
        allResources.addAll(stationStore.loadAll());
        for(StationResource sr : allResources){
            str += sr.getSummary() + "\n";
        }
        resultTA.setText(str);
    }
}
