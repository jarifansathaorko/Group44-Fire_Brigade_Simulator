package main.project.fire_brigade.Bushra.controller_class.EmergencyCaller;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;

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
    public void severitylevelonaction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearonaction(ActionEvent actionEvent) {
    }
}