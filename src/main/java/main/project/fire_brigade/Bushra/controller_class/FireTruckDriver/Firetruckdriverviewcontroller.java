package main.project.fire_brigade.Bushra.controller_class.FireTruckDriver;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.scene.Scene;

import java.io.IOException;
import java.util.Optional;

public class Firetruckdriverviewcontroller
{
    @javafx.fxml.FXML
    private AnchorPane FireTruckDrivertextfield;

    @javafx.fxml.FXML
    public void initialize() {
    }

    private void loadPage(String fxmlFile) {
        try {
            Parent root = FXMLLoader.load(
                    getClass().getResource("/main/project/fire_brigade/Bushra/Firetruckdriver/" + fxmlFile)
            );
            Stage stage = (Stage) FireTruckDrivertextfield.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, "Unable to load " + fxmlFile + ": " + e.getMessage()).show();
        }
    }

    @javafx.fxml.FXML
    public void safetybridfingonaction(ActionEvent actionEvent) {
        loadPage("SafetyBriefing.fxml");
    }

    @javafx.fxml.FXML
    public void recordtripmilleageonaction(ActionEvent actionEvent) {
        loadPage("TripMileage.fxml");
    }

    @Deprecated
    public void reportroadobstaclesonaction(ActionEvent actionEvent) {
        new Alert(Alert.AlertType.INFORMATION, "Road obstacle reporting is available from the incident route view.").show();
    }

    @javafx.fxml.FXML
    public void logoutonaction(ActionEvent actionEvent) {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to log out?");
        Optional<ButtonType> result = confirm.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            FireTruckDrivertextfield.getChildren().clear();
            if (FireTruckDrivertextfield.getScene() != null
                    && FireTruckDrivertextfield.getScene().getWindow() instanceof Stage stage) {
                stage.close();
            }
        }
    }

    @javafx.fxml.FXML
    public void recordfuelrefilonaction() {
        loadPage("FuelRefill.fxml");
    }

    @javafx.fxml.FXML
    public void checktruckonaction() {
        loadPage("TruckReadiness.fxml");
    }

    @javafx.fxml.FXML
    public void assignedincidentsonaction() {
        loadPage("AssignedIncidents.fxml");
    }

    @javafx.fxml.FXML
    public void writehandovernoteonaction() {
        loadPage("HandoverNote.fxml");
    }

}