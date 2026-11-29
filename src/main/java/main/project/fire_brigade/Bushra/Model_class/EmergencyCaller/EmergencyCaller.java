package main.project.fire_brigade.Bushra.Model_class.EmergencyCaller;

public class EmergencyCaller {
    private String callerID;
    private String currentIncidentID;


    public EmergencyCaller(String callerID, String currentIncidentID) {
        this.callerID = callerID;
        this.currentIncidentID = currentIncidentID;
    }

    public String getCallerID() {
        return callerID;
    }

    public void setCallerID(String callerID) {
        this.callerID = callerID;
    }

    public String getCurrentIncidentID() {
        return currentIncidentID;
    }

    public void setCurrentIncidentID(String currentIncidentID) {
        this.currentIncidentID = currentIncidentID;
    }

    @Override
    public String toString() {
        return "EmergencyCaller{" +
                "callerID='" + callerID + '\'' +
                ", currentIncidentID='" + currentIncidentID + '\'' +
                '}';
    }
}
