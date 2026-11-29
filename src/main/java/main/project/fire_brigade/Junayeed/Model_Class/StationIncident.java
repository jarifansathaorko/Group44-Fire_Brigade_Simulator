package main.project.fire_brigade.Junayeed.Model_Class;

import java.io.Serializable;

public class StationIncident implements Serializable {
    private String incidentId;
    private String location;
    private String details;
    private String incidentType;
    private String assignedTruck;

    public StationIncident(String incidentId, String location, String details, String incidentType, String assignedTruck) {
        this.incidentId = incidentId;
        this.location = location;
        this.details = details;
        this.incidentType = incidentType;
        this.assignedTruck = assignedTruck;
    }

    public String getIncidentId() {
        return incidentId;
    }

    public void setIncidentId(String incidentId) {
        this.incidentId = incidentId;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public String getIncidentType() {
        return incidentType;
    }

    public void setIncidentType(String incidentType) {
        this.incidentType = incidentType;
    }

    public String getAssignedTruck() {
        return assignedTruck;
    }

    public void setAssignedTruck(String assignedTruck) {
        this.assignedTruck = assignedTruck;
    }

    @Override
    public String toString() {
        return "StationIncident{" +
                "incidentId='" + incidentId + '\'' +
                ", location='" + location + '\'' +
                ", details='" + details + '\'' +
                ", incidentType='" + incidentType + '\'' +
                ", assignedTruck='" + assignedTruck + '\'' +
                '}';
    }

    public StationIncident() {
    }

    public boolean isActive() {

        return details != null && details.equalsIgnoreCase("Active");
    }

}
