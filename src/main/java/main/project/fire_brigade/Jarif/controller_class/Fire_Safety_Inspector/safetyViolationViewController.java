package main.project.fire_brigade.Jarif.controller_class.Fire_Safety_Inspector;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import main.project.fire_brigade.Jarif.model_class.fire_safety_inspector.SafetyViolation;


public class safetyViolationViewController
{
    @javafx.fxml.FXML
    private RadioButton mediumRadioButton;
    @javafx.fxml.FXML
    private RadioButton lowRadioButton;
    @javafx.fxml.FXML
    private Label statusValidationMessageLabel;
    @javafx.fxml.FXML
    private TextField violationLocationTextField;
    @javafx.fxml.FXML
    private TextArea descriptionTextArea;
    @javafx.fxml.FXML
    private TableView<SafetyViolation> logSafetyViolationTableView;
    @javafx.fxml.FXML
    private TableColumn<SafetyViolation, String> violationLocationColumnView;
    @javafx.fxml.FXML
    private RadioButton highRadioButton;
    @javafx.fxml.FXML
    private TableColumn<SafetyViolation, String> idColumnView;
    @javafx.fxml.FXML
    private TableColumn<SafetyViolation, String> severityLevelColumnView;
    @javafx.fxml.FXML
    private TableColumn<SafetyViolation, String> buildingNameColumnView;
    @javafx.fxml.FXML
    private TableColumn<SafetyViolation, String> violationTypeColumnView;
    @javafx.fxml.FXML
    private ComboBox<String> violationTypeComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> buildingNameComboBox;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void logViolationButtonOnAction(ActionEvent actionEvent) {
    }
}