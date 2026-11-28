package main.project.fire_brigade.Jarif.controller_class.Fire_Safety_Inspector;

import javafx.event.ActionEvent;
import javafx.scene.control.*;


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

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void issueNoticeButtonOnAction(ActionEvent actionEvent) {
    }
}