package main.project.fire_brigade.Jarif.controller_class.Fire_Safety_Inspector;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import main.project.fire_brigade.HelloApplication;
import main.project.fire_brigade.Jarif.model_class.fire_safety_inspector.Building;
import main.project.fire_brigade.Jarif.model_class.fire_safety_inspector.SafetyChecklist;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;


public class safetyChecklistViewController
{
    @javafx.fxml.FXML
    private CheckBox smokeDetectorCheckBox;
    @javafx.fxml.FXML
    private DatePicker inspectionDateDatePicker;
    @javafx.fxml.FXML
    private Label statusValidationMessageLabel;
    @javafx.fxml.FXML
    private Label checklistScoreLabel;
    @javafx.fxml.FXML
    private CheckBox sprinklerCheckBox;
    @javafx.fxml.FXML
    private CheckBox fireExtinguisherCheckBox;
    @javafx.fxml.FXML
    private CheckBox fireAlarmCheckBox;
    @javafx.fxml.FXML
    private Label safetyStatusLabel;
    @javafx.fxml.FXML
    private CheckBox emergencyExitCheckBox;
    @javafx.fxml.FXML
    private TextArea additionalNotesTextArea;
    @javafx.fxml.FXML
    private ComboBox<String> buildingNameComboBox;

    public static ArrayList<SafetyChecklist> checklistList = new ArrayList<SafetyChecklist>();

    @javafx.fxml.FXML
    public void initialize() {
        for (Building b : registerBuildingProfileViewController.buildingList) {
            buildingNameComboBox.getItems().add(b.getBuildingName());
        }
    }

    @javafx.fxml.FXML
    public void saveChecklistButtonOnAction(ActionEvent actionEvent) {
        String buildingName = buildingNameComboBox.getValue();
        LocalDate date = inspectionDateDatePicker.getValue();
        String notes = additionalNotesTextArea.getText();

        boolean extinguisher = fireExtinguisherCheckBox.isSelected();
        boolean exitClear = emergencyExitCheckBox.isSelected();
        boolean smokeDetector = smokeDetectorCheckBox.isSelected();
        boolean fireAlarm = fireAlarmCheckBox.isSelected();
        boolean sprinkler = sprinklerCheckBox.isSelected();

        if (buildingName == null || date == null) {
            statusValidationMessageLabel.setText("Please select a building and inspection date!");
            return;
        }


        SafetyChecklist c1 = new SafetyChecklist(
                buildingName, "", notes, date,
                extinguisher, exitClear, smokeDetector, fireAlarm, sprinkler, 0
        );
        int score = c1.calculateScoreAndStatus();
        checklistList.add(c1);
        checklistScoreLabel.setText(score + " / 100");
        safetyStatusLabel.setText(c1.getSafetyStatus());
        statusValidationMessageLabel.setText("Safety checklist saved successfully!");

        buildingNameComboBox.setValue(null);
        inspectionDateDatePicker.setValue(null);
        fireExtinguisherCheckBox.setSelected(false);
        emergencyExitCheckBox.setSelected(false);
        smokeDetectorCheckBox.setSelected(false);
        fireAlarmCheckBox.setSelected(false);
        sprinklerCheckBox.setSelected(false);
        additionalNotesTextArea.clear();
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