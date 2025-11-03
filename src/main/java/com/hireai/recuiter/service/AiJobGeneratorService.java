package com.hireai.recuiter.service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hireai.recuiter.dto.AiGeneratedData;
import com.hireai.recuiter.dto.JobPostRequest;

@Service
public class AiJobGeneratorService {


    private final WebClient webClient = WebClient.builder().build();
    private final ObjectMapper mapper = new ObjectMapper();

    private static final String API_KEY = "AIzaSyBU5k6Oo_ulM5OzA2HeRqntFvOPDWRxfP4";

    private static final String GEMINI_API_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent";

    public AiGeneratedData generate(JobPostRequest request) {
        String userPrompt = request.getShortNote();

        try {
            String geminiResponse = callGeminiAPI(userPrompt);
            return parseResponse(geminiResponse);

        } catch (Exception e) {
            System.out.println("❌ Gemini API failed: " + e.getMessage());
            return createFallbackResponse(request);
        }
    }

    private String callGeminiAPI(String userInput) throws Exception {
    	String promptText = """
    			You are a professional job description writer.
    			Based on the following user requirement, generate a job description in the following JSON format:

    			User Input:
    			%s

    			Return only JSON. Format:
    			{
    			  "description": "Detailed summary of the job role",
    			  "responsibilities": "Bullet points of key responsibilities",
    			  "skills": "Comma-separated required skills",
    			  "education": "Minimum education qualification",
    			  "role": "Job Title",
    			  "employmentType": "Full-time/Part-time/Contract",
    			  "industryType": "Relevant industry",
    			  "roleCategory": "Category like Developer, Designer etc."
    			}
    			""".formatted(userInput);


        String escapedPrompt = promptText.replace("\"", "\\\"");

        String requestBody = "{\n" +
                "  \"contents\": [\n" +
                "    {\n" +
                "      \"parts\": [\n" +
                "        {\n" +
                "          \"text\": \"" + escapedPrompt + "\"\n" +
                "        }\n" +
                "      ]\n" +
                "    }\n" +
                "  ]\n" +
                "}";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(GEMINI_API_URL + "?key=" + API_KEY))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        HttpClient client = HttpClient.newHttpClient();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("🧠 Gemini Raw Response: " + response.body());
        return response.body();
    }

    private AiGeneratedData parseResponse(String response) {
        try {
            JsonNode root = mapper.readTree(response);
            JsonNode candidates = root.path("candidates");
            if (candidates.isArray() && candidates.size() > 0) {
                JsonNode textNode = candidates.get(0).path("content").path("parts").get(0).path("text");
                String generatedText = textNode.asText();

                String jsonStr = extractJsonFromText(generatedText);
                JsonNode json = mapper.readTree(jsonStr);

                return new AiGeneratedData(
                        json.has("description") ? json.get("description").asText() : "N/A",
                        json.has("responsibilities") ? json.get("responsibilities").asText() : "N/A",
                        json.has("skills") ? json.get("skills").asText() : "N/A",
                        json.has("education") ? json.get("education").asText() : "N/A",
                        json.has("role") ? json.get("role").asText() : "N/A",
                        json.has("industryType") ? json.get("industryType").asText() : "N/A",
                        json.has("employmentType") ? json.get("employmentType").asText() : "N/A",
                        json.has("roleCategory") ? json.get("roleCategory").asText() : "N/A"
                );
            } else {
                throw new RuntimeException("Invalid Gemini response format");
            }
        } catch (Exception e) {
            System.out.println("❌ Error parsing Gemini response: " + e.getMessage());
            throw new RuntimeException("Failed to parse Gemini AI response", e);
        }
    }

    private String extractJsonFromText(String text) {
        int start = text.indexOf('{');
        int end = text.lastIndexOf('}');
        if (start != -1 && end != -1 && end > start) {
            return text.substring(start, end + 1);
        }
        return "{}";
    }

    private AiGeneratedData createFallbackResponse(JobPostRequest request) {
        return new AiGeneratedData(
                "Job description for " + request.getTitle() + ". " + request.getShortNote(),
                "Key responsibilities for " + request.getTitle() + " position",
                "Required skills for " + request.getTitle(),
                "Bachelor's degree or equivalent experience",
                request.getTitle(),
                "Technology",
                "Full-time",
                "Software Development"
        );
    }
}
