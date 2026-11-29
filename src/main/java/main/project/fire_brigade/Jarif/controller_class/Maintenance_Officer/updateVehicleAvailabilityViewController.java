package main.project.fire_brigade.Jarif.controller_class.Maintenance_Officer;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import main.project.fire_brigade.HelloApplication;
import main.project.fire_brigade.Jarif.model_class.maintenance_officer.Vehicle;
import main.project.fire_brigade.Jarif.model_class.maintenance_officer.VehicleAvailability;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.util.ArrayList;

public class updateVehicleAvailabilityViewController
{
    @javafx.fxml.FXML
    private TableColumn<VehicleAvailability, String> availabilityStateColumnView;
    @javafx.fxml.FXML
    private Label statusValidationMessageLabel;
    @javafx.fxml.FXML
    private TextArea reasonForStatusChangeDescriptionTextArea;
    @javafx.fxml.FXML
    private TextField vehicleIdTextField;
    @javafx.fxml.FXML
    private ComboBox<String> availabilityStateComboBox;
    @javafx.fxml.FXML
    private TableColumn<VehicleAvailability, String> vehicleIdColumnView;
    @javafx.fxml.FXML
    private TableView<VehicleAvailability> updateVehicleAvailabilityTableView;
    @javafx.fxml.FXML
    private TableColumn<VehicleAvailability, String> changeReasonColumnView;

    public static ArrayList<VehicleAvailability> availabilityList = new ArrayList<VehicleAvailability>();

    @javafx.fxml.FXML
    public void initialize() {
        availabilityStateComboBox.getItems().addAll("Available", "Under Maintenance", "Out of Service", "In Workshop", "Reserved");
        vehicleIdColumnView.setCellValueFactory(new PropertyValueFactory<>("vehicleId"));
        availabilityStateColumnView.setCellValueFactory(new PropertyValueFactory<>("availabilityState"));
        changeReasonColumnView.setCellValueFactory(new PropertyValueFactory<>("statusChangeReason"));

        for (VehicleAvailability va : availabilityList) {
            updateVehicleAvailabilityTableView.getItems().add(va);
        }
    }

    @javafx.fxml.FXML
    public void updateStatusButtonOnAction(ActionEvent actionEvent) {
        String vehicleId = vehicleIdTextField.getText();
        String state = availabilityStateComboBox.getValue();
        String reason = reasonForStatusChangeDescriptionTextArea.getText();


        if (vehicleId.isEmpty() || state == null || reason.isEmpty()) {
            statusValidationMessageLabel.setText("Please fill up all fields!");
            return;
        }
        boolean vehicleFound = false;
        for (Vehicle v : addNewVehicleViewController.vehicleList) {
            if (v.getVehicleId().equals(vehicleId)) {
                vehicleFound = true;
            }
        }
        if (vehicleFound == false) {
            statusValidationMessageLabel.setText("Error: Vehicle ID not found!");
            return;
        }


        VehicleAvailability newVa = new VehicleAvailability(vehicleId, state, reason);
        availabilityList.add(newVa);
        updateVehicleAvailabilityTableView.getItems().add(newVa);
        statusValidationMessageLabel.setText("Vehicle availability saved!");

        vehicleIdTextField.clear();
        availabilityStateComboBox.setValue(null);
        reasonForStatusChangeDescriptionTextArea.clear();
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
    public void diagnosticResultButtonOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Jarif/Maintenance Officer/diagnosticResult.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setTitle("Diagnostic Result");
        stage.setScene(scene);
        stage.show();
    }
}