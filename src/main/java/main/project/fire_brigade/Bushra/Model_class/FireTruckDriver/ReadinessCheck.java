package main.project.fire_brigade.Bushra.Model_class.FireTruckDriver;

public class ReadinessCheck {
    private boolean fuelEngineOK;
    private boolean waterPumpOK;
    private boolean lightsSirenOK;
    private boolean commsOK;

    public ReadinessCheck(boolean fuelEngineOK, boolean waterPumpOK, boolean lightsSirenOK, boolean commsOK) {
        this.fuelEngineOK = fuelEngineOK;
        this.waterPumpOK = waterPumpOK;
        this.lightsSirenOK = lightsSirenOK;
        this.commsOK = commsOK;
    }

    public boolean isFuelEngineOK() {
        return fuelEngineOK;
    }

    public void setFuelEngineOK(boolean fuelEngineOK) {
        this.fuelEngineOK = fuelEngineOK;
    }

    public boolean isWaterPumpOK() {
        return waterPumpOK;
    }

    public void setWaterPumpOK(boolean waterPumpOK) {
        this.waterPumpOK = waterPumpOK;
    }

    public boolean isLightsSirenOK() {
        return lightsSirenOK;
    }

    public void setLightsSirenOK(boolean lightsSirenOK) {
        this.lightsSirenOK = lightsSirenOK;
    }

    public boolean isCommsOK() {
        return commsOK;
    }

    public void setCommsOK(boolean commsOK) {
        this.commsOK = commsOK;
    }

    @Override
    public String toString() {
        return "ReadinessCheck{" +
                "fuelEngineOK=" + fuelEngineOK +
                ", waterPumpOK=" + waterPumpOK +
                ", lightsSirenOK=" + lightsSirenOK +
                ", commsOK=" + commsOK +
                '}';
    }

    public String overallStatus() {
        if (fuelEngineOK && waterPumpOK && lightsSirenOK && commsOK) {
            return "Ready";
        }
        return "Not Ready";
    }
}
