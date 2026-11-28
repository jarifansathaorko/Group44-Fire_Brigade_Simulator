package main.project.fire_brigade.Bushra.Model_class.EmergencyCaller;

import java.time.LocalDateTime;

public class SituationUpdate {
    private String updateID;
    private String description;
    private String newDanger;
    private LocalDateTime updateTime;

    public SituationUpdate(String updateID, String description, String newDanger, LocalDateTime updateTime) {
        this.updateID = updateID;
        this.description = description;
        this.newDanger = newDanger;
        this.updateTime = updateTime;
    }

    public String getUpdateID() {
        return updateID;
    }

    public void setUpdateID(String updateID) {
        this.updateID = updateID;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getNewDanger() {
        return newDanger;
    }

    public void setNewDanger(String newDanger) {
        this.newDanger = newDanger;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }

    @Override
    public String toString() {
        return "SituationUpdate{" +
                "updateID='" + updateID + '\'' +
                ", description='" + description + '\'' +
                ", newDanger='" + newDanger + '\'' +
                ", updateTime=" + updateTime +
                '}';
    }
}
