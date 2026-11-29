package main.project.fire_brigade.Jarif.controller_class.Fire_Safety_Inspector;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import main.project.fire_brigade.HelloApplication;
import main.project.fire_brigade.Jarif.model_class.fire_safety_inspector.Building;
import main.project.fire_brigade.Jarif.model_class.fire_safety_inspector.InspectionResult;


import java.awt.*;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;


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

    public static ArrayList<InspectionResult> resultList = new ArrayList<InspectionResult>();

    @javafx.fxml.FXML
    public void initialize() {
        ToggleGroup tg = new ToggleGroup();
        passRadioButton.setToggleGroup(tg);
        failRadioButton.setToggleGroup(tg);
        conditionalRadioButton.setToggleGroup(tg);

        for (Building b : registerBuildingProfileViewController.buildingList) {
            buildingNameComboBox.getItems().add(b.getBuildingName());
        }

        inspectionRefColumnView.setCellValueFactory(new PropertyValueFactory<>("inspectionRef"));
        buildingNameColumnView.setCellValueFactory(new PropertyValueFactory<>("buildingName"));
        resultOutcomeColumnView.setCellValueFactory(new PropertyValueFactory<>("resultOutcome"));
        dateColumnView.setCellValueFactory(new PropertyValueFactory<>("inspectionDate"));
        inspectionNotesColumnView.setCellValueFactory(new PropertyValueFactory<>("inspectionNotes"));

        for (InspectionResult r : resultList) {
            recordInspectionResultTableView.getItems().add(r);
        }
    }

    @javafx.fxml.FXML
    public void saveResultButtonOnAction(ActionEvent actionEvent) {
        String ref = inspectionRefTextField.getText();
        String buildingName = buildingNameComboBox.getValue();
        LocalDate date = inspectionDateDatePicker.getValue();
        String notes = inspectionNotesTextArea.getText();

        String outcome = "";
        if (passRadioButton.isSelected()) {
            outcome = "Pass";
        } else if (failRadioButton.isSelected()) {
            outcome = "Fail";
        } else if (conditionalRadioButton.isSelected()) {
            outcome = "Conditional";
        }

        if (ref.isEmpty() || buildingName == null || date == null
                || outcome.isEmpty() || notes.isEmpty()) {
            statusValidationMessageLabel.setText("Please fill up all fields!");
            return;
        }

        InspectionResult r1 = new InspectionResult(ref, buildingName, outcome, notes, date);
        resultList.add(r1);
        recordInspectionResultTableView.getItems().add(r1);


        statusValidationMessageLabel.setText("Inspection result saved successfully!");
        inspectionRefTextField.clear();
        buildingNameComboBox.setValue(null);
        inspectionDateDatePicker.setValue(null);
        passRadioButton.setSelected(false);
        failRadioButton.setSelected(false);
        conditionalRadioButton.setSelected(false);
        inspectionNotesTextArea.clear();
    }

    @javafx.fxml.FXML
    public void backButtonOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Jarif/Fire Safety Inspector/fireSafetyInspectorDashboard.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setTitle("Fire Safety Inspector Dashboard");
        stage.setScene(scene);
        stage.show();
    }
}