package main.project.fire_brigade.Jarif.controller_class.Fire_Safety_Inspector;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import main.project.fire_brigade.HelloApplication;

import main.project.fire_brigade.Jarif.model_class.fire_safety_inspector.InspectionStatistic;

import java.io.IOException;


public class inspectionStatisticsViewController
{
    @javafx.fxml.FXML
    private TableColumn<InspectionStatistic, Integer> violationCountColumnView;
    @javafx.fxml.FXML
    private TextField yearTextField;
    @javafx.fxml.FXML
    private TableColumn<InspectionStatistic, Integer> passedInspectionsColumnView;
    @javafx.fxml.FXML
    private TableColumn<InspectionStatistic, Integer> totalInspectionsColumnView;
    @javafx.fxml.FXML
    private Label totalInspectionsLabel;
    @javafx.fxml.FXML
    private TableView<InspectionStatistic> generateInspectionStatisticsTableView;
    @javafx.fxml.FXML
    private TableColumn<InspectionStatistic, String> categoryColumnView;
    @javafx.fxml.FXML
    private Label passedInspectionsLabel;
    @javafx.fxml.FXML
    private Label violationCountLabel;
    @javafx.fxml.FXML
    private ComboBox<String> monthComboBox;


    @javafx.fxml.FXML
    private TextArea inspectionStatisticsTextArea;

    @javafx.fxml.FXML
    public void initialize() {
        monthComboBox.getItems().addAll(
                "January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"
        );

        categoryColumnView.setCellValueFactory(new PropertyValueFactory<>("category"));
        totalInspectionsColumnView.setCellValueFactory(new PropertyValueFactory<>("totalInspections"));
        passedInspectionsColumnView.setCellValueFactory(new PropertyValueFactory<>("passedInspections"));
        violationCountColumnView.setCellValueFactory(new PropertyValueFactory<>("violationCount"));
    }

    @javafx.fxml.FXML
    public void generateButtonOnAction(ActionEvent actionEvent) {
        String month = monthComboBox.getValue();
        String yearText = yearTextField.getText();

        if (month == null || yearText.isEmpty()) {
            inspectionStatisticsTextArea.setText("Please select month and enter year!");
            return;
        }



        int violations = safetyViolationViewController.violationList.size();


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