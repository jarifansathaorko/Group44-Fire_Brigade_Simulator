package main.project.fire_brigade.Junayeed.Model_Class;

import java.io.Serializable;

public class RescuedPerson implements Serializable {
    private String name;
    private String age;
    private String condition;
    private String missionId;

    public RescuedPerson(String name, String age, String condition, String missionId) {
        this.name = name;
        this.age = age;
        this.condition = condition;
        this.missionId = missionId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public String getMissionId() {
        return missionId;
    }

    public void setMissionId(String missionId) {
        this.missionId = missionId;
    }

    @Override
    public String toString() {
        return "RescuedPerson{" +
                "name='" + name + '\'' +
                ", age='" + age + '\'' +
                ", condition='" + condition + '\'' +
                ", missionId='" + missionId + '\'' +
                '}';
    }

    public RescuedPerson() {
    }

    public boolean needsUrgentCare() {
        return condition != null && (condition.equalsIgnoreCase(
                "Critical") || condition.equalsIgnoreCase("Injured"));
    }

}
