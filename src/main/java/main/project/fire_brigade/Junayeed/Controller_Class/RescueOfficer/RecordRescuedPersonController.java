package main.project.fire_brigade.Junayeed.Controller_Class.RescueOfficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import main.project.fire_brigade.Junayeed.GenericDataStore;
import main.project.fire_brigade.Junayeed.HelloApplication;
import main.project.fire_brigade.Junayeed.Model_Class.RescuedPerson;

import java.util.ArrayList;

public class RecordRescuedPersonController {
    @javafx.fxml.FXML
    private TextField fieldOneTF;
    @javafx.fxml.FXML
    private Label fieldTwoLabel;
    @javafx.fxml.FXML
    private Label fieldThreeLabel;
    @javafx.fxml.FXML
    private TextArea resultTA;
    @javafx.fxml.FXML
    private Button actionButton;
    @javafx.fxml.FXML
    private Label fieldOneLabel;
    @javafx.fxml.FXML
    private TextField fieldTwoTF;
    @javafx.fxml.FXML
    private Label descriptionLabel;
    @javafx.fxml.FXML
    private Label headingLabel;
    @javafx.fxml.FXML
    private TableColumn<RescuedPerson, String> conditionTC;
    @javafx.fxml.FXML
    private TableColumn<RescuedPerson, String> ageTC;
    @javafx.fxml.FXML
    private TableView<RescuedPerson> rescuedPersonTV;
    @javafx.fxml.FXML
    private TableColumn<RescuedPerson, String> personMissionIdTC;
    @javafx.fxml.FXML
    private TableColumn<RescuedPerson, String> personNameTC;
    @javafx.fxml.FXML
    private ComboBox<String> filterConditionCB;
    @javafx.fxml.FXML
    private ComboBox<String> conditionCB;
    @javafx.fxml.FXML
    private Button filterButton;

    ArrayList<RescuedPerson> personList;
    GenericDataStore<RescuedPerson> personStore;

    @javafx.fxml.FXML
    public void initialize() {
        personStore = new GenericDataStore<RescuedPerson>("RescuedPerson.bin");
        personList = new ArrayList<RescuedPerson>();
        personList.add(new RescuedPerson("Tanvir Ahmed", "34", "Safe", "RM-101"));
        personList.add(new RescuedPerson("Sadia Islam", "28", "Injured", "RM-101"));
        personList.add(new RescuedPerson("Rafiqul Alam", "52", "Critical", "RM-102"));

        conditionCB.getItems().addAll("Safe", "Injured", "Critical");
        filterConditionCB.getItems().addAll("All", "Safe", "Injured", "Critical", "Urgent Care Only");
        filterConditionCB.setValue("All");

        personNameTC.setCellValueFactory(new PropertyValueFactory<RescuedPerson, String>("name"));
        ageTC.setCellValueFactory(new PropertyValueFactory<RescuedPerson, String>("age"));
        conditionTC.setCellValueFactory(new PropertyValueFactory<RescuedPerson, String>("condition"));
        personMissionIdTC.setCellValueFactory(new PropertyValueFactory<RescuedPerson, String>("missionId"));

        personList.addAll(personStore.loadAll());
        rescuedPersonTV.getItems().addAll(personList);
    }
    @javafx.fxml.FXML
    public void backButtonOnAction(ActionEvent actionEvent) {
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("RescueOfficer/rescueOfficerDashboard.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage)((Node)(actionEvent.getSource())).getScene().getWindow();
            stage.setTitle("Fire Brigade Simulator");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            //
        }
    }

    @javafx.fxml.FXML
    public void actionButtonOnAction(ActionEvent actionEvent) {
        if(fieldOneTF.getText().isEmpty() || fieldTwoTF.getText().isEmpty() || conditionCB.getValue() == null){
            Alert errorAlert = new Alert(Alert.AlertType.ERROR);
            errorAlert.setContentText("Fill up all fields properly");
            errorAlert.show();
            return;
        }
        for(int i = 0; i < fieldOneTF.getText().length(); i++){
            if(fieldOneTF.getText().charAt(i) >= '0' && fieldOneTF.getText().charAt(i) <= '9'){
                Alert errorAlert = new Alert(Alert.AlertType.ERROR);
                errorAlert.setContentText("Name cannot contain digits");
                errorAlert.show();
                return;
            }
        }
        try {
            int ageVal = Integer.parseInt(fieldTwoTF.getText());
            if(ageVal <= 0){
                Alert errorAlert = new Alert(Alert.AlertType.ERROR);
                errorAlert.setContentText("Age must be a positive number");
                errorAlert.show();
                return;
            }
        } catch (NumberFormatException e) {
            Alert errorAlert = new Alert(Alert.AlertType.ERROR);
            errorAlert.setContentText("Age must be a valid number");
            errorAlert.show();
            return;
        }

        RescuedPerson rp = new RescuedPerson(
                fieldOneTF.getText(),
                fieldTwoTF.getText(),
                conditionCB.getValue(),
                "RM-101"
        );
        personList.add(rp);
        rescuedPersonTV.getItems().add(rp);
        personStore.saveItem(rp);

        resultTA.setText("Rescued Person Recorded (Urgent Care: " + rp.needsUrgentCare() + "): " + rp.toString());
        fieldOneTF.clear();
        fieldTwoTF.clear();

        Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
        successAlert.setContentText("Rescued Person Added");
        successAlert.show();
    }

    @javafx.fxml.FXML
    public void filterButtonOnAction(ActionEvent actionEvent) {
        String selected = filterConditionCB.getValue();
        if(selected == null){
            return;
        }
        rescuedPersonTV.getItems().clear();
        String str = "";
        ArrayList<RescuedPerson> all = new ArrayList<RescuedPerson>(personList);
        all.addAll(personStore.loadAll());
        for(RescuedPerson rp : all){
            boolean match = false;
            if(selected.equals("All")){
                match = true;
            } else if(selected.equals("Urgent Care Only")){
                match = rp.needsUrgentCare();
            } else if(rp.getCondition().equalsIgnoreCase(selected)){
                match = true;
            }
            if(match){
                rescuedPersonTV.getItems().add(rp);
                str += rp.toString();
            }
        }
        resultTA.setText("Filtered (" + selected + "): " + str);
    }
}
