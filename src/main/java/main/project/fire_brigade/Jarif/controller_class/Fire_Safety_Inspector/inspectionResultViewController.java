package main.project.fire_brigade.Jarif.controller_class.Fire_Safety_Inspector;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import main.project.fire_brigade.Jarif.model_class.fire_safety_inspector.InspectionResult;


import java.awt.*;
import java.time.LocalDate;


public class inspectionResultViewController
{
    @javafx.fxml.FXML
    private Label statusValidationMessageLabel;
    @javafx.fxml.FXML
    private RadioButton failRadioButton;
    @javafx.fxml.FXML
    private TableColumn<InspectionResult, String> inspectionRefColumnView;
    @javafx.fxml.FXML
    private TableView<InspectionResult> recordInspectionResultTableView;
    @javafx.fxml.FXML
    private RadioButton passRadioButton;
    @javafx.fxml.FXML
    private TableColumn<InspectionResult, String> inspectionNotesColumnView;
    @javafx.fxml.FXML
    private RadioButton conditionalRadioButton;
    @javafx.fxml.FXML
    private TextField inspectionRefTextField;
    @javafx.fxml.FXML
    private TableColumn<InspectionResult, String> buildingNameColumnView;
    @javafx.fxml.FXML
    private TableColumn<InspectionResult, String> resultOutcomeColumnView;
    @javafx.fxml.FXML
    private TextArea inspectionNotesTextArea;
    @javafx.fxml.FXML
    private ComboBox<String> buildingNameComboBox;
    @javafx.fxml.FXML
    private DatePicker inspectionDateDatePicker;
    @javafx.fxml.FXML
    private TableColumn<InspectionResult, LocalDate> dateColumnView;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void saveResultButtonOnAction(ActionEvent actionEvent) {
    }
}