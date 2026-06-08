package com.hari.Gmail_Ai_Agent.config;

import com.google.auth.oauth2.AccessToken;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;

public class GmailConfig {

    public static final NetHttpTransport HTTP_TRANSPORT =
            new NetHttpTransport();

    public static final GsonFactory JSON_FACTORY =
            GsonFactory.getDefaultInstance();
}
