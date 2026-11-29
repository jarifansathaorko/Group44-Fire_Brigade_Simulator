package main.project.fire_brigade.Bushra.Model_class.FireTruckDriver;

public class FireTruck {
    private String truckID;
    private String plateNo;
    private double fuelLevel;
    private String status;

    public FireTruck(double fuelLevel, String truckID, String plateNo, String status) {
        this.fuelLevel = fuelLevel;
        this.truckID = truckID;
        this.plateNo = plateNo;
        this.status = status;
    }

    public String getTruckID() {
        return truckID;
    }

    public void setTruckID(String truckID) {
        this.truckID = truckID;
    }

    public String getPlateNo() {
        return plateNo;
    }

    public void setPlateNo(String plateNo) {
        this.plateNo = plateNo;
    }

    public double getFuelLevel() {
        return fuelLevel;
    }

    public void setFuelLevel(double fuelLevel) {
        this.fuelLevel = fuelLevel;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "FireTruck{" +
                "truckID='" + truckID + '\'' +
                ", plateNo='" + plateNo + '\'' +
                ", fuelLevel=" + fuelLevel +
                ", status='" + status + '\'' +
                '}';
    }

    public void updateStatus(String newStatus) {
        this.status = newStatus;
    }
}
