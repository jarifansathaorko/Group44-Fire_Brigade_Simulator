package main.project.fire_brigade.Junayeed.Controller_Class.FireStationOfficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import main.project.fire_brigade.Junayeed.GenericDataStore;
import main.project.fire_brigade.Junayeed.HelloApplication;
import main.project.fire_brigade.Junayeed.Model_Class.FireTruck;

import java.io.IOException;
import java.util.ArrayList;

public class ViewAvailableFireTrucksController {
    @javafx.fxml.FXML
    private TextArea resultTA;
    @javafx.fxml.FXML
    private Button actionButton;
    @javafx.fxml.FXML
    private Label descriptionLabel;
    @javafx.fxml.FXML
    private Label headingLabel;
    @javafx.fxml.FXML
    private TableColumn<FireTruck, String> statusTC;
    @javafx.fxml.FXML
    private TableView<FireTruck> fireTruckTV;
    @javafx.fxml.FXML
    private TableColumn<FireTruck, String> truckNumberTC;
    @javafx.fxml.FXML
    private TableColumn<FireTruck, String> assignedDriverTC;
    @javafx.fxml.FXML
    private TableColumn<FireTruck, String> assignedEmergencyTC;
    @javafx.fxml.FXML
    private ComboBox<String> filterStatusCB;
    @javafx.fxml.FXML
    private Button filterButton;

    ArrayList<FireTruck> truckList;
    GenericDataStore<FireTruck> truckStore;

    @javafx.fxml.FXML
    public void initialize() {
        truckList = new ArrayList<FireTruck>();
        truckStore = new GenericDataStore<FireTruck>("FireTruck.bin");

        truckNumberTC.setCellValueFactory(new PropertyValueFactory<FireTruck, String>("truckNumber"));
        statusTC.setCellValueFactory(new PropertyValueFactory<FireTruck, String>("status"));
        assignedDriverTC.setCellValueFactory(new PropertyValueFactory<FireTruck, String>("assignedDriver"));
        assignedEmergencyTC.setCellValueFactory(new PropertyValueFactory<FireTruck, String>("assignedEmergency"));

        truckList.add(new FireTruck("FT-101", "Available", "Rahim", "None"));
        truckList.add(new FireTruck("FT-102", "Busy", "Karim", "EM-2026-02"));
        truckList.add(new FireTruck("FT-103", "Available", "Hasan", "None"));
        truckList.add(new FireTruck("FT-104", "Unavailable", "None", "Maintenance"));

        filterStatusCB.getItems().addAll("All", "Available", "Assigned", "Busy", "Unavailable");
        filterStatusCB.setValue("All");
    }

    private ArrayList<FireTruck> getCombinedTrucks() {
        ArrayList<FireTruck> combined = new ArrayList<FireTruck>(truckList);
        combined.addAll(truckStore.loadAll());
        return combined;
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
    public void actionButtonOnAction(ActionEvent actionEvent) throws IOException {
        fireTruckTV.getItems().clear();
        String str = "";
        for(FireTruck ft : getCombinedTrucks()){
            if(ft.isAvailable()){
                fireTruckTV.getItems().add(ft);
                str += ft.toString();
            }
        }
        resultTA.setText(str);
    }

    @javafx.fxml.FXML
    public void filterButtonOnAction(ActionEvent actionEvent) {
        String selectedStatus = filterStatusCB.getValue();
        if(selectedStatus == null){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please select a status to filter");
            alert.show();
            return;
        }
        fireTruckTV.getItems().clear();
        String str = "";
        int count = 0;
        for(FireTruck ft : getCombinedTrucks()){
            if(selectedStatus.equals("All") || ft.getStatus().equalsIgnoreCase(selectedStatus)){
                fireTruckTV.getItems().add(ft);
                str += ft.toString();
                count++;
            }
        }
        resultTA.setText("Filtered (" + selectedStatus + ") - Total: " + count + "\n" + str);
    }
}
