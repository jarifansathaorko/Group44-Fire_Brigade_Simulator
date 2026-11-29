package main.project.fire_brigade.Bushra.controller_class.FireTruckDriver;

import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import main.project.fire_brigade.Bushra.Model_class.FireTruckDriver.ReadinessCheck;

public class TruckReadiness
{
    @javafx.fxml.FXML
    private ComboBox <String>fuellevelcombobox;
    @javafx.fxml.FXML
    private ComboBox <String>sirencombobox;
    @javafx.fxml.FXML
    private ComboBox <String>hoseconditioncombobox;
    @javafx.fxml.FXML
    private ComboBox <String>equipmentcombobox;
    @javafx.fxml.FXML
    private ComboBox <String>communicationcombobox;
    @javafx.fxml.FXML
    private ComboBox <String>lightcombobox;
    @javafx.fxml.FXML
    private ComboBox <String>pumpconditioncombobox;
    @javafx.fxml.FXML
    private ComboBox <String>watersupplycombobox;
    @javafx.fxml.FXML
    private ComboBox <String>engineconditioncombobox;

    @javafx.fxml.FXML
    public void initialize() {
        fuellevelcombobox.getItems().addAll("Full", "75%", "50%", "25%", "Low", "Empty");
        engineconditioncombobox.getItems().addAll("Excellent", "Good", "Fair", "Poor", "Not Working");
        watersupplycombobox.getItems().addAll("Full", "Adequate", "Low", "Empty");
        hoseconditioncombobox.getItems().addAll("Excellent", "Good", "Damaged", "Not Working");
        pumpconditioncombobox.getItems().addAll("Working", "Partially Working", "Not Working");
        equipmentcombobox.getItems().addAll("Complete", "Incomplete", "Missing", "Damaged");
        lightcombobox.getItems().addAll("Working", "Partially Working", "Not Working");
        sirencombobox.getItems().addAll("Working", "Partially Working", "Not Working");
        communicationcombobox.getItems().addAll("Working", "Partially Working", "Not Working");
    }

    @javafx.fxml.FXML
    public void clearonaction() {
        fuellevelcombobox.setValue(null);
        engineconditioncombobox.setValue(null);
        watersupplycombobox.setValue(null);
        hoseconditioncombobox.setValue(null);
        pumpconditioncombobox.setValue(null);
        equipmentcombobox.setValue(null);
        lightcombobox.setValue(null);
        sirencombobox.setValue(null);
        communicationcombobox.setValue(null);
    }

    @javafx.fxml.FXML
    public void submitreadinessonaction() {
        String fuel = fuellevelcombobox.getValue();
        String engine = engineconditioncombobox.getValue();
        String water = watersupplycombobox.getValue();
        String hose = hoseconditioncombobox.getValue();
        String pump = pumpconditioncombobox.getValue();
        String equipment = equipmentcombobox.getValue();
        String light = lightcombobox.getValue();
        String siren = sirencombobox.getValue();
        String comms = communicationcombobox.getValue();

        if (fuel == null || engine == null || water == null || hose == null
                || pump == null || equipment == null || light == null
                || siren == null || comms == null) {
            new Alert(Alert.AlertType.WARNING, "Please select all fields.").show();
            return;
        }

        new Alert(Alert.AlertType.INFORMATION, "Truck readiness submitted!").show();
        clearonaction();

    }

    @javafx.fxml.FXML
    public void backonaction(javafx.event.ActionEvent actionEvent) throws java.io.IOException {
        javafx.fxml.FXMLLoader fxmlLoader = new javafx.fxml.FXMLLoader(
                main.project.fire_brigade.HelloApplication.class.getResource("Bushra/Firetruckdriver/FireTruckDriver.fxml"));
        javafx.scene.Scene scene = new javafx.scene.Scene(fxmlLoader.load());
        javafx.stage.Stage stage = (javafx.stage.Stage) ((javafx.scene.Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }
}