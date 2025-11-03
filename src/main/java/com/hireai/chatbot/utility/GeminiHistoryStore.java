package com.hireai.chatbot.utility;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class GeminiHistoryStore {
    private static final List<Map<String, Object>> history = new ArrayList<>();

    public static List<Map<String, Object>> getHistory() {
        return history;
    }

    public static void addUserMessage(String text) {
        history.add(Map.of("role", "user", "parts", List.of(Map.of("text", text))));
    }

    public static void addModelResponse(String text) {
        history.add(Map.of("role", "model", "parts", List.of(Map.of("text", text))));
    }
}
