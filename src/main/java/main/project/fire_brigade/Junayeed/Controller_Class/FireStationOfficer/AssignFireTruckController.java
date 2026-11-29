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

import java.util.ArrayList;

public class AssignFireTruckController {

    @javafx.fxml.FXML
    private ComboBox<String> truckCB;
    @javafx.fxml.FXML
    private Label fieldTwoLabel;
    @javafx.fxml.FXML
    private TextField fieldTwoTF;
    @javafx.fxml.FXML
    private TextArea resultTA;
    @javafx.fxml.FXML
    private Button actionButton;
    @javafx.fxml.FXML
    private Label descriptionLabel;
    @javafx.fxml.FXML
    private Label fieldOneLabel;
    @javafx.fxml.FXML
    private Label headingLabel;
    @javafx.fxml.FXML
    private TableView<FireTruck> assignedTruckTV;
    @javafx.fxml.FXML
    private TableColumn<FireTruck, String> truckNumberTC;
    @javafx.fxml.FXML
    private TableColumn<FireTruck, String> statusTC;
    @javafx.fxml.FXML
    private TableColumn<FireTruck, String> assignedDriverTC;
    @javafx.fxml.FXML
    private TableColumn<FireTruck, String> assignedEmergencyTC;


    ArrayList<FireTruck> assignedTruckList;
    GenericDataStore<FireTruck> truckStore;

    @javafx.fxml.FXML
    public void initialize() {
        truckNumberTC.setCellValueFactory(new PropertyValueFactory<FireTruck, String>("truckNumber"));
        statusTC.setCellValueFactory(new PropertyValueFactory<FireTruck, String>("status"));
        assignedDriverTC.setCellValueFactory(new PropertyValueFactory<FireTruck, String>("assignedDriver"));
        assignedEmergencyTC.setCellValueFactory(new PropertyValueFactory<FireTruck, String>("assignedEmergency"));

        assignedTruckList = new ArrayList<FireTruck>();
        truckStore = new GenericDataStore<FireTruck>("FireTruck.bin");

        assignedTruckList.addAll(truckStore.loadAll());
        assignedTruckTV.getItems().addAll(assignedTruckList);

        truckCB.getItems().addAll("FT-101", "FT-103", "FT-105", "FT-106");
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
        if (truckCB.getValue() == null || fieldTwoTF.getText().isEmpty()) {
            Alert errorAlert = new Alert(Alert.AlertType.ERROR);
            errorAlert.setContentText("Select a truck and enter Emergency ID");
            errorAlert.show();
        } else {
            FireTruck ft = new FireTruck(truckCB.getValue(),
                    "Assigned",
                    "Duty Driver",
                    fieldTwoTF.getText());
            assignedTruckList.add(ft);
            assignedTruckTV.getItems().add(ft);
            truckStore.saveItem(ft);

            resultTA.setText("Truck Assigned: " + ft);
            fieldTwoTF.clear();

            Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
            successAlert.setContentText("Truck Assigned Successfully");
            successAlert.show();
        }

    }
}
