package com.kkm.burnoutapi;

public class AnalysisResponse {
    private String timestamp;
    private int riskScore;
    private String aiSummary;

    // 이 생성자가 반드시 있어야 OpenAiProvider에서 에러가 안 납니다!
    public AnalysisResponse(String timestamp, int riskScore, String aiSummary) {
        this.timestamp = timestamp;
        this.riskScore = riskScore;
        this.aiSummary = aiSummary;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public int getRiskScore() {
        return riskScore;
    }

    public String getAiSummary() {
        return aiSummary;
    }
}