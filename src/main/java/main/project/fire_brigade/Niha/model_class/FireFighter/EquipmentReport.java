package main.project.fire_brigade.Niha.model_class.FireFighter;

import java.time.LocalDateTime;

public class EquipmentReport {
    private String reportId;
    private String equipmentId;
    private LocalDateTime reportDate;
    private String reportStatus;

    public EquipmentReport(String reportId, String equipmentId, LocalDateTime reportDate, String reportStatus) {
        this.reportId = reportId;
        this.equipmentId = equipmentId;
        this.reportDate = reportDate;
        this.reportStatus = reportStatus;
    }

    public String getReportId() {
        return reportId;
    }

    public void setReportId(String reportId) {
        this.reportId = reportId;
    }

    public String getEquipmentId() {
        return equipmentId;
    }

    public void setEquipmentId(String equipmentId) {
        this.equipmentId = equipmentId;
    }

    public LocalDateTime getReportDate() {
        return reportDate;
    }

    public void setReportDate(LocalDateTime reportDate) {
        this.reportDate = reportDate;
    }

    public String getReportStatus() {
        return reportStatus;
    }

    public void setReportStatus(String reportStatus) {
        this.reportStatus = reportStatus;
    }

    @Override
    public String toString() {
        return "EquipmentReport{" +
                "reportId='" + reportId + '\'' +
                ", equipmentId='" + equipmentId + '\'' +
                ", reportDate=" + reportDate +
                ", reportStatus='" + reportStatus + '\'' +
                '}';
    }
}
