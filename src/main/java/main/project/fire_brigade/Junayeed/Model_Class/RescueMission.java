package main.project.fire_brigade.Junayeed.Model_Class;

import java.io.Serializable;

public class RescueMission implements Serializable {
    private String missionId;
    private String location;
    private String priority;
    private String status;
    private String summary;

    public RescueMission(String missionId, String location, String priority, String status, String summary) {
        this.missionId = missionId;
        this.location = location;
        this.priority = priority;
        this.status = status;
        this.summary = summary;
    }

    public String getMissionId() {
        return missionId;
    }

    public void setMissionId(String missionId) {
        this.missionId = missionId;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    @Override
    public String toString() {
        return "RescueMission{" +
                "missionId='" + missionId + '\'' +
                ", location='" + location + '\'' +
                ", priority='" + priority + '\'' +
                ", status='" + status + '\'' +
                ", summary='" + summary + '\'' +
                '}';
    }

    public RescueMission() {
    }

    public boolean isCompleted() {
        return status != null && status.equalsIgnoreCase("Completed");
    }
}
