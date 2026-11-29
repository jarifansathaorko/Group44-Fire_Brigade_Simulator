package main.project.fire_brigade.Jarif.model_class.fire_safety_inspector;
import java.io.Serializable;

public class Building implements Serializable {
    private String buildingName, address, buildingType;
    private int numberOfFloors, occupancyCapacity;


    public Building(String buildingName, String address, String buildingType, int numberOfFloors, int occupancyCapacity) {
        this.buildingName = buildingName;
        this.address = address;
        this.buildingType = buildingType;
        this.numberOfFloors = numberOfFloors;
        this.occupancyCapacity = occupancyCapacity;
    }


    public String getBuildingName() {
        return buildingName;
    }

    public void setBuildingName(String buildingName) {
        this.buildingName = buildingName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getBuildingType() {
        return buildingType;
    }

    public void setBuildingType(String buildingType) {
        this.buildingType = buildingType;
    }

    public int getNumberOfFloors() {
        return numberOfFloors;
    }

    public void setNumberOfFloors(int numberOfFloors) {
        this.numberOfFloors = numberOfFloors;
    }

    public int getOccupancyCapacity() {
        return occupancyCapacity;
    }

    public void setOccupancyCapacity(int occupancyCapacity) {
        this.occupancyCapacity = occupancyCapacity;
    }


    @Override
    public String toString() {
        return "Building{" +
                "buildingName='" + buildingName + '\'' +
                ", address='" + address + '\'' +
                ", buildingType='" + buildingType + '\'' +
                ", numberOfFloors=" + numberOfFloors +
                ", occupancyCapacity=" + occupancyCapacity +
                '}';
    }




}
