package com.hireai.chatbot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hireai.chatbot.request.ChatRequest;
import com.hireai.chatbot.response.ChatResponse;
import com.hireai.chatbot.service.GeminiService;

@RestController
@RequestMapping("/chat")
@CrossOrigin(origins = "http://localhost:4200") 
public class ChatController {

    @Autowired
    private GeminiService geminiService;

    @PostMapping("/message")
    public ChatResponse getMessage(@RequestBody ChatRequest request) {
        String reply = geminiService.getReply(request.getMessage());
        return new ChatResponse(reply);
    }
}
