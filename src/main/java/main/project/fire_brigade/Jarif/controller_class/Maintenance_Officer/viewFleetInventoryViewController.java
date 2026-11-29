package main.project.fire_brigade.Jarif.controller_class.Maintenance_Officer;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import main.project.fire_brigade.HelloApplication;
import main.project.fire_brigade.Jarif.model_class.maintenance_officer.Vehicle;
import javafx.event.ActionEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Label;



import java.io.IOException;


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
        viewFleetInventoryTableView.getItems().clear();

        for (Vehicle v : addNewVehicleViewController.vehicleList) {
            viewFleetInventoryTableView.getItems().add(v);
        }

        int count = viewFleetInventoryTableView.getItems().size();
        totalFleetCountLabel.setText(String.valueOf(count));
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
}