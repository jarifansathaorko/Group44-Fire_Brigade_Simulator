package main.project.fire_brigade.Junayeed.Controller_Class.FireStationOfficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import main.project.fire_brigade.Junayeed.AppendableObjectOutputStream;
import main.project.fire_brigade.Junayeed.GenericDataStore;
import main.project.fire_brigade.Junayeed.HelloApplication;
import main.project.fire_brigade.Junayeed.Model_Class.FireTruck;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class MarkFireTruckUnavailableController {
    @FXML
    private TextField fieldOneTF;
    @FXML
    private Label fieldTwoLabel;
    @FXML
    private TextArea resultTA;
    @FXML
    private Button actionButton;
    @FXML
    private Label fieldOneLabel;
    @FXML
    private TextField fieldTwoTF;
    @FXML
    private Label descriptionLabel;
    @FXML
    private Label headingLabel;

    ArrayList<FireTruck> unavailableList;
    GenericDataStore<FireTruck> truckStore;

    @javafx.fxml.FXML
    public void initialize() {
        unavailableList = new ArrayList<FireTruck>();
        truckStore = new GenericDataStore<FireTruck>("FireTruck.bin");
    }

    @FXML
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

    @FXML
    public void actionButtonOnAction(ActionEvent actionEvent) {
        if (fieldOneTF.getText().isEmpty() || fieldTwoTF.getText().isEmpty()) {
            Alert errorAlert = new Alert(Alert.AlertType.ERROR);
            errorAlert.setContentText("Fill up the form properly");
            errorAlert.show();
        } else {
            FireTruck ft = new FireTruck(fieldOneTF.getText(),
                    "Unavailable",
                    "None",
                    fieldTwoTF.getText());
            unavailableList.add(ft);
            truckStore.saveItem(ft);

            resultTA.setText("Truck Marked Unavailable: " + ft.toString());
            fieldOneTF.clear();
            fieldTwoTF.clear();

            Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
            successAlert.setContentText("Truck Status Updated");
            successAlert.show();
        }
    }
}
