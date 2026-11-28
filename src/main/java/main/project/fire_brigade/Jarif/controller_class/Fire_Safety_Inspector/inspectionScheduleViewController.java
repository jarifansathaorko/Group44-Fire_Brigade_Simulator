package main.project.fire_brigade.Jarif.controller_class.Fire_Safety_Inspector;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import main.project.fire_brigade.Jarif.model_class.fire_safety_inspector.InspectionSchedule;

import java.time.LocalDate;


public class inspectionScheduleViewController
{
    @javafx.fxml.FXML
    private TableColumn<InspectionSchedule, String> inspectorNameColumnView;
    @javafx.fxml.FXML
    private TextField inspectorNameTextField;
    @javafx.fxml.FXML
    private DatePicker inspectionDateDatePicker;
    @javafx.fxml.FXML
    private Label statusValidationMessageLabel;
    @javafx.fxml.FXML
    private TableColumn<InspectionSchedule, LocalDate> inspectionDateColumnView;
    @javafx.fxml.FXML
    private TableColumn<InspectionSchedule, String> buildingNameColumnView;
    @javafx.fxml.FXML
    private TableColumn<InspectionSchedule, String> scheduleIdColumnView;
    @javafx.fxml.FXML
    private TableView<InspectionSchedule> scheduleFireSafetyInspectionTableView;
    @javafx.fxml.FXML
    private TableColumn<InspectionSchedule, String> typeColumnView;
    @javafx.fxml.FXML
    private ComboBox<String> typeComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> buildingNameComboBox;

    @javafx.fxml.FXML
    public void initialize() {
        buildingNameComboBox.getItems().addAll("City Plaza", "Metro Tower", "Green Hospital", "Central Mall");
        typeComboBox.getItems().addAll("Routine", "Emergency", "Follow-Up", "Annual");

    }

    @javafx.fxml.FXML
    public void scheduleButtonOnAction(ActionEvent actionEvent) {
    }
}