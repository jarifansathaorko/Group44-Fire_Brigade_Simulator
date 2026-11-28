package main.project.fire_brigade.Jarif.model_class.fire_safety_inspector;

import java.time.LocalDate;

public class SafetyChecklist {
    private String buildingName, safetyStatus, additionalNotes;
    private LocalDate inspectionDate;
    private boolean fireExtinguisherPresent, emergencyExitClear, smokeDetectorFunctional, fireAlarmTested, sprinklerActive;
    private int checklistScore;

    public SafetyChecklist(String buildingName, String safetyStatus, String additionalNotes, LocalDate inspectionDate, boolean fireExtinguisherPresent, boolean emergencyExitClear, boolean smokeDetectorFunctional, boolean fireAlarmTested, boolean sprinklerActive, int checklistScore) {
        this.buildingName = buildingName;
        this.safetyStatus = safetyStatus;
        this.additionalNotes = additionalNotes;
        this.inspectionDate = inspectionDate;
        this.fireExtinguisherPresent = fireExtinguisherPresent;
        this.emergencyExitClear = emergencyExitClear;
        this.smokeDetectorFunctional = smokeDetectorFunctional;
        this.fireAlarmTested = fireAlarmTested;
        this.sprinklerActive = sprinklerActive;
        this.checklistScore = checklistScore;
    }

    public String getBuildingName() {
        return buildingName;
    }

    public void setBuildingName(String buildingName) {
        this.buildingName = buildingName;
    }

    public String getSafetyStatus() {
        return safetyStatus;
    }

    public void setSafetyStatus(String safetyStatus) {
        this.safetyStatus = safetyStatus;
    }

    public String getAdditionalNotes() {
        return additionalNotes;
    }

    public void setAdditionalNotes(String additionalNotes) {
        this.additionalNotes = additionalNotes;
    }

    public LocalDate getInspectionDate() {
        return inspectionDate;
    }

    public void setInspectionDate(LocalDate inspectionDate) {
        this.inspectionDate = inspectionDate;
    }

    public boolean isFireExtinguisherPresent() {
        return fireExtinguisherPresent;
    }

    public void setFireExtinguisherPresent(boolean fireExtinguisherPresent) {
        this.fireExtinguisherPresent = fireExtinguisherPresent;
    }

    public boolean isEmergencyExitClear() {
        return emergencyExitClear;
    }

    public void setEmergencyExitClear(boolean emergencyExitClear) {
        this.emergencyExitClear = emergencyExitClear;
    }

    public boolean isSmokeDetectorFunctional() {
        return smokeDetectorFunctional;
    }

    public void setSmokeDetectorFunctional(boolean smokeDetectorFunctional) {
        this.smokeDetectorFunctional = smokeDetectorFunctional;
    }

    public boolean isFireAlarmTested() {
        return fireAlarmTested;
    }

    public void setFireAlarmTested(boolean fireAlarmTested) {
        this.fireAlarmTested = fireAlarmTested;
    }

    public boolean isSprinklerActive() {
        return sprinklerActive;
    }

    public void setSprinklerActive(boolean sprinklerActive) {
        this.sprinklerActive = sprinklerActive;
    }

    public int getChecklistScore() {
        return checklistScore;
    }

    public void setChecklistScore(int checklistScore) {
        this.checklistScore = checklistScore;
    }

    @Override
    public String toString() {
        return "SafetyChecklist{" +
                "buildingName='" + buildingName + '\'' +
                ", safetyStatus='" + safetyStatus + '\'' +
                ", additionalNotes='" + additionalNotes + '\'' +
                ", inspectionDate=" + inspectionDate +
                ", fireExtinguisherPresent=" + fireExtinguisherPresent +
                ", emergencyExitClear=" + emergencyExitClear +
                ", smokeDetectorFunctional=" + smokeDetectorFunctional +
                ", fireAlarmTested=" + fireAlarmTested +
                ", sprinklerActive=" + sprinklerActive +
                ", checklistScore=" + checklistScore +
                '}';
    }

    public int calculateScoreAndStatus(){
        int score = 0;
        if (fireExtinguisherPresent) score += 20;
        if (emergencyExitClear) score += 20;
        if (smokeDetectorFunctional) score += 20;
        if (fireAlarmTested) score += 20;
        if (sprinklerActive) score += 20;
        this.checklistScore = score;

        if(score >= 80) {
            this.safetyStatus = "Safe";
        }
        else if (score >= 40) {
            this.safetyStatus = "Needs Attention";
        }
        else {
            this.safetyStatus = "Unsafe";
        }
        return score;

    }


}
