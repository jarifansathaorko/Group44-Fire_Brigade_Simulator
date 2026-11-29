package main.project.fire_brigade.Niha.model_class.FireFighter;

import java.time.LocalDateTime;

public class Incident {
    private String incidentId;
    private String location;
    private String incidentType;
    private String status;
    private LocalDateTime reportedTime;
    private LocalDateTime closingTime;

    public Incident(String incidentId, String location, String incidentType, String status, LocalDateTime reportedTime, LocalDateTime closingTime) {
        this.incidentId = incidentId;
        this.location = location;
        this.incidentType = incidentType;
        this.status = status;
        this.reportedTime = reportedTime;
        this.closingTime = closingTime;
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

    public String getIncidentType() {
        return incidentType;
    }

    public void setIncidentType(String incidentType) {
        this.incidentType = incidentType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getReportedTime() {
        return reportedTime;
    }

    public void setReportedTime(LocalDateTime reportedTime) {
        this.reportedTime = reportedTime;
    }

    public LocalDateTime getClosingTime() {
        return closingTime;
    }

    public void setClosingTime(LocalDateTime closingTime) {
        this.closingTime = closingTime;
    }

    @Override
    public String toString() {
        return "Incident{" +
                "incidentId='" + incidentId + '\'' +
                ", location='" + location + '\'' +
                ", incidentType='" + incidentType + '\'' +
                ", status='" + status + '\'' +
                ", reportedTime=" + reportedTime +
                ", closingTime=" + closingTime +
                '}';
    }
}
