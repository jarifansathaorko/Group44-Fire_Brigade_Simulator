package main.project.fire_brigade.Niha.model_class.FireFighter;

public class BackUpRequest {
    private String requestId;
    private String supportType;
    private int quantity;
    private String reason;

    public BackUpRequest(String requestId, String supportType, int quantity, String reason) {
        this.requestId = requestId;
        this.supportType = supportType;
        this.quantity = quantity;
        this.reason = reason;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getSupportType() {
        return supportType;
    }

    public void setSupportType(String supportType) {
        this.supportType = supportType;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    @Override
    public String toString() {
        return "BackUpRequest{" +
                "requestId='" + requestId + '\'' +
                ", supportType='" + supportType + '\'' +
                ", quantity=" + quantity +
                ", reason='" + reason + '\'' +
                '}';
    }
}
