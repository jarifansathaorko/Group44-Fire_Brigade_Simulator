package main.project.fire_brigade.Jarif.model_class.fire_safety_inspector;

public class SafetyViolation {
    private String violationId, buildingName, violationLocation, violationType, severityLevel, description;


    public SafetyViolation(String violationId, String buildingName, String violationLocation, String violationType, String severityLevel, String description) {
        this.violationId = violationId;
        this.buildingName = buildingName;
        this.violationLocation = violationLocation;
        this.violationType = violationType;
        this.severityLevel = severityLevel;
        this.description = description;
    }


    public String getViolationId() {
        return violationId;
    }

    public void setViolationId(String violationId) {
        this.violationId = violationId;
    }

    public String getBuildingName() {
        return buildingName;
    }

    public void setBuildingName(String buildingName) {
        this.buildingName = buildingName;
    }

    public String getViolationLocation() {
        return violationLocation;
    }

    public void setViolationLocation(String violationLocation) {
        this.violationLocation = violationLocation;
    }

    public String getViolationType() {
        return violationType;
    }

    public void setViolationType(String violationType) {
        this.violationType = violationType;
    }

    public String getSeverityLevel() {
        return severityLevel;
    }

    public void setSeverityLevel(String severityLevel) {
        this.severityLevel = severityLevel;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }


    @Override
    public String toString() {
        return "SafetyViolation{" +
                "violationId='" + violationId + '\'' +
                ", buildingName='" + buildingName + '\'' +
                ", violationLocation='" + violationLocation + '\'' +
                ", violationType='" + violationType + '\'' +
                ", severityLevel='" + severityLevel + '\'' +
                ", description='" + description + '\'' +
                '}';
    }


    public String generateViolationId(int count) {
        violationId = "VIO-" + (100 + count);
        return violationId;
    }


}
