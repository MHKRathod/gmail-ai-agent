package com.hari.Gmail_Ai_Agent.dto;

public record EmailDetails(
        String id,
        String subject,
        String from,
        String snippet
) {
}