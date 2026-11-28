package main.project.fire_brigade.Jarif.model_class.fire_safety_inspector;
import java.io.Serializable;

import java.time.LocalDate;

public class InspectionSchedule implements Serializable {
    private String scheduleId, buildingName, inspectorName, inspectionType;
    private LocalDate inspectionDate;

    public InspectionSchedule(String scheduleId, String buildingName, String inspectorName, String inspectionType, LocalDate inspectionDate) {
        this.scheduleId = scheduleId;
        this.buildingName = buildingName;
        this.inspectorName = inspectorName;
        this.inspectionType = inspectionType;
        this.inspectionDate = inspectionDate;
    }

    public String getScheduleId() {
        return scheduleId;
    }

    public void setScheduleId(String scheduleId) {
        this.scheduleId = scheduleId;
    }

    public String getBuildingName() {
        return buildingName;
    }

    public void setBuildingName(String buildingName) {
        this.buildingName = buildingName;
    }

    public String getInspectorName() {
        return inspectorName;
    }

    public void setInspectorName(String inspectorName) {
        this.inspectorName = inspectorName;
    }

    public String getInspectionType() {
        return inspectionType;
    }

    public void setInspectionType(String inspectionType) {
        this.inspectionType = inspectionType;
    }

    public LocalDate getInspectionDate() {
        return inspectionDate;
    }

    public void setInspectionDate(LocalDate inspectionDate) {
        this.inspectionDate = inspectionDate;
    }

    @Override
    public String toString() {
        return "InspectionSchedule{" +
                "scheduleId='" + scheduleId + '\'' +
                ", buildingName='" + buildingName + '\'' +
                ", inspectorName='" + inspectorName + '\'' +
                ", inspectionType='" + inspectionType + '\'' +
                ", inspectionDate=" + inspectionDate +
                '}';
    }


    public String generateScheduleId(int count) {
        scheduleId = "SCH-" + (100 + count);
        return scheduleId;
    }

}
