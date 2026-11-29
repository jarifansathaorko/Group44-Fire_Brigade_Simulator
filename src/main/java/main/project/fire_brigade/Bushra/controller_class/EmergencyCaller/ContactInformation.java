package main.project.fire_brigade.Bushra.controller_class.EmergencyCaller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import main.project.fire_brigade.HelloApplication;

import java.io.IOException;

public class ContactInformation
{
    @javafx.fxml.FXML
    private TextField callernametextfield;
    @javafx.fxml.FXML
    private TextField  emailtextfield;
    @javafx.fxml.FXML
    private TextField mobilenumtextfield;
    @javafx.fxml.FXML
    private TextArea informationtextarea;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void clearonaction() {
        callernametextfield.clear();
        mobilenumtextfield.clear();
        emailtextfield.clear();
        informationtextarea.clear();
    }

    @javafx.fxml.FXML
    public void submitbuttononaction() {
        String name = callernametextfield.getText();
        String mobile = mobilenumtextfield.getText();
        String email = emailtextfield.getText();
        String info = informationtextarea.getText();

        if (name.isEmpty() || mobile.isEmpty() || email.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please fill in all required fields.").show();
            return;
        }

        new Alert(Alert.AlertType.INFORMATION, "Submitted for: " + name).show();
        clearonaction();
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