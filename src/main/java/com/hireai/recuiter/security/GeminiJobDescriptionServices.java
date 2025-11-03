//package com.hireai.recuiter.security;
//
//import java.net.URI;
//import java.net.http.HttpClient;
//import java.net.http.HttpRequest;
//import java.net.http.HttpResponse;
//
//public class GeminiJobDescriptionServices {
//
//    private static final String API_KEY = "AIzaSyCdjtBBydaJ-mbjjgHuDz7v7Rr812FD7As";
//    private static final String API_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key=" + API_KEY;
//
//    public static String generateJDFromSingleLine(String userInput) throws Exception {
//
//    	String promptText = "You are a professional job description writer. " +
//                "Based on the following user requirement, generate a clear, professional job description:\n\n" +
//                "User Input:\n" +
//                userInput + "\n\n" +
//                "Output:";
//
//        String escapedPrompt = promptText.replace("\"", "\\\"");
//
//        String requestBody = "{\n" +
//                "  \"contents\": [\n" +
//                "    {\n" +
//                "      \"parts\": [\n" +
//                "        {\n" +
//                "          \"text\": \"" + escapedPrompt + "\"\n" +
//                "        }\n" +
//                "      ]\n" +
//                "    }\n" +
//                "  ]\n" +
//                "}";
//
//        HttpRequest request = HttpRequest.newBuilder()
//                .uri(URI.create(API_URL))
//                .header("Content-Type", "application/json")
//                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
//                .build();
//
//        HttpClient client = HttpClient.newHttpClient();
//        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
//
//        return response.body();  // JSON response (you can parse it)
//    }
//
//    public static void main(String[] args) {
//        try {
//            String userInput = "I want a frontend developer in Pune with 1 year experience in HTML, CSS, JavaScript";
//            String result = generateJDFromSingleLine(userInput);
//            System.out.println("Gemini Output:\n" + result);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}
