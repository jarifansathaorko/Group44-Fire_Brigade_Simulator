package main.project.fire_brigade.Bushra.Model_class.FireTruckDriver;

public class FireTruckDriver {
    private String driverID;
    private String licenseNo;
    private String assignedTruckID;

    public FireTruckDriver(String driverID, String licenseNo, String assignedTruckID) {
        this.driverID = driverID;
        this.licenseNo = licenseNo;
        this.assignedTruckID = assignedTruckID;
    }

    public String getDriverID() {
        return driverID;
    }

    public void setDriverID(String driverID) {
        this.driverID = driverID;
    }

    public String getLicenseNo() {
        return licenseNo;
    }

    public void setLicenseNo(String licenseNo) {
        this.licenseNo = licenseNo;
    }

    public String getAssignedTruckID() {
        return assignedTruckID;
    }

    public void setAssignedTruckID(String assignedTruckID) {
        this.assignedTruckID = assignedTruckID;
    }

    @Override
    public String toString() {
        return "FireTruckDriver{" +
                "driverID='" + driverID + '\'' +
                ", licenseNo='" + licenseNo + '\'' +
                ", assignedTruckID='" + assignedTruckID + '\'' +
                '}';
    }
}
