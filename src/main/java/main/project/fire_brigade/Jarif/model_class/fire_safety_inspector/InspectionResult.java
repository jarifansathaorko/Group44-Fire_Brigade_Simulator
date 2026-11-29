package main.project.fire_brigade.Jarif.model_class.fire_safety_inspector;

import java.time.LocalDate;

public class InspectionResult {
    private String inspectionRef, buildingName, resultOutcome, inspectionNotes;
    private LocalDate inspectionDate;

    public InspectionResult(String inspectionRef, String buildingName, String resultOutcome, String inspectionNotes, LocalDate inspectionDate) {
        this.inspectionRef = inspectionRef;
        this.buildingName = buildingName;
        this.resultOutcome = resultOutcome;
        this.inspectionNotes = inspectionNotes;
        this.inspectionDate = inspectionDate;
    }

    public String getInspectionRef() {
        return inspectionRef;
    }

    public void setInspectionRef(String inspectionRef) {
        this.inspectionRef = inspectionRef;
    }

    public String getBuildingName() {
        return buildingName;
    }

    public void setBuildingName(String buildingName) {
        this.buildingName = buildingName;
    }

    public String getResultOutcome() {
        return resultOutcome;
    }

    public void setResultOutcome(String resultOutcome) {
        this.resultOutcome = resultOutcome;
    }

    public String getInspectionNotes() {
        return inspectionNotes;
    }

    public void setInspectionNotes(String inspectionNotes) {
        this.inspectionNotes = inspectionNotes;
    }

    public LocalDate getInspectionDate() {
        return inspectionDate;
    }

    public void setInspectionDate(LocalDate inspectionDate) {
        this.inspectionDate = inspectionDate;
    }

    @Override
    public String toString() {
        return "InspectionResult{" +
                "inspectionRef='" + inspectionRef + '\'' +
                ", buildingName='" + buildingName + '\'' +
                ", resultOutcome='" + resultOutcome + '\'' +
                ", inspectionNotes='" + inspectionNotes + '\'' +
                ", inspectionDate=" + inspectionDate +
                '}';
    }




}
