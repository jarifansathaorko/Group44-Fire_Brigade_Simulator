package main.project.fire_brigade.Bushra.Model_class.EmergencyCaller;

import java.time.LocalDateTime;

public class DispatcherQuery {
    private String queryID;
    private String question;
    private String answer;
    private LocalDateTime askedAt;

    public DispatcherQuery(String queryID, String question, String answer, LocalDateTime askedAt) {
        this.queryID = queryID;
        this.question = question;
        this.answer = answer;
        this.askedAt = askedAt;
    }

    public String getQueryID() {
        return queryID;
    }

    public void setQueryID(String queryID) {
        this.queryID = queryID;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public LocalDateTime getAskedAt() {
        return askedAt;
    }

    public void setAskedAt(LocalDateTime askedAt) {
        this.askedAt = askedAt;
    }

    @Override
    public String toString() {
        return "DispatcherQuery{" +
                "queryID='" + queryID + '\'' +
                ", question='" + question + '\'' +
                ", answer='" + answer + '\'' +
                ", askedAt=" + askedAt +
                '}';
    }

    public void submitResponse(String answer) {
        this.answer = answer;
    }

}
