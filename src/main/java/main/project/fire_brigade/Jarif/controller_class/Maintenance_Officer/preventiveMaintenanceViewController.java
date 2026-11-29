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
import main.project.fire_brigade.Jarif.model_class.maintenance_officer.MaintenanceSchedule;
import javafx.scene.control.cell.PropertyValueFactory;
import main.project.fire_brigade.Jarif.model_class.maintenance_officer.Vehicle;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class preventiveMaintenanceViewController
{
    @javafx.fxml.FXML
    private TableColumn<MaintenanceSchedule, LocalDate> maintenanceDateColumnView;
    @javafx.fxml.FXML
    private TableColumn<MaintenanceSchedule, String> maintenanceNotesColumnView;
    @javafx.fxml.FXML
    private Label statusValidationMessageLabel;
    @javafx.fxml.FXML
    private TableView<MaintenanceSchedule> preventiveMaintenanceTableView;
    @javafx.fxml.FXML
    private TableColumn<MaintenanceSchedule, String> maintenanceTypeColumnView;
    @javafx.fxml.FXML
    private TextField vehicleIdTextField;
    @javafx.fxml.FXML
    private TableColumn<MaintenanceSchedule, String> vehicleIdColumnView;
    @javafx.fxml.FXML
    private TextArea maintenanceNotesTextArea;
    @javafx.fxml.FXML
    private ComboBox<String> scheduleTypeComboBox;
    @javafx.fxml.FXML
    private DatePicker maintenanceDateDatePicker;

    public static ArrayList<MaintenanceSchedule> scheduleList = new ArrayList<MaintenanceSchedule>();

    @javafx.fxml.FXML
    public void initialize() {
        scheduleTypeComboBox.getItems().addAll("Monthly", "Quarterly", "Annually");
        vehicleIdColumnView.setCellValueFactory(new PropertyValueFactory<>("vehicleId"));
        maintenanceTypeColumnView.setCellValueFactory(new PropertyValueFactory<>("scheduleType"));
        maintenanceDateColumnView.setCellValueFactory(new PropertyValueFactory<>("maintenanceDate"));
        maintenanceNotesColumnView.setCellValueFactory(new PropertyValueFactory<>("maintenanceNotes"));

        for (MaintenanceSchedule ms : scheduleList) {
            preventiveMaintenanceTableView.getItems().add(ms);
        }
    }

    @javafx.fxml.FXML
    public void scheduleButtonOnAction(ActionEvent actionEvent) {
        String vehicleId = vehicleIdTextField.getText();
        String scheduleType = scheduleTypeComboBox.getValue();
        LocalDate date = maintenanceDateDatePicker.getValue();
        String notes = maintenanceNotesTextArea.getText();


        if (vehicleId.isEmpty() || scheduleType == null || date == null || notes.isEmpty()) {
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



        MaintenanceSchedule schedule = new MaintenanceSchedule("", vehicleId, scheduleType, notes, date);
        String generatedId = schedule.generateScheduleId();
        scheduleList.add(schedule);
        preventiveMaintenanceTableView.getItems().add(schedule);


        statusValidationMessageLabel.setText("Preventive maintenance scheduled! ID: " + generatedId);
        vehicleIdTextField.clear();
        scheduleTypeComboBox.setValue(null);
        maintenanceDateDatePicker.setValue(null);
        maintenanceNotesTextArea.clear();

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