package main.project.fire_brigade.Jarif.controller_class.Fire_Safety_Inspector;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import main.project.fire_brigade.HelloApplication;
import main.project.fire_brigade.Jarif.model_class.fire_safety_inspector.Building;
import main.project.fire_brigade.Jarif.model_class.fire_safety_inspector.SafetyViolation;

import java.io.IOException;
import java.util.ArrayList;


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

    public static ArrayList<SafetyViolation> violationList = new ArrayList<SafetyViolation>();

    @javafx.fxml.FXML
    public void initialize() {
        violationTypeComboBox.getItems().addAll("Blocked Exit", "Expired Extinguisher", "Faulty Alarm", "Missing Sprinkler", "Electrical Hazard");
        for (Building b : registerBuildingProfileViewController.buildingList) {
            buildingNameComboBox.getItems().add(b.getBuildingName());
        }

        ToggleGroup tg = new ToggleGroup();
        lowRadioButton.setToggleGroup(tg);
        mediumRadioButton.setToggleGroup(tg);
        highRadioButton.setToggleGroup(tg);

        idColumnView.setCellValueFactory(new PropertyValueFactory<>("violationId"));
        buildingNameColumnView.setCellValueFactory(new PropertyValueFactory<>("buildingName"));
        violationLocationColumnView.setCellValueFactory(new PropertyValueFactory<>("violationLocation"));
        violationTypeColumnView.setCellValueFactory(new PropertyValueFactory<>("violationType"));
        severityLevelColumnView.setCellValueFactory(new PropertyValueFactory<>("severityLevel"));

        for (SafetyViolation v : violationList) {
            logSafetyViolationTableView.getItems().add(v);
        }

    }

    @javafx.fxml.FXML
    public void logViolationButtonOnAction(ActionEvent actionEvent) {
        String buildingName = buildingNameComboBox.getValue();
        String location = violationLocationTextField.getText();
        String type = violationTypeComboBox.getValue();
        String description = descriptionTextArea.getText();

        String severity = "";
        if (lowRadioButton.isSelected()) {
            severity = "Low";
        } else if (mediumRadioButton.isSelected()) {
            severity = "Medium";
        } else if (highRadioButton.isSelected()) {
            severity = "High";
        }


        if (buildingName == null || location.isEmpty() || type == null
                || severity.isEmpty() || description.isEmpty()) {
            statusValidationMessageLabel.setText("Please fill up all fields!");
            return;
        }


        SafetyViolation v1 = new SafetyViolation("", buildingName, location, type, severity, description);
        String generatedId = v1.generateViolationId(violationList.size() + 1);
        violationList.add(v1);
        logSafetyViolationTableView.getItems().add(v1);


        statusValidationMessageLabel.setText("Violation logged! ID: " + generatedId);
        buildingNameComboBox.setValue(null);
        violationLocationTextField.clear();
        violationTypeComboBox.setValue(null);
        lowRadioButton.setSelected(false);
        mediumRadioButton.setSelected(false);
        highRadioButton.setSelected(false);
        descriptionTextArea.clear();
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