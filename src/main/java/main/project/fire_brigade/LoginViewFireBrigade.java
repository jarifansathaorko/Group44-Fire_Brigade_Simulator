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
                "Emergency Caller", "Fire Truck Driver", "FireFighter", "Controll Room Operator", "Fire Station Officer",
                "Rescue Officer", "Maintenance Officer", "Fire Safety Inspector"
        );
    }

    @javafx.fxml.FXML
    public void loginOnActionButton(ActionEvent actionEvent) throws IOException {
        String selectedUser = userComboBox.getValue();

        if (selectedUser == null) {
            return;
        }

        if (selectedUser.equals("Emergency Caller")) {

        } else if (selectedUser.equals("Fire Truck Driver")) {

        } else if (selectedUser.equals("Firefighter")) {

        } else if (selectedUser.equals("Control Room Operator")) {

        } else if (selectedUser.equals("Fire Station Officer")) {

        } else if (selectedUser.equals("Rescue Officer")) {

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