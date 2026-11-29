package main.project.fire_brigade.Bushra.controller_class.FireTruckDriver;

import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;

public class HandoverNote
{
    @javafx.fxml.FXML
    private TextArea currentincidenttruckstatustextarea;
    @javafx.fxml.FXML
    private TextArea importantinformationnextdrivertextarea;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void clearonaction() {
        currentincidenttruckstatustextarea.clear();
        importantinformationnextdrivertextarea.clear();
    }

    @javafx.fxml.FXML
    public void savenoteonaction() {
        String status = currentincidenttruckstatustextarea.getText();
        String info = importantinformationnextdrivertextarea.getText();

        if (status.isEmpty() || info.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please fill in all fields.").show();
            return;
        }

        new Alert(Alert.AlertType.INFORMATION, "Handover note saved!").show();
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