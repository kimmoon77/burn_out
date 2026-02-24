package com.kkm.burnoutapi;

public class CheckinRequest {
    private int mood;
    private int sleepHours;
    private int workHours;
    private int surveyScore;
    private String journalText;

    // Getter 메서드 (이게 없으면 다른 파일에서 에러가 납니다)
    public int getMood() {
        return mood;
    }

    public int getSleepHours() {
        return sleepHours;
    }

    public int getWorkHours() {
        return workHours;
    }

    public int getSurveyScore() {
        return surveyScore;
    }

    public String getJournalText() {
        return journalText;
    }

    // Setter 메서드
    public void setMood(int mood) {
        this.mood = mood;
    }

    public void setSleepHours(int sleepHours) {
        this.sleepHours = sleepHours;
    }

    public void setWorkHours(int workHours) {
        this.workHours = workHours;
    }

    public void setSurveyScore(int surveyScore) {
        this.surveyScore = surveyScore;
    }

    public void setJournalText(String journalText) {
        this.journalText = journalText;
    }
}