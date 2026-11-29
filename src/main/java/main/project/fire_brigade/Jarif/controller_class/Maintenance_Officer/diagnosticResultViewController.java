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
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import main.project.fire_brigade.HelloApplication;
import main.project.fire_brigade.Jarif.model_class.maintenance_officer.DiagnosticResult;
import main.project.fire_brigade.Jarif.model_class.maintenance_officer.Vehicle;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class diagnosticResultViewController
{
    @javafx.fxml.FXML
    private ComboBox<String> resultStatusComboBox;
    @javafx.fxml.FXML
    private TableColumn<DiagnosticResult, LocalDate>  diagnosticDateColumnView;
    @javafx.fxml.FXML
    private TableColumn<DiagnosticResult, String> diagnosticNoteColumnView;
    @javafx.fxml.FXML
    private TableColumn<DiagnosticResult, String> resultStatusColumnView;
    @javafx.fxml.FXML
    private TableView<DiagnosticResult> diagnosticResultTableView;
    @javafx.fxml.FXML
    private Label statusValidationMessageLabel;
    @javafx.fxml.FXML
    private TextArea diagnosticNoteTextArea;
    @javafx.fxml.FXML
    private DatePicker diagnosticDateDatePicker;
    @javafx.fxml.FXML
    private TextField vehicleIdTextField;
    @javafx.fxml.FXML
    private TableColumn<DiagnosticResult, String> vehicleIdColumnView;
    @javafx.fxml.FXML
    private TableColumn<DiagnosticResult, String> diagnosticTestNameColumnView;
    @javafx.fxml.FXML
    private TextField diagnosticTestTextField;

    public static ArrayList<DiagnosticResult> diagnosticList = new ArrayList<DiagnosticResult>();

    @javafx.fxml.FXML
    public void initialize() {
        resultStatusComboBox.getItems().addAll("Passed", "Failed", "Needs Repair", "Warning");
        vehicleIdColumnView.setCellValueFactory(new PropertyValueFactory<>("vehicleId"));
        diagnosticTestNameColumnView.setCellValueFactory(new PropertyValueFactory<>("testName"));
        diagnosticDateColumnView.setCellValueFactory(new PropertyValueFactory<>("diagnosticDate"));
        resultStatusColumnView.setCellValueFactory(new PropertyValueFactory<>("resultStatus"));
        diagnosticNoteColumnView.setCellValueFactory(new PropertyValueFactory<>("diagnosticNotes"));

        for (DiagnosticResult d : diagnosticList) {
            diagnosticResultTableView.getItems().add(d);
        }
    }

    @javafx.fxml.FXML
    public void saveResultButtonOnAction(ActionEvent actionEvent) {
        String vehicleId = vehicleIdTextField.getText();
        String testName = diagnosticTestTextField.getText();
        LocalDate date = diagnosticDateDatePicker.getValue();
        String status = resultStatusComboBox.getValue();
        String notes = diagnosticNoteTextArea.getText();



        if (vehicleId.isEmpty() || testName.isEmpty() || date == null
                || status == null || notes.isEmpty()) {
            statusValidationMessageLabel.setText("Please fill up all fields!");
            return;
        }
        // Step 3: Check if Vehicle ID exists using a simple for loop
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


        DiagnosticResult result = new DiagnosticResult(vehicleId, testName, status, notes, date);
        diagnosticList.add(result);
        diagnosticResultTableView.getItems().add(result);


        statusValidationMessageLabel.setText("Diagnostic result saved successfully!");
        vehicleIdTextField.clear();
        diagnosticTestTextField.clear();
        diagnosticDateDatePicker.setValue(null);
        resultStatusComboBox.setValue(null);
        diagnosticNoteTextArea.clear();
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