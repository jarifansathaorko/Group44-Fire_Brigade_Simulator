package main.project.fire_brigade.Niha.controller_class.ControllRoomOperator;

import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;

import java.awt.*;
import java.awt.event.ActionEvent;

public class ManageResponseResourcesViewController
{
    @javafx.fxml.FXML
    private ComboBox<String> Updated;
    @javafx.fxml.FXML
    private Label ManageResponseResourses;
    @javafx.fxml.FXML
    private ComboBox<String> Information;
    @javafx.fxml.FXML
    private TableColumn<Object, String> Status;
    @javafx.fxml.FXML
    private TableColumn<Object, String> Type;
    @javafx.fxml.FXML
    private TableColumn<Object, String> ResourceID;
    @javafx.fxml.FXML
    private TableColumn<Object, String> Quality;
    @javafx.fxml.FXML
    private Label VBox;
    @javafx.fxml.FXML
    private Label Resourseaction;
    @javafx.fxml.FXML
    private TableColumn<Object, String> Location;

    @javafx.fxml.FXML
    public void initialize() {

            ResourceID.setCellValueFactory(
                    new PropertyValueFactory<>("resourceId")
            );

            Type.setCellValueFactory(
                    new PropertyValueFactory<>("type")
            );

            Location.setCellValueFactory(
                    new PropertyValueFactory<>("location")
            );

            Status.setCellValueFactory(
                    new PropertyValueFactory<>("status")
            );

            Quality.setCellValueFactory(
                    new PropertyValueFactory<>("quality")
            );


            Information.getItems().addAll(
                    "Fire Truck",
                    "Ambulance",
                    "Fire Extinguisher",
                    "Water Tank",
                    "Rescue Equipment"
            );

            Information.setValue("Information");


            Updated.getItems().addAll(
                    "Available",
                    "In Use",
                    "Updated",
                    "Damaged",
                    "Under Maintenance"
            );

            Updated.setValue("Updated");
        }
    }

    @javafx.fxml.FXML
    public void RequestNewStockOnAction(ActionEvent actionEvent) {
        String selectedType = Information.getValue();
        String selectedStatus = Updated.getValue();
        if (selectedType == null || selectedStatus == null) {
            return;
        }
        Resource newResource = new Resource("RES-101", selectedType, "Station 1", selectedStatus, "Good");
        resourceTableView.getItems().add(newResource);

    }

    @javafx.fxml.FXML
    public void AllocateToIncidentOnAction(ActionEvent actionEvent) {
        String selectedType = Information.getValue();
            if (selectedType == null) {
                return;
            }

            Resource stockRequest = new Resource("RES-102", selectedType, "Central Depot", "Requested", "New");
            resourceTableView.getItems().add(stockRequest);
        }
    }

    @javafx.fxml.FXML
    public void BackOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void UpdateResourcesStatusOnAction(ActionEvent actionEvent) {
    }

    public Label getManageResponseResourses() {
        return ManageResponseResourses;
    }

    public void setManageResponseResourses(Label manageResponseResourses) {
        ManageResponseResourses = manageResponseResourses;
    }
}