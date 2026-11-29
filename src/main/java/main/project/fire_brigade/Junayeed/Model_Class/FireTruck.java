package main.project.fire_brigade.Junayeed.Model_Class;

import java.io.Serializable;

public class FireTruck implements Serializable {
    private String truckNumber;
    private String status;
    private String assignedDriver;
    private String assignedEmergency;


    public FireTruck(String truckNumber, String status, String assignedDriver, String assignedEmergency) {
        this.truckNumber = truckNumber;
        this.status = status;
        this.assignedDriver = assignedDriver;
        this.assignedEmergency = assignedEmergency;
    }

    public String getTruckNumber() {
        return truckNumber;
    }

    public void setTruckNumber(String truckNumber) {
        this.truckNumber = truckNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAssignedDriver() {
        return assignedDriver;
    }

    public void setAssignedDriver(String assignedDriver) {
        this.assignedDriver = assignedDriver;
    }

    public String getAssignedEmergency() {
        return assignedEmergency;
    }

    public void setAssignedEmergency(String assignedEmergency) {
        this.assignedEmergency = assignedEmergency;
    }

    @Override
    public String toString() {
        return "FireTruck{" +
                "truckNumber='" + truckNumber + '\'' +
                ", status='" + status + '\'' +
                ", assignedDriver='" + assignedDriver + '\'' +
                ", assignedEmergency='" + assignedEmergency + '\'' +
                '}';
    }

    public FireTruck() {
    }

    public boolean isAvailable() {

        return status != null && status.equalsIgnoreCase("Available");
    }
}
