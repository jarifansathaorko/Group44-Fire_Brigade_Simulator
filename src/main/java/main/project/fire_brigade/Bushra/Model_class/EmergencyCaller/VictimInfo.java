package main.project.fire_brigade.Bushra.Model_class.EmergencyCaller;

public class VictimInfo {
    private int victimCount;
    private String condition;
    private String notes;


    public VictimInfo(int victimCount, String condition, String notes) {
        this.victimCount = victimCount;
        this.condition = condition;
        this.notes = notes;
    }

    public int getVictimCount() {
        return victimCount;
    }

    public void setVictimCount(int victimCount) {
        this.victimCount = victimCount;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public String toString() {
        return "VictimInfo{" +
                "victimCount=" + victimCount +
                ", condition='" + condition + '\'' +
                ", notes='" + notes + '\'' +
                '}';
    }

    public boolean hasVictims() {
        return victimCount > 0;
    }
}
