package main.project.fire_brigade.Junayeed.Controller_Class.FireStationOfficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
import main.project.fire_brigade.Junayeed.HelloApplication;
import main.project.fire_brigade.Junayeed.Model_Class.FireFighter;

import java.util.ArrayList;

public class ViewFirefighterAvailabilityController{
    @javafx.fxml.FXML
    private TextArea resultTA;
    @javafx.fxml.FXML
    private Button actionButton;
    @javafx.fxml.FXML
    private Label descriptionLabel;
    @javafx.fxml.FXML
    private Label headingLabel;

    ArrayList<FireFighter> firefighterList;

    @javafx.fxml.FXML
    public void initialize() {
        firefighterList = new ArrayList<FireFighter>();
        firefighterList.add(new FireFighter("F-01", "Rahim", "Available"));
        firefighterList.add(new FireFighter("F-02", "Karim", "Busy"));
        firefighterList.add(new FireFighter("F-03", "Hasan", "Unavailable"));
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
        for(FireFighter ff : firefighterList){
            str += ff.toString().trim() + " [Ready: " + ff.isReadyForDuty() + "]\n";
        }
        resultTA.setText(str);
    }
}
