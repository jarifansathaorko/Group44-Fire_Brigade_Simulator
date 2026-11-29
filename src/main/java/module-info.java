module main.project.fire_brigade {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    requires javafx.graphics;

    requires jdk.httpserver;


    opens main.project.fire_brigade to javafx.fxml;
    opens main.project.fire_brigade.Jarif.controller_class.Fire_Safety_Inspector to javafx.fxml;
    opens main.project.fire_brigade.Jarif.model_class.fire_safety_inspector to javafx.base;
    opens main.project.fire_brigade.Jarif.controller_class.Maintenance_Officer to javafx.fxml;
    opens main.project.fire_brigade.Jarif.model_class.maintenance_officer to javafx.base;

    opens main.project.fire_brigade.Bushra.controller_class.EmergencyCaller to javafx.fxml;
    opens main.project.fire_brigade.Bushra.Model_class.EmergencyCaller to javafx.base;
    opens main.project.fire_brigade.Bushra.controller_class.FireTruckDriver to javafx.fxml, javafx.base;
    opens main.project.fire_brigade.Bushra.Model_class.FireTruckDriver to javafx.base;

    exports main.project.fire_brigade;
    exports main.project.fire_brigade.Bushra;
    exports main.project.fire_brigade.Junayeed;
}