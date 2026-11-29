package main.project.fire_brigade.Niha.model_class.ControllRoomOperator;

public class ResponseTeam {
    private String teamId;
    private String teamName;
    private int memberCount;

    public ResponseTeam(String teamId, String teamName, int memberCount) {
        this.teamId = teamId;
        this.teamName = teamName;
        this.memberCount = memberCount;
    }

    public String getTeamId() {
        return teamId;
    }

    public void setTeamId(String teamId) {
        this.teamId = teamId;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public int getMemberCount() {
        return memberCount;
    }

    public void setMemberCount(int memberCount) {
        this.memberCount = memberCount;
    }

    @Override
    public String toString() {
        return "ResponseTeam{" +
                "teamId='" + teamId + '\'' +
                ", teamName='" + teamName + '\'' +
                ", memberCount=" + memberCount +
                '}';
    }
}
