package main.project.fire_brigade.Jarif.controller_class.Fire_Safety_Inspector;

import javafx.event.ActionEvent;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;
import main.project.fire_brigade.Jarif.model_class.fire_safety_inspector.InspectionStatistic;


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
    private PieChart inspectionStatisticsPieChart;
    @javafx.fxml.FXML
    private ComboBox<String> monthComboBox;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void generateButtonOnAction(ActionEvent actionEvent) {
    }
}