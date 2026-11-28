package main.project.fire_brigade.Bushra.Model_class.FireTruckDriver;

public class SafetyBriefing {
    private String briefingID;
    private String drivingRules;
    private String truckSafety;
    private int version;

    public SafetyBriefing(String briefingID, String drivingRules, String truckSafety, int version) {
        this.briefingID = briefingID;
        this.drivingRules = drivingRules;
        this.truckSafety = truckSafety;
        this.version = version;
    }

    public String getBriefingID() {
        return briefingID;
    }

    public void setBriefingID(String briefingID) {
        this.briefingID = briefingID;
    }

    public String getDrivingRules() {
        return drivingRules;
    }

    public void setDrivingRules(String drivingRules) {
        this.drivingRules = drivingRules;
    }

    public String getTruckSafety() {
        return truckSafety;
    }

    public void setTruckSafety(String truckSafety) {
        this.truckSafety = truckSafety;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    @Override
    public String toString() {
        return "SafetyBriefing{" +
                "briefingID='" + briefingID + '\'' +
                ", drivingRules='" + drivingRules + '\'' +
                ", truckSafety='" + truckSafety + '\'' +
                ", version=" + version +
                '}';
    }
}
