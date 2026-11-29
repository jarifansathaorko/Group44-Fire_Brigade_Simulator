package main.project.fire_brigade.Jarif.model_class.fire_safety_inspector;

import java.time.LocalDate;

public class FollowUpVisit {
    private String buildingName, inspectionArea, followUpResult, followUpNotes;
    private LocalDate followUpDate;

    public FollowUpVisit(String buildingName, String inspectionArea, String followUpResult, String followUpNotes, LocalDate followUpDate) {
        this.buildingName = buildingName;
        this.inspectionArea = inspectionArea;
        this.followUpResult = followUpResult;
        this.followUpNotes = followUpNotes;
        this.followUpDate = followUpDate;
    }

    public String getBuildingName() {
        return buildingName;
    }

    public void setBuildingName(String buildingName) {
        this.buildingName = buildingName;
    }

    public String getInspectionArea() {
        return inspectionArea;
    }

    public void setInspectionArea(String inspectionArea) {
        this.inspectionArea = inspectionArea;
    }

    public String getFollowUpResult() {
        return followUpResult;
    }

    public void setFollowUpResult(String followUpResult) {
        this.followUpResult = followUpResult;
    }

    public String getFollowUpNotes() {
        return followUpNotes;
    }

    public void setFollowUpNotes(String followUpNotes) {
        this.followUpNotes = followUpNotes;
    }

    public LocalDate getFollowUpDate() {
        return followUpDate;
    }

    public void setFollowUpDate(LocalDate followUpDate) {
        this.followUpDate = followUpDate;
    }


    @Override
    public String toString() {
        return "FollowUpVisit{" +
                "buildingName='" + buildingName + '\'' +
                ", inspectionArea='" + inspectionArea + '\'' +
                ", followUpResult='" + followUpResult + '\'' +
                ", followUpNotes='" + followUpNotes + '\'' +
                ", followUpDate=" + followUpDate +
                '}';
    }





}
