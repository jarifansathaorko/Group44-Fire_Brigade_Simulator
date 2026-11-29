package main.project.fire_brigade.Bushra.controller_class.EmergencyCaller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
import main.project.fire_brigade.HelloApplication;

import java.io.IOException;

public class FireDetails
{
    @javafx.fxml.FXML
    private ComboBox <String> smokeconditioncombobox;
    @javafx.fxml.FXML
    private TextArea affectedareacombobox;
    @javafx.fxml.FXML
    private ComboBox <String>firetypecombobox;
    @javafx.fxml.FXML
    private ComboBox <String>flameconditioncombobox;
    @javafx.fxml.FXML
    private ComboBox <String>severityleveltextfield;
    @javafx.fxml.FXML
    private ComboBox <String>firesizecombobox;

    @javafx.fxml.FXML
    public void initialize() {
        firetypecombobox.getItems().addAll("Electrical Fire", "Gas Fire", "Chemical Fire", "Kitchen Fire", "Vehicle Fire", "Building Fire", "Forest Fire");
        firesizecombobox.getItems().addAll("Small", "Medium", "Large", "Very Large");
        smokeconditioncombobox.getItems().addAll("Light Smoke", "Moderate Smoke", "Heavy Smoke", "Toxic Smoke");
        flameconditioncombobox.getItems().addAll("No Visible Flame", "Small Flame", "Moderate Flame", "Large Flame", "Rapidly Spreading Flame");
        severityleveltextfield.getItems().addAll("Low", "Moderate", "High", "Critical");
    }

    @javafx.fxml.FXML
    public void severitylevelonaction() {
        String fireType = firetypecombobox.getValue();
        String fireSize = firesizecombobox.getValue();
        String smokeCondition = smokeconditioncombobox.getValue();
        String flameCondition = flameconditioncombobox.getValue();
        String affectedArea = affectedareacombobox.getText();
        String severityLevel = severityleveltextfield.getValue();

        if (fireType == null || fireSize == null || smokeCondition == null
                || flameCondition == null || affectedArea.trim().isEmpty()
                || severityLevel == null) {
            new Alert(Alert.AlertType.WARNING, "Please fill in all fire details.").show();
            return;
        }

        String details = "Fire Type: " + fireType
                + "\nFire Size: " + fireSize
                + "\nSmoke Condition: " + smokeCondition
                + "\nFlame Condition: " + flameCondition
                + "\nAffected Area: " + affectedArea
                + "\nFire Severity: " + severityLevel;

        new Alert(Alert.AlertType.INFORMATION, "Fire details submitted!\n\n" + details).show();
        clearonaction();

    }

    @javafx.fxml.FXML
    public void clearonaction() {
        firetypecombobox.setValue(null);
        firesizecombobox.setValue(null);
        smokeconditioncombobox.setValue(null);
        flameconditioncombobox.setValue(null);
        affectedareacombobox.clear();
        severityleveltextfield.setValue(null);
    }


    @javafx.fxml.FXML
    public void backonaction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Bushra/EmergencyCaller/EmergencyCallerDashboard.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();

    }
}