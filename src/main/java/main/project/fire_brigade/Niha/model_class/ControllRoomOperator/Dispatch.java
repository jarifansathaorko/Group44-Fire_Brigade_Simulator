package main.project.fire_brigade.Niha.model_class.ControllRoomOperator;

import java.time.LocalDateTime;

public class Dispatch {
    private String DispatchID;
    private String dispatchId;
    private String incidentId;
    private LocalDateTime dispatchTime;
    private String dispatchStatus;


    public Dispatch(String dispatchID, String dispatchId, String incidentId, LocalDateTime dispatchTime, String dispatchStatus) {
        DispatchID = dispatchID;
        this.dispatchId = dispatchId;
        this.incidentId = incidentId;
        this.dispatchTime = dispatchTime;
        this.dispatchStatus = dispatchStatus;
    }

    public Dispatch() {
    }


    public String getDispatchID() {
        return DispatchID;
    }

    public void setDispatchID(String dispatchID) {
        DispatchID = dispatchID;
    }

    public String getDispatchId() {
        return dispatchId;
    }

    public void setDispatchId(String dispatchId) {
        this.dispatchId = dispatchId;
    }

    public String getIncidentId() {
        return incidentId;
    }

    public void setIncidentId(String incidentId) {
        this.incidentId = incidentId;
    }

    public LocalDateTime getDispatchTime() {
        return dispatchTime;
    }

    public void setDispatchTime(LocalDateTime dispatchTime) {
        this.dispatchTime = dispatchTime;
    }

    public String getDispatchStatus() {
        return dispatchStatus;
    }

    public void setDispatchStatus(String dispatchStatus) {
        this.dispatchStatus = dispatchStatus;
    }


    @Override
    public String toString() {
        return "Dispatch{" +
                "DispatchID='" + DispatchID + '\'' +
                ", dispatchId='" + dispatchId + '\'' +
                ", incidentId='" + incidentId + '\'' +
                ", dispatchTime=" + dispatchTime +
                ", dispatchStatus='" + dispatchStatus + '\'' +
                '}';
    }
}
