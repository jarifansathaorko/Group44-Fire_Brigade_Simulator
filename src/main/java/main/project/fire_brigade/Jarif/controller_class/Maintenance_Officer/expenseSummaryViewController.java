package main.project.fire_brigade.Jarif.controller_class.Maintenance_Officer;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import main.project.fire_brigade.HelloApplication;


import java.io.IOException;

public class expenseSummaryViewController
{
    @javafx.fxml.FXML
    private Label statusValidationMessageLabel;
    @javafx.fxml.FXML
    private TextField yearTextField;
    @javafx.fxml.FXML
    private ComboBox<String> monthComboBox;

    @javafx.fxml.FXML
    private TextArea expenseSummaryTextArea;

    @javafx.fxml.FXML
    public void initialize() {
        monthComboBox.getItems().setAll(
                "January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"
        );
    }

    @javafx.fxml.FXML
    public void generateSummaryAndChartButtonOnAction(ActionEvent actionEvent) {
        String month = monthComboBox.getValue();
        String yearText = yearTextField.getText();

        if (month == null || yearText.isEmpty()) {
            statusValidationMessageLabel.setText("Please select month and enter year!");
            return;
        }



    }



    @javafx.fxml.FXML
    public void backButtonOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Jarif/Maintenance Officer/maintenanceOfficerDashboard.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setTitle("Maintenance Officer Dashboard");
        stage.setScene(scene);
        stage.show();
    }
}