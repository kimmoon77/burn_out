package com.kkm.burnoutapi;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/api")
public class CheckinController {

    @Autowired
    private OpenAiProvider aiProvider;

    @PostMapping("/checkin")
    public AnalysisResponse checkIn(@RequestBody CheckinRequest request) {
        // 변수에 직접 접근하지 않고 Getter를 사용합니다.
        return aiProvider.analyze(request);
    }
}