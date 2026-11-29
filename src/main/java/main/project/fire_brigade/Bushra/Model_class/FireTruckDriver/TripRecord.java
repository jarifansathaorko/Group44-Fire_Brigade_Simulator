package main.project.fire_brigade.Bushra.Model_class.FireTruckDriver;

public class TripRecord {
    private int startOdometer;
    private int endOdometer;
    private int totalDistance;

    public TripRecord(int endOdometer, int startOdometer, int totalDistance) {
        this.endOdometer = endOdometer;
        this.startOdometer = startOdometer;
        this.totalDistance = totalDistance;
    }

    public int getStartOdometer() {
        return startOdometer;
    }

    public void setStartOdometer(int startOdometer) {
        this.startOdometer = startOdometer;
    }

    public int getEndOdometer() {
        return endOdometer;
    }

    public void setEndOdometer(int endOdometer) {
        this.endOdometer = endOdometer;
    }

    public int getTotalDistance() {
        return totalDistance;
    }

    public void setTotalDistance(int totalDistance) {
        this.totalDistance = totalDistance;
    }

    @Override
    public String toString() {
        return "TripRecord{" +
                "startOdometer=" + startOdometer +
                ", endOdometer=" + endOdometer +
                ", totalDistance=" + totalDistance +
                '}';
    }

    public int calculateDistance() {
        this.totalDistance = endOdometer - startOdometer;
        return this.totalDistance;
    }
}
