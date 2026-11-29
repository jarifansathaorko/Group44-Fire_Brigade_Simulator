package main.project.fire_brigade.Bushra.controller_class.FireTruckDriver;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import main.project.fire_brigade.Bushra.Model_class.FireTruckDriver.TripRecord;

import java.io.IOException;
import java.time.LocalDate;

public class TripMileage {
    @javafx.fxml.FXML
    private TextField startingodometerreadingtextfeild;
    @javafx.fxml.FXML
    private TextField calculatetripdistancetextfield;
    @javafx.fxml.FXML
    private DatePicker tripdatedatepicker;
    @javafx.fxml.FXML
    private TextField endingodometertextfield;

    @javafx.fxml.FXML
    public void initialize() {
        calculatetripdistancetextfield.setEditable(false);
    }

    @javafx.fxml.FXML
    public void clearonaction(){
        startingodometerreadingtextfeild.clear();
        endingodometertextfield.clear();
        tripdatedatepicker.setValue(null);
        calculatetripdistancetextfield.clear();

    }

    @javafx.fxml.FXML
    public void calandsaveonaction() {
        String startText = startingodometerreadingtextfeild.getText();
        String endText = endingodometertextfield.getText();

        if (startText.isEmpty() || endText.isEmpty() || tripdatedatepicker.getValue() == null) {
            new Alert(Alert.AlertType.WARNING, "Please fill in all fields.").show();
            return;
        }

        int distance = Integer.parseInt(endText) - Integer.parseInt(startText);
        calculatetripdistancetextfield.setText(String.valueOf(distance));
        new Alert(Alert.AlertType.INFORMATION, "Trip distance: " + distance + " km").show();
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