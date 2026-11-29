package main.project.fire_brigade.Bushra.controller_class.FireTruckDriver;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public class SafetyBriefing {
    @javafx.fxml.FXML
    private TextArea emergencydrivingtextarea;
    @javafx.fxml.FXML
    private TextArea firetruckoperationsafetytextarea;
    @javafx.fxml.FXML
    private TextArea roadtrafficsafetytextarea;

    @javafx.fxml.FXML
    public void initialize() {
        main.project.fire_brigade.Bushra.Model_class.FireTruckDriver.SafetyBriefing briefing =
                new main.project.fire_brigade.Bushra.Model_class.FireTruckDriver.SafetyBriefing(
                        "SB-01",
                        "1. Keep seatbelts fastened for all crew members before moving.\n"
                                + "2. Use sirens and emergency lights only when responding to active dispatches.\n"
                                + "3. Maintain safe braking distance due to heavy water tank load.",
                        "1. Engage wheel chocks and parking brake before operating pumps or ladders.\n"
                                + "2. Verify water pressure limits and hose couplings before charging lines.\n"
                                + "3. Wear full PPE and maintain radio contact with Incident Command.",
                        1
                );

        emergencydrivingtextarea.setText(briefing.getDrivingRules());
        roadtrafficsafetytextarea.setText(
                "1. Slow down at all intersections and confirm cross-traffic has yielded.\n"
                        + "2. Watch for low bridges, narrow lanes, and overhead power lines.\n"
                        + "3. Report road blockages or hazards immediately to Dispatch."
        );
        firetruckoperationsafetytextarea.setText(briefing.getTruckSafety());

        emergencydrivingtextarea.setEditable(false);
        roadtrafficsafetytextarea.setEditable(false);
        firetruckoperationsafetytextarea.setEditable(false);
        emergencydrivingtextarea.setWrapText(true);
        roadtrafficsafetytextarea.setWrapText(true);
        firetruckoperationsafetytextarea.setWrapText(true);
    }

    @javafx.fxml.FXML
    public void backtodashboardonaction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                main.project.fire_brigade.HelloApplication.class.getResource("Bushra/Firetruckdriver/FireTruckDriver.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }
}