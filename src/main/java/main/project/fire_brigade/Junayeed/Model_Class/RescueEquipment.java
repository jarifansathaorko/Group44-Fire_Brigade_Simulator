package main.project.fire_brigade.Junayeed.Model_Class;

import java.io.Serializable;

public class RescueEquipment implements Serializable {
    private String missionId;
    private String equipmentName;
    private String quantity;

    public RescueEquipment(String missionId, String equipmentName, String quantity) {
        this.missionId = missionId;
        this.equipmentName = equipmentName;
        this.quantity = quantity;
    }

    public String getMissionId() {
        return missionId;
    }

    public void setMissionId(String missionId) {
        this.missionId = missionId;
    }

    public String getEquipmentName() {
        return equipmentName;
    }

    public void setEquipmentName(String equipmentName) {
        this.equipmentName = equipmentName;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "RescueEquipment{" +
                "missionId='" + missionId + '\'' +
                ", equipmentName='" + equipmentName + '\'' +
                ", quantity='" + quantity + '\'' +
                '}';
    }

    public RescueEquipment() {
    }

    public boolean isValidRequest() {
        try {
            return Integer.parseInt(quantity) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

}
