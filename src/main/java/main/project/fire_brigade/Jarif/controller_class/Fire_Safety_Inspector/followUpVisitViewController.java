package main.project.fire_brigade.Jarif.controller_class.Fire_Safety_Inspector;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import main.project.fire_brigade.Jarif.model_class.fire_safety_inspector.FollowUpVisit;

import java.time.LocalDate;


public class followUpVisitViewController
{
    @javafx.fxml.FXML
    private TableView<FollowUpVisit> recordedFollowUpVisitTableView;
    @javafx.fxml.FXML
    private DatePicker followUpDateDatePicker;
    @javafx.fxml.FXML
    private TextArea followUpNotesTextArea;
    @javafx.fxml.FXML
    private TableColumn<FollowUpVisit, String> followUpResultColumnView;
    @javafx.fxml.FXML
    private RadioButton notCorrectedRadioButton;
    @javafx.fxml.FXML
    private Label statusValidationMessageLabel;
    @javafx.fxml.FXML
    private TableColumn<FollowUpVisit, String> inspectionAreaColumnView;
    @javafx.fxml.FXML
    private RadioButton partiallyCorrectedRadioButton;
    @javafx.fxml.FXML
    private TableColumn<FollowUpVisit, String> followUpNotesColumnView;
    @javafx.fxml.FXML
    private RadioButton correctedRadioButton;
    @javafx.fxml.FXML
    private TableColumn<FollowUpVisit, LocalDate> followUpDateColumnView;
    @javafx.fxml.FXML
    private TextField inspectionAreaTextField;
    @javafx.fxml.FXML
    private TableColumn<FollowUpVisit, String> buildingNameColumnView;
    @javafx.fxml.FXML
    private ComboBox<String> buildingNameComboBox;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void saveFollowUpButtonOnAction(ActionEvent actionEvent) {
    }
}