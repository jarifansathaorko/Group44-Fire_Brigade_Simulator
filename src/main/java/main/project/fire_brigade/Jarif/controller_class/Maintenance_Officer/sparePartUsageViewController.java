package main.project.fire_brigade.Jarif.controller_class.Maintenance_Officer;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import main.project.fire_brigade.HelloApplication;
import main.project.fire_brigade.Jarif.model_class.maintenance_officer.SparePartUsage;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class sparePartUsageViewController
{
    @javafx.fxml.FXML
    private ComboBox<String> areaComboBox;
    @javafx.fxml.FXML
    private TableColumn<SparePartUsage, String> partNameColumnView;
    @javafx.fxml.FXML
    private Label statusValidationMessageLabel;
    @javafx.fxml.FXML
    private TableColumn<SparePartUsage, Double> unitPriceColumnView;
    @javafx.fxml.FXML
    private TextField unitPriceTextField;
    @javafx.fxml.FXML
    private TableView<SparePartUsage> sparePartUsageTableView;
    @javafx.fxml.FXML
    private TableColumn<SparePartUsage, LocalDate> usageDateColumnView;
    @javafx.fxml.FXML
    private TableColumn<SparePartUsage, Double> totalCostColumnView;
    @javafx.fxml.FXML
    private TextField partNameTextField;
    @javafx.fxml.FXML
    private TableColumn<SparePartUsage, Integer> quantityColumnView;
    @javafx.fxml.FXML
    private Label totalCostLabel;
    @javafx.fxml.FXML
    private TableColumn<SparePartUsage, String> areaColumnView;
    @javafx.fxml.FXML
    private DatePicker usageDateDatePicker;
    @javafx.fxml.FXML
    private TextField quantityTextField;

    public static ArrayList<SparePartUsage> sparePartList = new ArrayList<SparePartUsage>();

    @javafx.fxml.FXML
    public void initialize() {
        areaComboBox.getItems().addAll(
                "Engine", "Braking System", "Water Pump", "Hydraulic System",
                "Electrical System", "Tires & Suspension"
        );
        partNameColumnView.setCellValueFactory(new PropertyValueFactory<>("partName"));
        quantityColumnView.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        unitPriceColumnView.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        areaColumnView.setCellValueFactory(new PropertyValueFactory<>("vehicleOrEquipmentArea"));
        usageDateColumnView.setCellValueFactory(new PropertyValueFactory<>("usageDate"));
        totalCostColumnView.setCellValueFactory(new PropertyValueFactory<>("totalCost"));

        for (SparePartUsage s : sparePartList){
            sparePartUsageTableView.getItems().add(s);
        }
    }

    @javafx.fxml.FXML
    public void saveUsageButtonOnAction(ActionEvent actionEvent) {
        String partName = partNameTextField.getText();
        String quantityText = quantityTextField.getText();
        String unitPriceText = unitPriceTextField.getText();
        String area = areaComboBox.getValue();
        LocalDate date = usageDateDatePicker.getValue();

        if (partName.isEmpty() || quantityText.isEmpty() || unitPriceText.isEmpty() ||
            area == null || date == null){
            statusValidationMessageLabel.setText("Please fill up all fields!");
            return;
        }

        int quantity = Integer.parseInt(quantityText);
        double unitPrice = Double.parseDouble(unitPriceText);


        SparePartUsage usage = new SparePartUsage(partName, area, quantity, unitPrice, 0.0, date);
        double total = usage.calculateTotalCost();
        sparePartList.add(usage);
        sparePartUsageTableView.getItems().add(usage);



        totalCostLabel.setText(String.valueOf(total));
        statusValidationMessageLabel.setText("Spare part usage saved successfully!");
        partNameTextField.clear();
        quantityTextField.clear();
        unitPriceTextField.clear();
        areaComboBox.setValue(null);
        usageDateDatePicker.setValue(null);

    }

    @javafx.fxml.FXML
    public void backButtonOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Jarif/Maintenance Officer/maintenanceOfficerDashboard.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setTitle("Maintenance Officer Dashboard");
        stage.setScene(scene);
        stage.show();
    }
}