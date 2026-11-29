package main.project.fire_brigade.Jarif.controller_class.Fire_Safety_Inspector;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import main.project.fire_brigade.HelloApplication;
import main.project.fire_brigade.Jarif.model_class.fire_safety_inspector.Building;
import main.project.fire_brigade.Jarif.model_class.fire_safety_inspector.InspectionSchedule;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;


public class inspectionScheduleViewController
{
    @javafx.fxml.FXML
    private TableColumn<InspectionSchedule, String> inspectorNameColumnView;
    @javafx.fxml.FXML
    private TextField inspectorNameTextField;
    @javafx.fxml.FXML
    private DatePicker inspectionDateDatePicker;
    @javafx.fxml.FXML
    private Label statusValidationMessageLabel;
    @javafx.fxml.FXML
    private TableColumn<InspectionSchedule, LocalDate> inspectionDateColumnView;
    @javafx.fxml.FXML
    private TableColumn<InspectionSchedule, String> buildingNameColumnView;
    @javafx.fxml.FXML
    private TableColumn<InspectionSchedule, String> scheduleIdColumnView;
    @javafx.fxml.FXML
    private TableView<InspectionSchedule> scheduleFireSafetyInspectionTableView;
    @javafx.fxml.FXML
    private TableColumn<InspectionSchedule, String> typeColumnView;
    @javafx.fxml.FXML
    private ComboBox<String> typeComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> buildingNameComboBox;

    public static ArrayList<InspectionSchedule> scheduleList = new ArrayList<InspectionSchedule>();

    @javafx.fxml.FXML
    public void initialize() {
        typeComboBox.getItems().addAll("Routine", "Emergency", "Follow-Up", "Annual");
        for (Building b : registerBuildingProfileViewController.buildingList) {
            buildingNameComboBox.getItems().add(b.getBuildingName());
        }
        scheduleIdColumnView.setCellValueFactory(new PropertyValueFactory<>("scheduleId"));
        buildingNameColumnView.setCellValueFactory(new PropertyValueFactory<>("buildingName"));
        inspectorNameColumnView.setCellValueFactory(new PropertyValueFactory<>("inspectorName"));
        inspectionDateColumnView.setCellValueFactory(new PropertyValueFactory<>("inspectionDate"));
        typeColumnView.setCellValueFactory(new PropertyValueFactory<>("inspectionType"));


        for (InspectionSchedule s : scheduleList) {
            scheduleFireSafetyInspectionTableView.getItems().add(s);
        }

    }

    @javafx.fxml.FXML
    public void scheduleButtonOnAction(ActionEvent actionEvent) {
        String buildingName = buildingNameComboBox.getValue();
        String inspectorName = inspectorNameTextField.getText();
        LocalDate date = inspectionDateDatePicker.getValue();
        String type = typeComboBox.getValue();

        if (buildingName == null || inspectorName.isEmpty() || date == null || type == null) {
            statusValidationMessageLabel.setText("Please fill up all fields!");
            return;
        }


        InspectionSchedule s1 = new InspectionSchedule("", buildingName, inspectorName, type, date);
        String generatedId = s1.generateScheduleId(scheduleList.size() + 1);

        scheduleList.add(s1);
        scheduleFireSafetyInspectionTableView.getItems().add(s1);



        statusValidationMessageLabel.setText("Inspection Scheduled! ID: " + generatedId);
        buildingNameComboBox.setValue(null);
        inspectorNameTextField.clear();
        inspectionDateDatePicker.setValue(null);
        typeComboBox.setValue(null);

    }

    @javafx.fxml.FXML
    public void backButtonOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Jarif/Fire Safety Inspector/fireSafetyInspectorDashboard.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setTitle("Fire Safety Inspector Dashboard");
        stage.setScene(scene);
        stage.show();
    }
}