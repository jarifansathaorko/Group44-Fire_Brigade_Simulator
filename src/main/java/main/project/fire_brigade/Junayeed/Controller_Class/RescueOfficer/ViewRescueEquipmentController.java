package main.project.fire_brigade.Junayeed.Controller_Class.RescueOfficer;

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
import main.project.fire_brigade.Junayeed.Model_Class.RescueEquipment;

import java.util.ArrayList;

public class ViewRescueEquipmentController {
    @javafx.fxml.FXML
    private TextArea resultTA;
    @javafx.fxml.FXML
    private Button actionButton;
    @javafx.fxml.FXML
    private Label descriptionLabel;
    @javafx.fxml.FXML
    private Label headingLabel;

    ArrayList<RescueEquipment> equipmentList;
    GenericDataStore<RescueEquipment> equipmentStore;

    @javafx.fxml.FXML
    public void initialize() {
        equipmentList = new ArrayList<RescueEquipment>();
        equipmentStore = new GenericDataStore<RescueEquipment>("RescueEquipment.bin");
        equipmentList.add(new RescueEquipment("RM-101", "First Aid Kit", "10"));
        equipmentList.add(new RescueEquipment("RM-101", "Rescue Rope", "8"));
        equipmentList.add(new RescueEquipment("RM-102", "Breathing Apparatus", "5"));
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
        String str = " ";
        ArrayList<RescueEquipment> allEquipment = new ArrayList<RescueEquipment>(equipmentList);
        allEquipment.addAll(equipmentStore.loadAll());
        for(RescueEquipment re : allEquipment){
            str += re.toString();
        }
        resultTA.setText(str);
    }
}
