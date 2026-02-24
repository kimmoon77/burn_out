package com.kkm.burnoutapi;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.List;

@Service
public class OpenAiProvider {

    @Value("${OPENAI_API_KEY}")
    private String apiKey;

    private final WebClient webClient = WebClient.builder()
            .baseUrl("https://api.openai.com/v1/chat/completions")
            .build();

    public AnalysisResponse analyze(CheckinRequest request) {
        String prompt = String.format(
                "사용자 상태: 기분 %d, 수면 %d, 업무 %d, 점수 %d. 일기: %s. 번아웃 분석해줘.",
                request.getMood(), request.getSleepHours(), request.getWorkHours(),
                request.getSurveyScore(), request.getJournalText());

        try {
            // API 호출 시 타입을 명확히 지정하여 노란 밑줄(Warning) 방지
            @SuppressWarnings("unchecked")
            Map<String, Object> response = webClient.post()
                    .header("Authorization", "Bearer " + apiKey)
                    .bodyValue(Map.of(
                            "model", "gpt-4o-mini",
                            "messages", List.of(Map.of("role", "user", "content", prompt))))
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            if (response == null)
                throw new RuntimeException("API response is null");

            // 리스트와 맵 파싱 과정을 단계별로 나누어 에러 방지
            List<?> choices = (List<?>) response.get("choices");
            Map<?, ?> firstChoice = (Map<?, ?>) choices.get(0);
            Map<?, ?> message = (Map<?, ?>) firstChoice.get("message");
            String content = (String) message.get("content");

            return new AnalysisResponse(LocalDateTime.now().toString(), request.getSurveyScore(), content);
        } catch (Exception e) {
            return new AnalysisResponse(LocalDateTime.now().toString(), 0, "에러 발생: " + e.getMessage());
        }
    }
}