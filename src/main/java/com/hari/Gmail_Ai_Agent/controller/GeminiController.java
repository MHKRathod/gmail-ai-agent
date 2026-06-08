package com.hari.Gmail_Ai_Agent.controller;

import com.hari.Gmail_Ai_Agent.dto.ReplyRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.hari.Gmail_Ai_Agent.service.GeminiService;
import org.springframework.web.bind.annotation.*;

@RestController
public class GeminiController {

    private final GeminiService geminiService;

    public GeminiController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @PostMapping("/generate-reply")
    public String generateReply(
            @RequestBody ReplyRequest request
    ) throws Exception {

        System.out.println("CONTROLLER HIT");

        return geminiService.generateReply(
                request.emailContent()
        );

    }
}