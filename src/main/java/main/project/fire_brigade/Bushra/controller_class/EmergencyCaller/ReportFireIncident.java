package main.project.fire_brigade.Bushra.controller_class.EmergencyCaller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import main.project.fire_brigade.HelloApplication;

import java.io.IOException;

public class ReportFireIncident
{
    @javafx.fxml.FXML
    private TextField incidentlocationtextfield;
    @javafx.fxml.FXML
    private DatePicker incidentdatedatepicker;
    @javafx.fxml.FXML
    private TextArea descriptiontextarea;
    @javafx.fxml.FXML
    private ComboBox <String>incidenttypecombobox;
    @javafx.fxml.FXML
    private Label reporttextfield;
    @javafx.fxml.FXML
    private TextField timetextfield;
    @javafx.fxml.FXML
    private ComboBox<String> selectseveritycombobox;

    @javafx.fxml.FXML
    public void initialize() {
        incidenttypecombobox.getItems().addAll("Fire", "Road Accident" ,"Medical Emergency" ,"Rescue" , "Gas Leak", "Electrical Fire");
        selectseveritycombobox.getItems().addAll("Low","Medium", "High", "Critical");
    }

    @javafx.fxml.FXML
    public void clearonaction() {
        incidenttypecombobox.setValue(null);
        selectseveritycombobox.setValue(null);
        incidentlocationtextfield.clear();
        incidentdatedatepicker.setValue(null);
        timetextfield.clear();
        descriptiontextarea.clear();
        reporttextfield.setText("reportfield");
    }

    @javafx.fxml.FXML
    public void descriptiononaction() {
        String type = incidenttypecombobox.getValue();
        String severity = selectseveritycombobox.getValue();
        String location = incidentlocationtextfield.getText();
        String time = timetextfield.getText();
        String description = descriptiontextarea.getText();

        if (type == null || severity == null || location.isEmpty()
                || incidentdatedatepicker.getValue() == null || time.isEmpty() || description.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please fill in all required fields.").show();
            return;
        }

        String reportId = "REP-" + (int) (Math.random() * 9000 + 1000);
        reporttextfield.setText(reportId);
        new Alert(Alert.AlertType.INFORMATION, "Incident Reported! ID: " + reportId).show();
        clearonaction();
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