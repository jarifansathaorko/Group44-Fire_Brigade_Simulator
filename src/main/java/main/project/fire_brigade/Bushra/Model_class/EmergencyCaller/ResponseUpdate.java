package main.project.fire_brigade.Bushra.Model_class.EmergencyCaller;

import java.time.LocalDateTime;

public class ResponseUpdate {
    private String dispatchStatus;
    private String arrivalStatus;
    private LocalDateTime updateTime;

    public ResponseUpdate(String dispatchStatus, String arrivalStatus, LocalDateTime updateTime) {
        this.dispatchStatus = dispatchStatus;
        this.arrivalStatus = arrivalStatus;
        this.updateTime = updateTime;
    }

    public String getDispatchStatus() {
        return dispatchStatus;
    }

    public void setDispatchStatus(String dispatchStatus) {
        this.dispatchStatus = dispatchStatus;
    }

    public String getArrivalStatus() {
        return arrivalStatus;
    }

    public void setArrivalStatus(String arrivalStatus) {
        this.arrivalStatus = arrivalStatus;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }

    @Override
    public String toString() {
        return "ResponseUpdate{" +
                "dispatchStatus='" + dispatchStatus + '\'' +
                ", arrivalStatus='" + arrivalStatus + '\'' +
                ", updateTime=" + updateTime +
                '}';
    }
}
