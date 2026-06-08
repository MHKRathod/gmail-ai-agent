package com.hari.Gmail_Ai_Agent.dto;

import org.springframework.web.client.RestTemplate;
public record ReplyRequest(
        String emailContent
) {
}