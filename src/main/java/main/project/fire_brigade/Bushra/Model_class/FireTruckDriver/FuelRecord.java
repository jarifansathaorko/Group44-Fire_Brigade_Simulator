package main.project.fire_brigade.Bushra.Model_class.FireTruckDriver;

import java.time.LocalDate;

public class FuelRecord {
    private double fuelQuantity;
    private LocalDate refillDate;
    private double fuelCost;
    private String station;

    public FuelRecord(double fuelQuantity, LocalDate refillDate, double fuelCost, String station) {
        this.fuelQuantity = fuelQuantity;
        this.refillDate = refillDate;
        this.fuelCost = fuelCost;
        this.station = station;
    }

    public double getFuelQuantity() {
        return fuelQuantity;
    }

    public void setFuelQuantity(double fuelQuantity) {
        this.fuelQuantity = fuelQuantity;
    }

    public LocalDate getRefillDate() {
        return refillDate;
    }

    public void setRefillDate(LocalDate refillDate) {
        this.refillDate = refillDate;
    }

    public double getFuelCost() {
        return fuelCost;
    }

    public void setFuelCost(double fuelCost) {
        this.fuelCost = fuelCost;
    }

    public String getStation() {
        return station;
    }

    public void setStation(String station) {
        this.station = station;
    }

    @Override
    public String toString() {
        return "FuelRecord{" +
                "fuelQuantity=" + fuelQuantity +
                ", refillDate=" + refillDate +
                ", fuelCost=" + fuelCost +
                ", station='" + station + '\'' +
                '}';
    }

    public double getCostPerLiter() {
        return fuelCost / fuelQuantity;
    }
}
