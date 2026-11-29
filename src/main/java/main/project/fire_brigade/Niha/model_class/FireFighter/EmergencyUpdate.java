package main.project.fire_brigade.Niha.model_class.FireFighter;

import java.time.LocalDateTime;

public class EmergencyUpdate {
    private String updateId;
    private String incidentId;
    private LocalDateTime updateTime;

    public EmergencyUpdate(String updateId, String incidentId, LocalDateTime updateTime) {
        this.updateId = updateId;
        this.incidentId = incidentId;
        this.updateTime = updateTime;
    }

    public String getUpdateId() {
        return updateId;
    }

    public void setUpdateId(String updateId) {
        this.updateId = updateId;
    }

    public String getIncidentId() {
        return incidentId;
    }

    public void setIncidentId(String incidentId) {
        this.incidentId = incidentId;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }

    @Override
    public String toString() {
        return "EmergencyUpdate{" +
                "updateId='" + updateId + '\'' +
                ", incidentId='" + incidentId + '\'' +
                ", updateTime=" + updateTime +
                '}';
    }
}
