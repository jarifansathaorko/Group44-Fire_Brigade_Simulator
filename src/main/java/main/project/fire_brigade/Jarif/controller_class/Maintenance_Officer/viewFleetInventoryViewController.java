package main.project.fire_brigade.Jarif.controller_class.Maintenance_Officer;

import javafx.scene.control.cell.PropertyValueFactory;
import main.project.fire_brigade.Jarif.model_class.maintenance_officer.Vehicle;
import javafx.event.ActionEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Label;

public class viewFleetInventoryViewController
{
    @javafx.fxml.FXML
    private TableColumn<Vehicle, String> vehicleModelColumnView;
    @javafx.fxml.FXML
    private TableColumn<Vehicle, String> vehicleIdColumnView;
    @javafx.fxml.FXML
    private TableView<Vehicle> viewFleetInventoryTableView;
    @javafx.fxml.FXML
    private TableColumn<Vehicle, String> registrationNumberColumnView;
    @javafx.fxml.FXML
    private TableColumn<Vehicle, String> vehicleCategoryColumnView;
    @javafx.fxml.FXML
    private TableColumn<Vehicle, Integer> yearOfManufactureColumnView;
    @javafx.fxml.FXML
    private TableColumn<Vehicle, String> vehicleTypeColumnView;
    @javafx.fxml.FXML
    private Label totalFleetCountLabel;

    @javafx.fxml.FXML
    public void initialize() {
        vehicleIdColumnView.setCellValueFactory(new PropertyValueFactory<>("vehicleId"));
        vehicleTypeColumnView.setCellValueFactory(new PropertyValueFactory<>("type"));
        vehicleModelColumnView.setCellValueFactory(new PropertyValueFactory<>("model"));
        registrationNumberColumnView.setCellValueFactory(new PropertyValueFactory<>("registrationNumber"));
        vehicleCategoryColumnView.setCellValueFactory(new PropertyValueFactory<>("category"));
        yearOfManufactureColumnView.setCellValueFactory(new PropertyValueFactory<>("year"));
    }

    @javafx.fxml.FXML
    public void loadFleetButtonOnAction(ActionEvent actionEvent) {
    }
}