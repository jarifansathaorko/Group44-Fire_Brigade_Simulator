package main.project.fire_brigade.Bushra.Model_class.EmergencyCaller;

public class LocationRecord {
    private String exactAddress;
    private String area;
    private int roadNo;
    private String landmark;
    private String status;

    public String getExactAddress() {
        return exactAddress;
    }

    public void setExactAddress(String exactAddress) {
        this.exactAddress = exactAddress;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public int getRoadNo() {
        return roadNo;
    }

    public void setRoadNo(int roadNo) {
        this.roadNo = roadNo;
    }

    public String getLandmark() {
        return landmark;
    }

    public void setLandmark(String landmark) {
        this.landmark = landmark;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "LocationRecord{" +
                "exactAddress='" + exactAddress + '\'' +
                ", area='" + area + '\'' +
                ", roadNo=" + roadNo +
                ", landmark='" + landmark + '\'' +
                ", status='" + status + '\'' +
                '}';
    }

    public LocationRecord(String exactAddress, String area, int roadNo, String landmark, String status) {
        this.exactAddress = exactAddress;
        this.area = area;
        this.roadNo = roadNo;
        this.landmark = landmark;
        this.status = status;


    }
}
