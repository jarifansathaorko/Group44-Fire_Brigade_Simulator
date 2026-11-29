package main.project.fire_brigade.Junayeed.Model_Class;

import java.io.Serializable;

public class FireFighter implements Serializable {
    private String firefighterId;
    private String name;
    private String status;

    public FireFighter(String firefighterId, String name, String status) {
        this.firefighterId = firefighterId;
        this.name = name;
        this.status = status;
    }

    public String getFirefighterId() {
        return firefighterId;
    }

    public void setFirefighterId(String firefighterId) {
        this.firefighterId = firefighterId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "FireFighter{" +
                "firefighterId='" + firefighterId + '\'' +
                ", name='" + name + '\'' +
                ", status='" + status + '\'' +
                '}';
    }

    public void Firefighter() {
    }

    public boolean isReadyForDuty() {

        return status != null && status.equalsIgnoreCase("Available");
    }
}
