package main.project.fire_brigade.Niha.controller_class.FireFighter;

import org.w3c.dom.Text;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.LocalDate;

public class SubmitEquipmentReportViewController
{
    @javafx.fxml.FXML
    private Label SubmitEquipmentReport;
    @javafx.fxml.FXML
    private Label EquipmentItem;
    @javafx.fxml.FXML
    private Label DetailDescripsiton;
    @javafx.fxml.FXML
    private Label UploadAttachment;
    @javafx.fxml.FXML
    private Text SubmissionOption;
    @javafx.fxml.FXML
    private Label SubmissionDate;
    @javafx.fxml.FXML
    private Label ReportedBy;

    @javafx.fxml.FXML
    public void initialize() {
        equipmentItemComboBox.getItems().addAll(
                "Fire Hose",
                "Oxygen Cylinder",
                "Fire Extinguisher",
                "Protective Helmet",
                "Thermal Camera"
        );
        equipmentItemComboBox.setValue("Fire Hose");
    }

    @javafx.fxml.FXML
    public void SubmitReportOnAction(ActionEvent actionEvent) {
        String selectedItem = equipmentItemComboBox.getValue();
        String description = (descriptionTextArea != null) ? descriptionTextArea.getText() : "No issues reported";
        String date = (submissionDatePicker != null && submissionDatePicker.getValue() != null)
                ? submissionDatePicker.getValue().toString()
                : LocalDate.now().toString();
        String reporter = (reportedByTextField != null && !reportedByTextField.getText().isEmpty())
                ? reportedByTextField.getText()
                : "FF-101";

        if (selectedItem == null) {
            return;
        }
    }

    @javafx.fxml.FXML
    public void BackOnAction(ActionEvent actionEvent) {
    }
}