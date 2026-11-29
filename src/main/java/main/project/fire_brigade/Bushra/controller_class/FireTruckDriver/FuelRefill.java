package main.project.fire_brigade.Bushra.controller_class.FireTruckDriver;

import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import main.project.fire_brigade.Bushra.Model_class.FireTruckDriver.FuelRecord;

import java.time.LocalDate;

public class FuelRefill
{
    @javafx.fxml.FXML
    private DatePicker refildatedatepicker;
    @javafx.fxml.FXML
    private TextField fuelquantitytextfield;
    @javafx.fxml.FXML
    private TextArea stationnametextarea;
    @javafx.fxml.FXML
    private TextField fualcosrtextfield;
    @javafx.fxml.FXML
    private TextArea norestextarea;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void submitrefillonaction(ActionEvent actionEvent) {
        String quantity = fuelquantitytextfield.getText();
        String cost = fualcosrtextfield.getText();
        String station = stationnametextarea.getText();

        if (quantity.isEmpty() || refildatedatepicker.getValue() == null || cost.isEmpty() || station.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please fill in all required fields.").show();
            return;
        }

        new Alert(Alert.AlertType.INFORMATION, "Fuel refill submitted!").show();
        clearonaction(actionEvent);
    }

    @javafx.fxml.FXML
    public void clearonaction(ActionEvent actionEvent) {
        fuelquantitytextfield.clear();
        refildatedatepicker.setValue(null);
        fualcosrtextfield.clear();
        stationnametextarea.clear();
        norestextarea.clear();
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