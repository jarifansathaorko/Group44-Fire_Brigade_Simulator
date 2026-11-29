package main.project.fire_brigade.Junayeed.Model_Class;

import java.io.Serializable;

public class StationResource implements Serializable {
    private String resourceName;
    private String quantity;
    private String stationName;
    private String stationAddress;

    public StationResource(String resourceName, String quantity, String stationName, String stationAddress) {
        this.resourceName = resourceName;
        this.quantity = quantity;
        this.stationName = stationName;
        this.stationAddress = stationAddress;
    }

    public String getResourceName() {
        return resourceName;
    }

    public void setResourceName(String resourceName) {
        this.resourceName = resourceName;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public String getStationName() {
        return stationName;
    }

    public void setStationName(String stationName) {
        this.stationName = stationName;
    }

    public String getStationAddress() {
        return stationAddress;
    }

    public void setStationAddress(String stationAddress) {
        this.stationAddress = stationAddress;
    }

    @Override
    public String toString() {
        return "StationResource{" +
                "resourceName='" + resourceName + '\'' +
                ", quantity='" + quantity + '\'' +
                ", stationName='" + stationName + '\'' +
                ", stationAddress='" + stationAddress + '\'' +
                '}';
    }


    public StationResource() {
    }

    public String getSummary() {

        return stationName + " (" + stationAddress + "): " + resourceName + " - " + quantity;
    }

}
