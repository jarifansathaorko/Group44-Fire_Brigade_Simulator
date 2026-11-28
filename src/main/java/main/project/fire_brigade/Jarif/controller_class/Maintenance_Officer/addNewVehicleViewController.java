package main.project.fire_brigade.Jarif.controller_class.Maintenance_Officer;

import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;

public class addNewVehicleViewController
{
    @javafx.fxml.FXML
    private TextField registrationNumberTextField;
    @javafx.fxml.FXML
    private TextField vehicleIdTextField;
    @javafx.fxml.FXML
    private ComboBox<String> vehicleTypeComboBox;
    @javafx.fxml.FXML
    private Label statusValidationMessageLabel;
    @javafx.fxml.FXML
    private ComboBox<String> vehicleCategoryComboBox;
    @javafx.fxml.FXML
    private TextField vehicleModelTextField;
    @javafx.fxml.FXML
    private TextField yearOfManufactureTextField;

    @javafx.fxml.FXML
    public void initialize() {
        vehicleTypeComboBox.getItems().addAll("Water Tanker", "Ladder Truck", "Ambulance", "Command Vehicle");
        vehicleCategoryComboBox.getItems().addAll("Heavy", "Light", "Support");
    }

    @javafx.fxml.FXML
    public void addVehicleButtonOnAction(ActionEvent actionEvent) {
    }
}