package main.project.fire_brigade.Junayeed.Controller_Class.RescueOfficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import main.project.fire_brigade.Junayeed.GenericDataStore;
import main.project.fire_brigade.Junayeed.HelloApplication;
import main.project.fire_brigade.Junayeed.Model_Class.RescueMission;

import java.util.ArrayList;

public class ViewRescueMissionsController {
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
    private TableColumn <RescueMission, String>priorityTC;
    @javafx.fxml.FXML
    private TableColumn<RescueMission, String> missionStatusTC;
    @javafx.fxml.FXML
    private TableColumn<RescueMission, String> missionIdTC;
    @javafx.fxml.FXML
    private TableColumn<RescueMission, String> summaryTC;
    @javafx.fxml.FXML
    private ComboBox<String> filterPriorityCB;
    @javafx.fxml.FXML
    private Button filterButton;

    ArrayList<RescueMission> missionList;
    GenericDataStore<RescueMission> missionStore;

    @javafx.fxml.FXML
    public void initialize() {
        missionStore = new GenericDataStore<RescueMission>("RescueMission.bin");
        missionList = new ArrayList<RescueMission>();
        missionList.add(new RescueMission("RM-101", "Gulshan", "High", "Assigned", "Building fire"));
        missionList.add(new RescueMission("RM-102", "Uttara", "Medium", "Accepted", "Gas leak rescue"));
        missionList.add(new RescueMission("RM-103", "Banani", "High", "Completed", "Two people rescued"));
        missionList.add(new RescueMission("RM-104", "Mirpur", "Low", "Assigned", "Minor smoke check"));

        filterPriorityCB.getItems().addAll("All", "High", "Medium", "Low");
        filterPriorityCB.setValue("All");

        missionIdTC.setCellValueFactory(new PropertyValueFactory<RescueMission, String>("missionId"));
        locationTC.setCellValueFactory(new PropertyValueFactory<RescueMission, String>("location"));
        priorityTC.setCellValueFactory(new PropertyValueFactory<RescueMission, String>("priority"));
        missionStatusTC.setCellValueFactory(new PropertyValueFactory<RescueMission, String>("status"));
        summaryTC.setCellValueFactory(new PropertyValueFactory<RescueMission, String>("summary"));
    }

    private ArrayList<RescueMission> getCombinedMissions() {
        ArrayList<RescueMission> combined = new ArrayList<RescueMission>(missionList);
        combined.addAll(missionStore.loadAll());
        return combined;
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
        rescueMissionTV.getItems().clear();
        String str = "";
        for(RescueMission rm : getCombinedMissions()){
            rescueMissionTV.getItems().add(rm);
            str += rm.toString();
        }
        resultTA.setText(str);
    }

    @javafx.fxml.FXML
    public void filterButtonOnAction(ActionEvent actionEvent) {
        String selectedPriority = filterPriorityCB.getValue();
        if(selectedPriority == null){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please select a priority level");
            alert.show();
            return;
        }
        rescueMissionTV.getItems().clear();
        String str = "";
        int count = 0;
        for(RescueMission rm : getCombinedMissions()){
            if(selectedPriority.equals("All") || rm.getPriority().equalsIgnoreCase(selectedPriority)){
                rescueMissionTV.getItems().add(rm);
                str += rm.toString();
                count++;
            }
        }
        resultTA.setText("Filtered Priority (" + selectedPriority + ") - Total: " + count  + str);
    }
}
