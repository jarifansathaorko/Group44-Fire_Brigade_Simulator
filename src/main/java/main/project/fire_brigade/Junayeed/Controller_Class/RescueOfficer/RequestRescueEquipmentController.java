package main.project.fire_brigade.Junayeed.Controller_Class.RescueOfficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import main.project.fire_brigade.Junayeed.GenericDataStore;
import main.project.fire_brigade.Junayeed.HelloApplication;
import main.project.fire_brigade.Junayeed.Model_Class.RescueEquipment;

import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;

public class RequestRescueEquipmentController {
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

    ArrayList<RescueEquipment> requestList;
    GenericDataStore<RescueEquipment> equipmentStore;

    @javafx.fxml.FXML
    public void initialize() {
        requestList = new ArrayList<RescueEquipment>();
        equipmentStore = new GenericDataStore<RescueEquipment>(
                "RescueEquipment.bin");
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

    @javafx.fxml.FXML
    public void actionButtonOnAction(ActionEvent actionEvent) {
        if(fieldOneTF.getText().isEmpty() || fieldTwoTF.getText().isEmpty() || fieldThreeTF.getText().isEmpty()){
            Alert errorAlert = new Alert(Alert.AlertType.ERROR);
            errorAlert.setContentText("Fill up the form properly");
            errorAlert.show();
        }
        else{
            RescueEquipment re = new RescueEquipment(fieldOneTF.getText(),
                    fieldTwoTF.getText(),
                    fieldThreeTF.getText());
            if(!re.isValidRequest()){
                Alert errorAlert = new Alert(Alert.AlertType.ERROR);
                errorAlert.setContentText("Quantity must be greater than 0");
                errorAlert.show();
                return;
            }
            requestList.add(re);
            equipmentStore.saveItem(re);

            try{
                File f = new File("EquipmentRequests.txt");
                FileWriter fw = new FileWriter(f, true);
                fw.write(re.toString() + "\n");
                fw.close();
            } catch (Exception e) {
                //
            }

            resultTA.setText("Equipment Requested: " + re.toString());
            fieldOneTF.clear();
            fieldTwoTF.clear();
            fieldThreeTF.clear();

            Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
            successAlert.setContentText("Equipment Request Submitted");
            successAlert.show();
        }
    }
}
