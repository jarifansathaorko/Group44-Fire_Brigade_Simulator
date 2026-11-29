package main.project.fire_brigade.Niha.model_class.ControllRoomOperator;

import java.time.LocalDateTime;

public class EmergencyReport {
    private String reportId;
    private String incidentId;
    private LocalDateTime generatedDate;
    private String summary;

    public EmergencyReport(String reportId, String incidentId, LocalDateTime generatedDate, String summary) {
        this.reportId = reportId;
        this.incidentId = incidentId;
        this.generatedDate = generatedDate;
        this.summary = summary;
    }

    public String getReportId() {
        return reportId;
    }

    public void setReportId(String reportId) {
        this.reportId = reportId;
    }

    public String getIncidentId() {
        return incidentId;
    }

    public void setIncidentId(String incidentId) {
        this.incidentId = incidentId;
    }

    public LocalDateTime getGeneratedDate() {
        return generatedDate;
    }

    public void setGeneratedDate(LocalDateTime generatedDate) {
        this.generatedDate = generatedDate;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    @Override
    public String toString() {
        return "EmergencyReport{" +
                "reportId='" + reportId + '\'' +
                ", incidentId='" + incidentId + '\'' +
                ", generatedDate=" + generatedDate +
                ", summary='" + summary + '\'' +
                '}';
    }
}
