package main.project.fire_brigade.Bushra.Model_class.FireTruckDriver;

public class HandoverNote {
    private String noteID;
    private String incidentStatus;
    private String truckStatus;
    private String instructions;

    public HandoverNote(String noteID, String incidentStatus, String truckStatus, String instructions) {
        this.noteID = noteID;
        this.incidentStatus = incidentStatus;
        this.truckStatus = truckStatus;
        this.instructions = instructions;
    }

    public String getNoteID() {
        return noteID;
    }

    public void setNoteID(String noteID) {
        this.noteID = noteID;
    }

    public String getIncidentStatus() {
        return incidentStatus;
    }

    public void setIncidentStatus(String incidentStatus) {
        this.incidentStatus = incidentStatus;
    }

    public String getTruckStatus() {
        return truckStatus;
    }

    public void setTruckStatus(String truckStatus) {
        this.truckStatus = truckStatus;
    }

    public String getInstructions() {
        return instructions;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }

    @Override
    public String toString() {
        return "HandoverNote{" +
                "noteID='" + noteID + '\'' +
                ", incidentStatus='" + incidentStatus + '\'' +
                ", truckStatus='" + truckStatus + '\'' +
                ", instructions='" + instructions + '\'' +
                '}';
    }
}
