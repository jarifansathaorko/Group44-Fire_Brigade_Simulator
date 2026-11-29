package main.project.fire_brigade.Bushra.Model_class.EmergencyCaller;

public class IncidentReport {
    private String reportID;
    private String address;
    private String fireType;
    private String fireSize;
    private String severity;
    private String status;

    public IncidentReport(String reportID, String address, String fireType, String fireSize, String severity, String status) {
        this.reportID = reportID;
        this.address = address;
        this.fireType = fireType;
        this.fireSize = fireSize;
        this.severity = severity;
        this.status = status;
    }

    public String getReportID() {
        return reportID;
    }

    public void setReportID(String reportID) {
        this.reportID = reportID;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getFireType() {
        return fireType;
    }

    public void setFireType(String fireType) {
        this.fireType = fireType;
    }

    public String getFireSize() {
        return fireSize;
    }

    public void setFireSize(String fireSize) {
        this.fireSize = fireSize;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "IncidentReport{" +
                "reportID='" + reportID + '\'' +
                ", address='" + address + '\'' +
                ", fireType='" + fireType + '\'' +
                ", fireSize='" + fireSize + '\'' +
                ", severity='" + severity + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
