package main.project.fire_brigade.Bushra.controller_class.FireTruckDriver;

import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class AssignedIncidents {
    public static class AssignedIncidentRecord {
        private final String incidentID;
        private final String type;
        private final String truckID;
        private final String location;
        private final String status;

        public AssignedIncidentRecord(String incidentID, String type, String truckID, String location, String status) {
            this.incidentID = incidentID;
            this.type = type;
            this.truckID = truckID;
            this.location = location;
            this.status = status;
        }

        public String getIncidentID() {
            return incidentID;
        }

        public String getType() {
            return type;
        }

        public String getTruckID() {
            return truckID;
        }

        public String getLocation() {
            return location;
        }

        public String getStatus() {
            return status;
        }
    }

    @javafx.fxml.FXML
    private TextField firetruckidtextid;
    @javafx.fxml.FXML
    private TextField incidenttypetextfield;
    @javafx.fxml.FXML
    private TextField informationtextfield;
    @javafx.fxml.FXML
    private TextField verificationstatustextfield;
    @javafx.fxml.FXML
    private TextArea incidentlocationtextarea;
    @javafx.fxml.FXML
    private TextField incidentidtextfield;
    @javafx.fxml.FXML
    private TextField emergencydetailstextfield;
    @javafx.fxml.FXML
    private TableColumn<AssignedIncidentRecord, String> TruckIDtableview;
    @javafx.fxml.FXML
    private TableColumn<AssignedIncidentRecord, String> IncidentIDtableview;
    @javafx.fxml.FXML
    private TableView<AssignedIncidentRecord> assignedincidentstableview;
    @javafx.fxml.FXML
    private TableColumn<AssignedIncidentRecord, String> Statustableview;
    @javafx.fxml.FXML
    private TableColumn<AssignedIncidentRecord, String> Locationtableview;
    @javafx.fxml.FXML
    private TableColumn<AssignedIncidentRecord, String> Typetableview;

    @javafx.fxml.FXML
    public void initialize() {
        IncidentIDtableview.setCellValueFactory(new PropertyValueFactory<>("incidentID"));
        Typetableview.setCellValueFactory(new PropertyValueFactory<>("type"));
        TruckIDtableview.setCellValueFactory(new PropertyValueFactory<>("truckID"));
        Locationtableview.setCellValueFactory(new PropertyValueFactory<>("location"));
        Statustableview.setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    @javafx.fxml.FXML
    public void clearonaction(ActionEvent actionEvent) {
        incidentidtextfield.clear();
        incidenttypetextfield.clear();
        firetruckidtextid.clear();
        emergencydetailstextfield.clear();
        incidentlocationtextarea.clear();
        informationtextfield.clear();
        verificationstatustextfield.clear();
    }

    @javafx.fxml.FXML
    public void confirmassignmentonaction(ActionEvent actionEvent) {
        String id = incidentidtextfield.getText();
        String type = incidenttypetextfield.getText();
        String truckId = firetruckidtextid.getText();
        String details = emergencydetailstextfield.getText();
        String location = incidentlocationtextarea.getText();
        String info = informationtextfield.getText();
        String status = verificationstatustextfield.getText();

        if (id.isEmpty() || type.isEmpty() || truckId.isEmpty() || details.isEmpty()
                || location.isEmpty() || info.isEmpty() || status.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please fill in all fields.").show();
            return;
        }

        assignedincidentstableview.getItems().add(
                new AssignedIncidentRecord(id, type, truckId, location, status)
        );
        new Alert(Alert.AlertType.INFORMATION, "Assignment confirmed!").show();
        clearonaction(actionEvent);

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