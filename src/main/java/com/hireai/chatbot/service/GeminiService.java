package com.hireai.chatbot.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.hireai.chatbot.utility.GeminiHistoryStore;

@Service
public class GeminiService {
	private static final String API_KEY = "AIzaSyBU5k6Oo_ulM5OzA2HeRqntFvOPDWRxfP4";
	private static final String GEMINI_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key=" + API_KEY;

    public String getReply(String userMessage) {
        GeminiHistoryStore.addUserMessage(userMessage);

        Map<String, Object> body = new HashMap<>();
        body.put("contents", GeminiHistoryStore.getHistory());

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);
        RestTemplate restTemplate = new RestTemplate();

        ResponseEntity<Map> response = restTemplate.postForEntity(GEMINI_URL, entity, Map.class);
        Map content = (Map) ((Map)((List<?>)response.getBody().get("candidates")).get(0)).get("content");
        String reply = (String) ((Map)((List<?>)content.get("parts")).get(0)).get("text");

        GeminiHistoryStore.addModelResponse(reply);
        return reply;
    }
}
