package main.project.fire_brigade.Jarif.model_class.fire_safety_inspector;

public class FireSafetyInspector {
    private String inspectorId;
    private String assignedZone;

    public FireSafetyInspector(String inspectorId, String assignedZone) {
        this.inspectorId = inspectorId;
        this.assignedZone = assignedZone;
    }

    public String getInspectorId() {
        return inspectorId;
    }

    public void setInspectorId(String inspectorId) {
        this.inspectorId = inspectorId;
    }

    public String getAssignedZone() {
        return assignedZone;
    }

    public void setAssignedZone(String assignedZone) {
        this.assignedZone = assignedZone;
    }


    @Override
    public String toString() {
        return "FireSafetyInspector{" +
                "inspectorId='" + inspectorId + '\'' +
                ", assignedZone='" + assignedZone + '\'' +
                '}';
    }




}
