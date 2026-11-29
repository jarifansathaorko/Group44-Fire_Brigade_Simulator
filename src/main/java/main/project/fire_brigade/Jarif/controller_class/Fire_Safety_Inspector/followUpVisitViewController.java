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
import main.project.fire_brigade.Jarif.model_class.fire_safety_inspector.FollowUpVisit;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;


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

    public static ArrayList<FollowUpVisit> followUpList = new ArrayList<FollowUpVisit>();

    @javafx.fxml.FXML
    public void initialize() {
        ToggleGroup tg = new ToggleGroup();
        correctedRadioButton.setToggleGroup(tg);
        partiallyCorrectedRadioButton.setToggleGroup(tg);
        notCorrectedRadioButton.setToggleGroup(tg);


        for (Building b : registerBuildingProfileViewController.buildingList) {
            buildingNameComboBox.getItems().add(b.getBuildingName());
        }


        buildingNameColumnView.setCellValueFactory(new PropertyValueFactory<>("buildingName"));
        inspectionAreaColumnView.setCellValueFactory(new PropertyValueFactory<>("inspectionArea"));
        followUpDateColumnView.setCellValueFactory(new PropertyValueFactory<>("followUpDate"));
        followUpResultColumnView.setCellValueFactory(new PropertyValueFactory<>("followUpResult"));
        followUpNotesColumnView.setCellValueFactory(new PropertyValueFactory<>("followUpNotes"));

        for (FollowUpVisit fv : followUpList) {
            recordedFollowUpVisitTableView.getItems().add(fv);
        }
    }



    @javafx.fxml.FXML
    public void saveFollowUpButtonOnAction(ActionEvent actionEvent) {
        String buildingName = buildingNameComboBox.getValue();
        String inspectionArea = inspectionAreaTextField.getText();
        LocalDate followUpDate = followUpDateDatePicker.getValue();
        String followUpNotes = followUpNotesTextArea.getText();



        String followUpResult = "";
        if (correctedRadioButton.isSelected()) {
            followUpResult = "Corrected";
        } else if (partiallyCorrectedRadioButton.isSelected()) {
            followUpResult = "Partially Corrected";
        } else if (notCorrectedRadioButton.isSelected()) {
            followUpResult = "Not Corrected";
        }



        if (buildingName == null || inspectionArea.isEmpty() || followUpDate == null
                || followUpResult.isEmpty() || followUpNotes.isEmpty()) {
            statusValidationMessageLabel.setText("Please fill up all fields!");
            return;
        }



        FollowUpVisit fv1 = new FollowUpVisit(buildingName, inspectionArea, followUpResult, followUpNotes, followUpDate);
        followUpList.add(fv1);
        recordedFollowUpVisitTableView.getItems().add(fv1);



        statusValidationMessageLabel.setText("Follow-up visit saved successfully!");
        buildingNameComboBox.setValue(null);
        inspectionAreaTextField.clear();
        followUpDateDatePicker.setValue(null);
        correctedRadioButton.setSelected(false);
        partiallyCorrectedRadioButton.setSelected(false);
        notCorrectedRadioButton.setSelected(false);
        followUpNotesTextArea.clear();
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