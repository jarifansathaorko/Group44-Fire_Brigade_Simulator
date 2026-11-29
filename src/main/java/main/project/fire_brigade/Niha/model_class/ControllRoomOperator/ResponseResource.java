package main.project.fire_brigade.Niha.model_class.ControllRoomOperator;

public class ResponseResource {
    private String resourceId;
    private String resourceType;
    private String resourceStatus;

    public ResponseResource(String resourceId, String resourceType, String resourceStatus) {
        this.resourceId = resourceId;
        this.resourceType = resourceType;
        this.resourceStatus = resourceStatus;
    }

    public String getResourceId() {
        return resourceId;
    }

    public void setResourceId(String resourceId) {
        this.resourceId = resourceId;
    }

    public String getResourceType() {
        return resourceType;
    }

    public void setResourceType(String resourceType) {
        this.resourceType = resourceType;
    }

    public String getResourceStatus() {
        return resourceStatus;
    }

    public void setResourceStatus(String resourceStatus) {
        this.resourceStatus = resourceStatus;
    }

    @Override
    public String toString() {
        return "ResponseResource{" +
                "resourceId='" + resourceId + '\'' +
                ", resourceType='" + resourceType + '\'' +
                ", resourceStatus='" + resourceStatus + '\'' +
                '}';
    }
}

