package main.project.fire_brigade.Jarif.model_class.fire_safety_inspector;

import java.time.LocalDate;

public class ComplianceNotice {
    private String buildingName, noticeRef, noticeType, noticeDetails;
    private LocalDate noticeDate;

    public ComplianceNotice(String buildingName, String noticeRef, String noticeType, String noticeDetails, LocalDate noticeDate) {
        this.buildingName = buildingName;
        this.noticeRef = noticeRef;
        this.noticeType = noticeType;
        this.noticeDetails = noticeDetails;
        this.noticeDate = noticeDate;
    }

    public String getBuildingName() {
        return buildingName;
    }

    public void setBuildingName(String buildingName) {
        this.buildingName = buildingName;
    }

    public String getNoticeRef() {
        return noticeRef;
    }

    public void setNoticeRef(String noticeRef) {
        this.noticeRef = noticeRef;
    }

    public String getNoticeType() {
        return noticeType;
    }

    public void setNoticeType(String noticeType) {
        this.noticeType = noticeType;
    }

    public String getNoticeDetails() {
        return noticeDetails;
    }

    public void setNoticeDetails(String noticeDetails) {
        this.noticeDetails = noticeDetails;
    }

    public LocalDate getNoticeDate() {
        return noticeDate;
    }

    public void setNoticeDate(LocalDate noticeDate) {
        this.noticeDate = noticeDate;
    }


    @Override
    public String toString() {
        return "ComplianceNotice{" +
                "buildingName='" + buildingName + '\'' +
                ", noticeRef='" + noticeRef + '\'' +
                ", noticeType='" + noticeType + '\'' +
                ", noticeDetails='" + noticeDetails + '\'' +
                ", noticeDate=" + noticeDate +
                '}';
    }

    public String formatNotice() {
        return "Notice Ref: " + noticeRef + "\n"
                + "Building: " + buildingName + "\n"
                + "Type: " + noticeType + "\n"
                + "Date: " + noticeDate + "\n"
                + "Details: " + noticeDetails + "\n";
    }


}
