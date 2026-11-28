package main.project.fire_brigade.Jarif.controller_class.Fire_Safety_Inspector;

import javafx.scene.control.*;

import javafx.event.ActionEvent;
import javafx.scene.control.cell.PropertyValueFactory;
import main.project.fire_brigade.Jarif.model_class.fire_safety_inspector.Building;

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

    @javafx.fxml.FXML
    public void initialize() {
        buildingTypeComboBox.getItems().addAll("Commercial", "Residential", "Industrial", "Hospital", "Educational");
        buildingNameColumnView.setCellValueFactory(new PropertyValueFactory<>("buildingName"));
        addressColumnView.setCellValueFactory(new PropertyValueFactory<>("address"));
        numberOfFloorsColumnView.setCellValueFactory(new PropertyValueFactory<>("numberOfFloors"));
        occupancyCapacityColumnView.setCellValueFactory(new PropertyValueFactory<>("occupancyCapacity"));
        buildingTypeColumnView.setCellValueFactory(new PropertyValueFactory<>("buildingType"));
    }

    @javafx.fxml.FXML
    public void registerBuildingButtonOnAction(ActionEvent actionEvent) {
    }
}