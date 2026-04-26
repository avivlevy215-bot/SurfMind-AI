package com.surfmind.surfmindapi.client;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class MockAiClient implements AiClient {

    @Override
    public String getRecommendation(String prompt) {
        log.info("Generating mock AI recommendation from prompt: {}", prompt);
        return "Conditions look promising. Consider a mid-length board and watch for stronger onshore gusts later in the day.";
    }
}
