package main.project.fire_brigade.Bushra.Model_class.FireTruckDriver;

public class RoadObstacle {
    private String obstacleType;
    private String location;
    private String description;

    public RoadObstacle(String location, String obstacleType, String description) {
        this.location = location;
        this.obstacleType = obstacleType;
        this.description = description;
    }

    public String getObstacleType() {
        return obstacleType;
    }

    public void setObstacleType(String obstacleType) {
        this.obstacleType = obstacleType;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "RoadObstacle{" +
                "obstacleType='" + obstacleType + '\'' +
                ", location='" + location + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
