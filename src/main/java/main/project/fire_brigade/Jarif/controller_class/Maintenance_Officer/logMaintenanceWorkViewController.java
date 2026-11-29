package main.project.fire_brigade.Jarif.controller_class.Maintenance_Officer;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import main.project.fire_brigade.HelloApplication;
import main.project.fire_brigade.Jarif.model_class.maintenance_officer.MaintenanceRecord;
import javafx.scene.control.cell.PropertyValueFactory;
import main.project.fire_brigade.Jarif.model_class.maintenance_officer.Vehicle;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class logMaintenanceWorkViewController
{
    @javafx.fxml.FXML
    private Label statusValidationMessageLabel;
    @javafx.fxml.FXML
    private TextArea maintenanceDescriptionTextArea;
    @javafx.fxml.FXML
    private TextField vehicleIdTextField;
    @javafx.fxml.FXML
    private ComboBox<String> maintenanceTypeComboBox;
    @javafx.fxml.FXML
    private TextField maintenanceCostTextField;
    @javafx.fxml.FXML
    private DatePicker maintenanceDateDatePicker;
    @javafx.fxml.FXML
    private TableColumn<MaintenanceRecord, LocalDate> maintenanceDateColumnView;
    @javafx.fxml.FXML
    private TableColumn<MaintenanceRecord, String> maintenanceDescriptionColumnView;
    @javafx.fxml.FXML
    private TableColumn<MaintenanceRecord, String> maintenanceTypeColumnView;
    @javafx.fxml.FXML
    private TableColumn<MaintenanceRecord, String> vehicleIdColumnView;
    @javafx.fxml.FXML
    private TableView<MaintenanceRecord> logMaintenanceWorkTableView;
    @javafx.fxml.FXML
    private TableColumn<MaintenanceRecord, Double> maintenanceCostColumnView;

    public static ArrayList<MaintenanceRecord> maintenanceList = new ArrayList<MaintenanceRecord>();

    @javafx.fxml.FXML
    public void initialize() {
        maintenanceTypeComboBox.getItems().addAll(
                "Engine Repair", "Brake Service", "Pump Inspection", "Oil Change",
                "Tire Replacement", "Electrical Repair","General Service"
        );
        vehicleIdColumnView.setCellValueFactory(new PropertyValueFactory<>("vehicleId"));
        maintenanceTypeColumnView.setCellValueFactory(new PropertyValueFactory<>("maintenanceType"));
        maintenanceCostColumnView.setCellValueFactory(new PropertyValueFactory<>("maintenanceCost"));
        maintenanceDateColumnView.setCellValueFactory(new PropertyValueFactory<>("maintenanceDate"));
        maintenanceDescriptionColumnView.setCellValueFactory(new PropertyValueFactory<>("description"));

        for (MaintenanceRecord r : maintenanceList) {
            logMaintenanceWorkTableView.getItems().add(r);
        }
    }

    @javafx.fxml.FXML
    public void logMaintenanceButtonOnAction(ActionEvent actionEvent) {
        String vehicleId = vehicleIdTextField.getText();
        String type = maintenanceTypeComboBox.getValue();
        String costText = maintenanceCostTextField.getText();
        LocalDate date = maintenanceDateDatePicker.getValue();
        String description = maintenanceDescriptionTextArea.getText();



        if (vehicleId.isEmpty() || type == null || costText.isEmpty()
                || date == null || description.isEmpty()) {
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



        double cost = Double.parseDouble(costText);
        if (cost < 0) {
            statusValidationMessageLabel.setText("Maintenance cost cannot be negative!");
            return;
        }

        MaintenanceRecord record = new MaintenanceRecord(vehicleId, type, description, cost, date);
        maintenanceList.add(record);
        logMaintenanceWorkTableView.getItems().add(record);


        statusValidationMessageLabel.setText("Maintenance work logged successfully!");
        vehicleIdTextField.clear();
        maintenanceTypeComboBox.setValue(null);
        maintenanceCostTextField.clear();
        maintenanceDateDatePicker.setValue(null);
        maintenanceDescriptionTextArea.clear();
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
    public void recordSparePartsButtonOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Jarif/Maintenance Officer/sparePartUsage.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setTitle("Record Spare Parts");
        stage.setScene(scene);
        stage.show();
    }
}