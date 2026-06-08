package com.hari.Gmail_Ai_Agent.controller;

import com.hari.Gmail_Ai_Agent.service.GeminiService;
import com.google.api.services.gmail.model.Message;
import com.google.api.services.gmail.model.MessagePartHeader;
import com.hari.Gmail_Ai_Agent.dto.EmailDetails;

import java.util.ArrayList;
import java.util.List;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.gmail.Gmail;
import com.google.api.services.gmail.model.ListMessagesResponse;
import com.google.auth.oauth2.AccessToken;
import com.google.auth.oauth2.GoogleCredentials;
import com.hari.Gmail_Ai_Agent.service.GmailService;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;

@RestController
public class GmailController {

    private final GmailService gmailService;
    private final GeminiService geminiService;

    public GmailController(
            GmailService gmailService,
            GeminiService geminiService
    ) {
        this.gmailService = gmailService;
        this.geminiService = geminiService;
    }

    @GetMapping("/gmail/emails")
    public Object emails(
            @RegisteredOAuth2AuthorizedClient("google")
            OAuth2AuthorizedClient authorizedClient
    ) throws Exception {

        String token = authorizedClient
                .getAccessToken()
                .getTokenValue();

        GoogleCredentials credentials =
                GoogleCredentials.create(
                        new AccessToken(token, null)
                );

        Gmail gmail = new Gmail.Builder(
                new NetHttpTransport(),
                GsonFactory.getDefaultInstance(),
                request -> {
                    credentials.refreshIfExpired();
                    credentials.getRequestMetadata()
                            .forEach((k, v) ->
                                    request.getHeaders().put(k, v));
                })
                .setApplicationName("Gmail AI Agent")
                .build();

        ListMessagesResponse response =
                gmailService.getEmails(gmail);

        return response.getMessages();
    }

    @GetMapping("/gmail/messages")
    public List<EmailDetails> messages(
            @RegisteredOAuth2AuthorizedClient("google")
            OAuth2AuthorizedClient authorizedClient
    ) throws Exception {

        String token = authorizedClient
                .getAccessToken()
                .getTokenValue();

        GoogleCredentials credentials =
                GoogleCredentials.create(
                        new AccessToken(token, null)
                );

        Gmail gmail = new Gmail.Builder(
                new NetHttpTransport(),
                GsonFactory.getDefaultInstance(),
                request -> {
                    credentials.refreshIfExpired();
                    credentials.getRequestMetadata()
                            .forEach((k, v) ->
                                    request.getHeaders().put(k, v));
                })
                .setApplicationName("Gmail AI Agent")
                .build();

        ListMessagesResponse response =
                gmailService.getEmails(gmail);

        List<EmailDetails> emails = new ArrayList<>();

        for (var msg : response.getMessages()) {

            Message fullMessage =
                    gmailService.getMessage(
                            gmail,
                            msg.getId()
                    );

            String subject = "";
            String from = "";

            for (MessagePartHeader header :
                    fullMessage.getPayload().getHeaders()) {

                if ("Subject".equalsIgnoreCase(header.getName())) {
                    subject = header.getValue();
                }

                if ("From".equalsIgnoreCase(header.getName())) {
                    from = header.getValue();
                }
            }

            emails.add(
                    new EmailDetails(
                            fullMessage.getId(),
                            subject,
                            from,
                            fullMessage.getSnippet()
                    )
            );
        }


        return emails;
    }

    @GetMapping("/gmail/reply/{messageId}")
    public String generateReply(
            @PathVariable String messageId,

            @RegisteredOAuth2AuthorizedClient("google")
            OAuth2AuthorizedClient authorizedClient

    ) throws Exception {

        String token = authorizedClient
                .getAccessToken()
                .getTokenValue();

        GoogleCredentials credentials =
                GoogleCredentials.create(
                        new AccessToken(token, null)
                );

        Gmail gmail = new Gmail.Builder(
                new NetHttpTransport(),
                GsonFactory.getDefaultInstance(),
                request -> {
                    credentials.refreshIfExpired();
                    credentials.getRequestMetadata()
                            .forEach((k, v) ->
                                    request.getHeaders().put(k, v));
                })
                .setApplicationName("Gmail AI Agent")
                .build();

        String emailContent =
                gmailService.getEmailSnippet(
                        gmail,
                        messageId
                );

        return geminiService.generateReply(
                emailContent
        );
    }

    @GetMapping("/gmail/test-draft")
    public Object createDraftTest(
            @RegisteredOAuth2AuthorizedClient("google")
            OAuth2AuthorizedClient authorizedClient
    ) throws Exception {

        String token = authorizedClient
                .getAccessToken()
                .getTokenValue();

        GoogleCredentials credentials =
                GoogleCredentials.create(
                        new AccessToken(token, null)
                );

        Gmail gmail = new Gmail.Builder(
                new NetHttpTransport(),
                GsonFactory.getDefaultInstance(),
                request -> {
                    credentials.refreshIfExpired();
                    credentials.getRequestMetadata()
                            .forEach((k, v) ->
                                    request.getHeaders().put(k, v));
                })
                .setApplicationName("Gmail AI Agent")
                .build();

        return gmailService.createDraft(
                gmail,
                "Test Subject",
                "This draft was created by Gmail AI Agent."
        );
    }

    @GetMapping("/gmail/draft/{messageId}")
    public Object createAiDraft(
            @PathVariable String messageId,

            @RegisteredOAuth2AuthorizedClient("google")
            OAuth2AuthorizedClient authorizedClient

    ) throws Exception {

        String token = authorizedClient
                .getAccessToken()
                .getTokenValue();

        GoogleCredentials credentials =
                GoogleCredentials.create(
                        new AccessToken(token, null)
                );

        Gmail gmail = new Gmail.Builder(
                new NetHttpTransport(),
                GsonFactory.getDefaultInstance(),
                request -> {
                    credentials.refreshIfExpired();
                    credentials.getRequestMetadata()
                            .forEach((k, v) ->
                                    request.getHeaders().put(k, v));
                })
                .setApplicationName("Gmail AI Agent")
                .build();

        String emailContent =
                gmailService.getEmailSnippet(
                        gmail,
                        messageId
                );

        String subject =
                gmailService.getEmailSubject(
                        gmail,
                        messageId
                );

        String aiReply =
                geminiService.generateReply(
                        emailContent
                );

        return gmailService.createDraft(
                gmail,
                subject,
                aiReply
        );
    }
};