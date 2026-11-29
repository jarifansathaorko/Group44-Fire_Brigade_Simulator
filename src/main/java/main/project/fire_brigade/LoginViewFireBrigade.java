package main.project.fire_brigade;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginViewFireBrigade
{
    @javafx.fxml.FXML
    private ComboBox<String> userComboBox;
    @javafx.fxml.FXML
    private TextField idTextField;
    @javafx.fxml.FXML
    private TextField passwordTextField;

    @javafx.fxml.FXML
    public void initialize() {
        userComboBox.getItems().addAll(
                "Emergency Caller",
                "Fire Truck Driver",
                "Firefighter",
                "Control Room Operator",
                "Fire Station Officer",
                "Rescue Officer",
                "Maintenance Officer",
                "Fire Safety Inspector"
        );
    }

    @javafx.fxml.FXML
    public void loginOnActionButton(ActionEvent actionEvent) throws IOException {
        String selectedUser = userComboBox.getValue();

        if (selectedUser == null) {
            return;
        }

        if (selectedUser.equals("Emergency Caller")) {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Bushra/EmergencyCaller/EmergencyCallerDashboard.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("Emergency Caller Dashboard");
            stage.setScene(scene);
            stage.show();
        } else if (selectedUser.equals("Fire Truck Driver")) {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Bushra/Firetruckdriver/FireTruckDriver.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("Fire Truck Driver Dashboard");
            stage.setScene(scene);
            stage.show();
        } else if (selectedUser.equals("Firefighter")) {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Niha/FireFighter/FireFighterDashBoard.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("Firefighter Dashboard");
            stage.setScene(scene);
            stage.show();
        } else if (selectedUser.equals("Control Room Operator")) {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Niha/ControllRoomOperator/ControlRoomOperatorDashBoard.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("Control Room Operator Dashboard");
            stage.setScene(scene);
            stage.show();
        } else if (selectedUser.equals("Fire Station Officer")) {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Junayeed/FireStationOfficer/fireStationOfficerDashboard.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("Fire Station Officer Dashboard");
            stage.setScene(scene);
            stage.show();
        } else if (selectedUser.equals("Rescue Officer")) {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Junayeed/RescueOfficer/rescueOfficerDashboard.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("Rescue Officer Dashboard");
            stage.setScene(scene);
            stage.show();
        } else if (selectedUser.equals("Maintenance Officer")) {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Jarif/Maintenance Officer/maintenanceOfficerDashboard.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("Maintenance Officer Dashboard");
            stage.setScene(scene);
            stage.show();
        } else if (selectedUser.equals("Fire Safety Inspector")) {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Jarif/Fire Safety Inspector/fireSafetyInspectorDashboard.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("Fire Safety Inspector Dashboard");
            stage.setScene(scene);
            stage.show();
        }
    }
}