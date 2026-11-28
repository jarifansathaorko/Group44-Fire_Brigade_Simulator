package main.project.fire_brigade.Jarif.model_class.fire_safety_inspector;

public class InspectionStatistic {
    private String category;
    private int totalInspections, passedInspections, violationCount;

    public InspectionStatistic(String category, int totalInspections, int passedInspections, int violationCount) {
        this.category = category;
        this.totalInspections = totalInspections;
        this.passedInspections = passedInspections;
        this.violationCount = violationCount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getTotalInspections() {
        return totalInspections;
    }

    public void setTotalInspections(int totalInspections) {
        this.totalInspections = totalInspections;
    }

    public int getPassedInspections() {
        return passedInspections;
    }

    public void setPassedInspections(int passedInspections) {
        this.passedInspections = passedInspections;
    }

    public int getViolationCount() {
        return violationCount;
    }

    public void setViolationCount(int violationCount) {
        this.violationCount = violationCount;
    }

    @Override
    public String toString() {
        return "InspectionStatistic{" +
                "category='" + category + '\'' +
                ", totalInspections=" + totalInspections +
                ", passedInspections=" + passedInspections +
                ", violationCount=" + violationCount +
                '}';
    }





}
