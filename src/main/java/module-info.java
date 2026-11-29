module main.project.fire_brigade {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    opens main.project.fire_brigade to javafx.fxml;
    opens main.project.fire_brigade.Bushra.controller_class.EmergencyCaller to javafx.fxml;
    opens main.project.fire_brigade.Bushra.Model_class.EmergencyCaller to javafx.base;
    opens main.project.fire_brigade.Bushra.controller_class.FireTruckDriver to javafx.fxml, javafx.base;
    opens main.project.fire_brigade.Bushra.Model_class.FireTruckDriver to javafx.base;

    exports main.project.fire_brigade;
    exports main.project.fire_brigade.Bushra;
    exports main.project.fire_brigade.Junayeed;
}