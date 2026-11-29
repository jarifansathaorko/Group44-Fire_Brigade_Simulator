package main.project.fire_brigade.Jarif.controller_class.Fire_Safety_Inspector;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import main.project.fire_brigade.HelloApplication;
import main.project.fire_brigade.Jarif.model_class.fire_safety_inspector.Building;
import main.project.fire_brigade.Jarif.model_class.fire_safety_inspector.ComplianceNotice;
import java.time.LocalDate;
import java.io.IOException;
import java.util.ArrayList;


public class complianceNoticeViewController
{
    @javafx.fxml.FXML
    private TextArea issuedNoticeTextArea;
    @javafx.fxml.FXML
    private Label statusValidationMessageLabel;
    @javafx.fxml.FXML
    private DatePicker noticeDateDatePicker;
    @javafx.fxml.FXML
    private TextArea noticeDetailsTextArea;
    @javafx.fxml.FXML
    private TextField noticeRefTextField;
    @javafx.fxml.FXML
    private ComboBox<String> buildingNameComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> noticeTypeComboBox;

    public static ArrayList<ComplianceNotice> noticeList = new ArrayList<ComplianceNotice>();

    @javafx.fxml.FXML
    public void initialize() {
        noticeTypeComboBox.getItems().addAll("Warning Notice", "Improvement Notice", "Shutdown Notice", "Fine Notice");

        for (Building b : registerBuildingProfileViewController.buildingList) {
            buildingNameComboBox.getItems().add(b.getBuildingName());
        }
    }

    @javafx.fxml.FXML
    public void issueNoticeButtonOnAction(ActionEvent actionEvent) {
        String buildingName = buildingNameComboBox.getValue();
        String noticeRef = noticeRefTextField.getText();
        String noticeType = noticeTypeComboBox.getValue();
        LocalDate noticeDate = noticeDateDatePicker.getValue();
        String noticeDetails = noticeDetailsTextArea.getText();


        if (buildingName == null || noticeRef.isEmpty() || noticeType == null
                || noticeDate == null || noticeDetails.isEmpty()) {
            statusValidationMessageLabel.setText("Please fill up all fields!");
            return;
        }




        ComplianceNotice n1 = new ComplianceNotice(buildingName, noticeRef, noticeType, noticeDetails, noticeDate);
        noticeList.add(n1);
        issuedNoticeTextArea.setText(n1.formatNotice());


        statusValidationMessageLabel.setText("Compliance notice issued successfully!");
        buildingNameComboBox.setValue(null);
        noticeRefTextField.clear();
        noticeTypeComboBox.setValue(null);
        noticeDateDatePicker.setValue(null);
        noticeDetailsTextArea.clear();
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