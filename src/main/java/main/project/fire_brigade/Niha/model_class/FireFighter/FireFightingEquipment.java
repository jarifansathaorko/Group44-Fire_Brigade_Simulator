package main.project.fire_brigade.Niha.model_class.FireFighter;

public class FireFightingEquipment {
    private String equipmentId;
    private String equipmentName;
    private int quantity;
    private String condition;

    public FireFightingEquipment(String equipmentId, String equipmentName, int quantity, String condition) {
        this.equipmentId = equipmentId;
        this.equipmentName = equipmentName;
        this.quantity = quantity;
        this.condition = condition;
    }

    public String getEquipmentId() {
        return equipmentId;
    }

    public void setEquipmentId(String equipmentId) {
        this.equipmentId = equipmentId;
    }

    public String getEquipmentName() {
        return equipmentName;
    }

    public void setEquipmentName(String equipmentName) {
        this.equipmentName = equipmentName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    @Override
    public String toString() {
        return "FireFightingEquipment{" +
                "equipmentId='" + equipmentId + '\'' +
                ", equipmentName='" + equipmentName + '\'' +
                ", quantity=" + quantity +
                ", condition='" + condition + '\'' +
                '}';
    }
}
