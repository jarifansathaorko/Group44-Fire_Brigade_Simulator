package main.project.fire_brigade.Bushra.controller_class.EmergencyCaller;

import javafx.beans.property.Property;
import javafx.event.ActionEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class IncidentLocation
{
    @javafx.fxml.FXML
    private TextField areanametextfield;
    @javafx.fxml.FXML
    private TextField landmarktextfield;
    @javafx.fxml.FXML
    private TextField roadnumbertextfield;
    @javafx.fxml.FXML
    private TextField exactaddresstextfield;
    @javafx.fxml.FXML
    private TableColumn <IncidentLocation,String>ExactAddressytableview;
    @javafx.fxml.FXML
    private TableColumn <IncidentLocation,String>Landmarktableview;
    @javafx.fxml.FXML
    private TableColumn <IncidentLocation,String>Statustableview;
    @javafx.fxml.FXML
    private TableView <String>incidentlocationtableview;
    @javafx.fxml.FXML
    private TableColumn <IncidentLocation,String>RoadNotableview;
    @javafx.fxml.FXML
    private TableColumn <IncidentLocation,String>areatableview;

    @javafx.fxml.FXML
    public void initialize() {
        ExactAddressytableview.setCellValueFactory(new PropertyValueFactory<>("exactAddress"));
        areatableview.setCellValueFactory(new PropertyValueFactory<>("area"));
        RoadNotableview.setCellValueFactory(new PropertyValueFactory<>("roadNo"));
        Landmarktableview.setCellValueFactory(new PropertyValueFactory<>("landmark"));
        Statustableview.setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    @javafx.fxml.FXML
    public void submitlocationonaction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void cleanonaction(ActionEvent actionEvent) {
    }
}