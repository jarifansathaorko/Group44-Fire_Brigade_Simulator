package main.project.fire_brigade.Junayeed.Controller_Class.RescueOfficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import main.project.fire_brigade.Junayeed.AppendableObjectOutputStream;
import main.project.fire_brigade.Junayeed.GenericDataStore;
import main.project.fire_brigade.Junayeed.HelloApplication;
import main.project.fire_brigade.Junayeed.Model_Class.RescueMission;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class ReportRescueCompletionController {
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

    ArrayList<RescueMission> completedList;
    GenericDataStore<RescueMission> missionStore;

    @javafx.fxml.FXML
    public void initialize() {
        completedList = new ArrayList<RescueMission>();
        missionStore = new GenericDataStore<RescueMission>("RescueMission.bin");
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
        if(fieldOneTF.getText().isEmpty() || fieldTwoTF.getText().isEmpty()){
            Alert errorAlert = new Alert(Alert.AlertType.ERROR);
            errorAlert.setContentText("Fill up the form properly");
            errorAlert.show();
        }
        else{
            RescueMission rm = new RescueMission(fieldOneTF.getText(),
                    "Completed Zone",
                    "High",
                    "Completed",
                    fieldTwoTF.getText());
            completedList.add(rm);
            missionStore.saveItem(rm);

            resultTA.setText("Rescue Completion Reported: " + rm.toString());
            fieldOneTF.clear();
            fieldTwoTF.clear();

            Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
            successAlert.setContentText("Rescue Completion Reported");
            successAlert.show();
        }
    }
}
