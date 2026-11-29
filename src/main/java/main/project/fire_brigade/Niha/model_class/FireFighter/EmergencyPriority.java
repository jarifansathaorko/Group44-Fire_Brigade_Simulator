package main.project.fire_brigade.Niha.model_class.FireFighter;

public class EmergencyPriority {
    private String priorityId;
    private String incidentId;
    private String priorityLevel;

    public EmergencyPriority(String priorityId, String incidentId, String priorityLevel) {
        this.priorityId = priorityId;
        this.incidentId = incidentId;
        this.priorityLevel = priorityLevel;
    }

    public String getPriorityId() {
        return priorityId;
    }

    public void setPriorityId(String priorityId) {
        this.priorityId = priorityId;
    }

    public String getIncidentId() {
        return incidentId;
    }

    public void setIncidentId(String incidentId) {
        this.incidentId = incidentId;
    }

    public String getPriorityLevel() {
        return priorityLevel;
    }

    public void setPriorityLevel(String priorityLevel) {
        this.priorityLevel = priorityLevel;
    }

    @Override
    public String toString() {
        return "EmergencyPriority{" +
                "priorityId='" + priorityId + '\'' +
                ", incidentId='" + incidentId + '\'' +
                ", priorityLevel='" + priorityLevel + '\'' +
                '}';
    }
}
