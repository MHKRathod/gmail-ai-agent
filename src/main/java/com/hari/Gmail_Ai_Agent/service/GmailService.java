package com.hari.Gmail_Ai_Agent.service;
import com.hari.Gmail_Ai_Agent.service.GeminiService;

import com.hari.Gmail_Ai_Agent.dto.EmailDetails;
import com.google.api.services.gmail.model.Draft;
import com.google.api.services.gmail.model.Message;
import com.google.api.services.gmail.Gmail;
import com.google.api.services.gmail.model.ListMessagesResponse;
import org.springframework.stereotype.Service;

@Service
public class GmailService {


    public ListMessagesResponse getEmails(Gmail gmail) throws Exception {
        return gmail.users()
                .messages()
                .list("me")
                .setMaxResults(10L)
                .execute();
    }
    public Message getMessage(
            Gmail gmail,
            String messageId
    ) throws Exception {

        return gmail.users()
                .messages()
                .get("me", messageId)
                .execute();
    }
    public String getEmailSnippet(
            Gmail gmail,
            String messageId
    ) throws Exception {

        var message = gmail.users()
                .messages()
                .get("me", messageId)
                .execute();

        return message.getSnippet();
    }
    public Draft createDraft(
            Gmail gmail,
            String subject,
            String draftText
    ) throws Exception {

        String email =
                "Subject: Re: " + subject + "\r\n\r\n" +
                        draftText;

        String encodedEmail =
                java.util.Base64.getUrlEncoder()
                        .encodeToString(email.getBytes());

        Message message = new Message();
        message.setRaw(encodedEmail);

        Draft draft = new Draft();
        draft.setMessage(message);

        return gmail.users()
                .drafts()
                .create("me", draft)
                .execute();
    }
    public String getEmailSubject(
            Gmail gmail,
            String messageId
    ) throws Exception {

        Message message = gmail.users()
                .messages()
                .get("me", messageId)
                .execute();

        for (var header :
                message.getPayload().getHeaders()) {

            if ("Subject".equalsIgnoreCase(header.getName())) {
                return header.getValue();
            }
        }

        return "No Subject";
    }
}