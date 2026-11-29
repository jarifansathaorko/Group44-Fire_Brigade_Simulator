package main.project.fire_brigade.Jarif.controller_class.Fire_Safety_Inspector;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;

import javafx.event.ActionEvent;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import main.project.fire_brigade.HelloApplication;
import main.project.fire_brigade.Jarif.model_class.fire_safety_inspector.Building;


import java.io.IOException;

import java.util.ArrayList;

public class registerBuildingProfileViewController
{
    @javafx.fxml.FXML
    private TableColumn<Building, String> addressColumnView;
    @javafx.fxml.FXML
    private TextField buildingNameTextField;
    @javafx.fxml.FXML
    private TextField addressTextField;
    @javafx.fxml.FXML
    private Label statusValidationMessageLabel;
    @javafx.fxml.FXML
    private ComboBox<String> buildingTypeComboBox;
    @javafx.fxml.FXML
    private TableColumn<Building, Integer> numberOfFloorsColumnView;
    @javafx.fxml.FXML
    private TableColumn<Building, String> buildingNameColumnView;
    @javafx.fxml.FXML
    private TextField numberOfFloorsTextField;
    @javafx.fxml.FXML
    private TableView<Building> registeredBuildingTableView;
    @javafx.fxml.FXML
    private TableColumn<Building, Integer> occupancyCapacityColumnView;
    @javafx.fxml.FXML
    private TextField occupancyCapacityTextField;
    @javafx.fxml.FXML
    private TableColumn<Building, String> buildingTypeColumnView;

    public static ArrayList<Building> buildingList = new ArrayList<Building>();

    @javafx.fxml.FXML
    public void initialize() {
        buildingTypeComboBox.getItems().addAll("Commercial", "Residential", "Industrial", "Hospital", "Educational");
        buildingNameColumnView.setCellValueFactory(new PropertyValueFactory<>("buildingName"));
        addressColumnView.setCellValueFactory(new PropertyValueFactory<>("address"));
        numberOfFloorsColumnView.setCellValueFactory(new PropertyValueFactory<>("numberOfFloors"));
        occupancyCapacityColumnView.setCellValueFactory(new PropertyValueFactory<>("occupancyCapacity"));
        buildingTypeColumnView.setCellValueFactory(new PropertyValueFactory<>("buildingType"));
        for (Building b : buildingList) {
            registeredBuildingTableView.getItems().add(b);
        }
    }

    @javafx.fxml.FXML
    public void registerBuildingButtonOnAction(ActionEvent actionEvent) {
        String name = buildingNameTextField.getText();
        String address = addressTextField.getText();
        String floorsText = numberOfFloorsTextField.getText();
        String capacityText = occupancyCapacityTextField.getText();
        String type = buildingTypeComboBox.getValue();



        if (name.isEmpty() || address.isEmpty() || floorsText.isEmpty()
                || capacityText.isEmpty() || type == null) {
            statusValidationMessageLabel.setText("Please fill up all fields!");
            return;
        }



        int floors = Integer.parseInt(floorsText);
        int capacity = Integer.parseInt(capacityText);
        if (floors <= 0 || capacity <= 0) {
            statusValidationMessageLabel.setText("Floors and capacity must be greater than 0!");
            return;
        }

        Building b1 = new Building(name, address, type, floors, capacity);
        buildingList.add(b1);
        registeredBuildingTableView.getItems().add(b1);



        statusValidationMessageLabel.setText("Building Registered Successfully!");
        buildingNameTextField.clear();
        addressTextField.clear();
        numberOfFloorsTextField.clear();
        occupancyCapacityTextField.clear();
        buildingTypeComboBox.setValue(null);
    }

    @javafx.fxml.FXML
    public void backButtonOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Jarif/Fire Safety Inspector/fireSafetyInspectorDashboard.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setTitle("Fire Safety Inspector Dashboard");
        stage.setScene(scene);
        stage.show();
    }

    @javafx.fxml.FXML
    public void scheduleInspectionButtonOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Jarif/Fire Safety Inspector/inspectionSchedule.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setTitle("Inspection Schedule");
        stage.setScene(scene);
        stage.show();
    }
}