package main.project.fire_brigade.Jarif.controller_class.Maintenance_Officer;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.stage.Stage;
import main.project.fire_brigade.HelloApplication;

import main.project.fire_brigade.Jarif.model_class.maintenance_officer.Vehicle;


import java.io.IOException;

import java.util.ArrayList;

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

    public static ArrayList<Vehicle> vehicleList = new ArrayList<Vehicle>();

    @javafx.fxml.FXML
    public void initialize() {
        vehicleTypeComboBox.getItems().addAll("Water Tanker", "Ladder Truck", "Ambulance", "Command Vehicle");
        vehicleCategoryComboBox.getItems().addAll("Heavy", "Light", "Support");

    }

    @javafx.fxml.FXML
    public void addVehicleButtonOnAction(ActionEvent actionEvent) {
        String id = vehicleIdTextField.getText();
        String type = vehicleTypeComboBox.getValue();
        String model = vehicleModelTextField.getText();
        String regNo = registrationNumberTextField.getText();
        String yearText = yearOfManufactureTextField.getText();
        String category = vehicleCategoryComboBox.getValue();

        if (id.isEmpty() || type == null || model.isEmpty()
                || regNo.isEmpty() || yearText.isEmpty() || category == null) {
            statusValidationMessageLabel.setText("Please fill up all fields!");
            return;
        }

        int year = Integer.parseInt(yearText);
        Vehicle v = new Vehicle(id, type, model, regNo, category, year);
        vehicleList.add(v);



        statusValidationMessageLabel.setText("Vehicle Added Successfully!");
        vehicleIdTextField.clear();
        vehicleModelTextField.clear();
        registrationNumberTextField.clear();
        yearOfManufactureTextField.clear();
        vehicleTypeComboBox.setValue(null);
        vehicleCategoryComboBox.setValue(null);

    }

    @javafx.fxml.FXML
    public void backButtonOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Jarif/Maintenance Officer/maintenanceOfficerDashboard.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setTitle("Maintenance Officer Dashboard");
        stage.setScene(scene);
        stage.show();
    }

    @javafx.fxml.FXML
    public void viewFleetButtonOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Jarif/Maintenance Officer/viewFleetInventory.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setTitle("Maintenance Officer Dashboard");
        stage.setScene(scene);
        stage.show();
    }
}