package main.project.fire_brigade.Bushra.controller_class.EmergencyCaller;

import javafx.event.ActionEvent;
import javafx.scene.control.*;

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
    public void clearonaction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void descriptiononaction(ActionEvent actionEvent) {
    }
}