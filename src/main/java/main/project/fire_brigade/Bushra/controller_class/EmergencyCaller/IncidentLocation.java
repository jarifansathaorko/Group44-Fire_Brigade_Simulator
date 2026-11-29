package main.project.fire_brigade.Bushra.controller_class.EmergencyCaller;

import javafx.beans.property.Property;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import main.project.fire_brigade.Bushra.Model_class.EmergencyCaller.LocationRecord;
import main.project.fire_brigade.HelloApplication;

import java.io.IOException;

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
    private TableColumn<LocationRecord, String> ExactAddressytableview;
    @javafx.fxml.FXML
    private TableColumn<LocationRecord, String> Landmarktableview;
    @javafx.fxml.FXML
    private TableColumn<LocationRecord, String> Statustableview;
    @javafx.fxml.FXML
    private TableView<LocationRecord> incidentlocationtableview;
    @javafx.fxml.FXML
    private TableColumn<LocationRecord, Integer> RoadNotableview;
    @javafx.fxml.FXML
    private TableColumn<LocationRecord, String> areatableview;

    @javafx.fxml.FXML
    public void initialize() {
        ExactAddressytableview.setCellValueFactory(new PropertyValueFactory<>("exactAddress"));
        areatableview.setCellValueFactory(new PropertyValueFactory<>("area"));
        RoadNotableview.setCellValueFactory(new PropertyValueFactory<>("roadNo"));
        Landmarktableview.setCellValueFactory(new PropertyValueFactory<>("landmark"));
        Statustableview.setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    @javafx.fxml.FXML
    public void submitlocationonaction() {
        String exactAddress = exactaddresstextfield.getText().trim();
        String area = areanametextfield.getText().trim();
        String roadText = roadnumbertextfield.getText().trim();
        String landmark = landmarktextfield.getText().trim();

        if (exactAddress.isEmpty() || area.isEmpty() || roadText.isEmpty() || landmark.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please fill in all location fields.").show();
            return;
        }

        int roadNo;
        try {
            roadNo = Integer.parseInt(roadText);
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.WARNING, "Road number must be a valid number.").show();
            return;
        }

        LocationRecord record = new LocationRecord(exactAddress, area, roadNo, landmark, "Submitted");
        incidentlocationtableview.getItems().add(record);

        new Alert(Alert.AlertType.INFORMATION, "Location submitted!").show();
        cleanonaction();

    }

    @javafx.fxml.FXML
    public void cleanonaction() {
        exactaddresstextfield.clear();
        areanametextfield.clear();
        roadnumbertextfield.clear();
        landmarktextfield.clear();
    }

    @javafx.fxml.FXML
    public void backonaction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Bushra/EmergencyCaller/EmergencyCallerDashboard.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();

    }
}