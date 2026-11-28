package main.project.fire_brigade.Bushra.controller_class.FireTruckDriver;

import javafx.event.ActionEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import main.project.fire_brigade.Bushra.controller_class.EmergencyCaller.IncidentLocation;

public class AssignedIncidents
{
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
    private TableColumn <AssignedIncidents,String>TruckIDtableview;
    @javafx.fxml.FXML
    private TableColumn <AssignedIncidents,String>IncidentIDtableview;
    @javafx.fxml.FXML
    private TableView <String>assignedincidentstableview;
    @javafx.fxml.FXML
    private TableColumn <AssignedIncidents,String>Statustableview;
    @javafx.fxml.FXML
    private TableColumn <AssignedIncidents,String>Locationtableview;
    @javafx.fxml.FXML
    private TableColumn <AssignedIncidents,String>Typetableview;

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
    }

    @javafx.fxml.FXML
    public void confirmassignmentonaction(ActionEvent actionEvent) {
    }
}