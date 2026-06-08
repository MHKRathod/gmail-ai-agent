# Gmail AI Agent

## Overview

Gmail AI Agent is a Spring Boot application that integrates Gmail APIs and Large Language Models (LLMs) to automate email response generation. Users can securely authenticate using Google OAuth2, access their Gmail inbox, generate AI-powered replies, and automatically create Gmail drafts.

## Features

* Google OAuth2 Authentication
* Gmail API Integration
* Read Gmail Inbox Messages
* Extract Email Metadata (Subject, Sender, Snippet)
* AI-Powered Email Reply Generation
* Automatic Gmail Draft Creation
* RESTful API Architecture

## Tech Stack

* Java 21
* Spring Boot
* Spring Security OAuth2
* Gmail API
* OpenRouter API (LLMs)
* MySQL
* Maven
* Jackson

## Architecture

Google OAuth2 Login
→ Gmail API Access
→ Fetch Email Content
→ OpenRouter LLM
→ Generate Context-Aware Reply
→ Create Gmail Draft

## API Endpoints

### Get Emails

GET /gmail/messages

### Generate AI Reply

GET /gmail/reply/{messageId}

### Create AI Draft

GET /gmail/draft/{messageId}

## Project Workflow

1. User logs in using Google OAuth2.
2. Application retrieves emails using Gmail API.
3. Email content is extracted and processed.
4. OpenRouter LLM generates a context-aware response.
5. Generated response is saved as a Gmail draft.

## Future Enhancements

* Send Email Directly
* React Frontend Dashboard
* Email Categorization
* Priority Detection
* Multi-LLM Support

## Resume Highlights

* Built an AI-powered Gmail assistant using Spring Boot, Gmail API, and LLMs.
* Implemented secure OAuth2 authentication and Gmail inbox integration.
* Automated email reply generation and Gmail draft creation.
* Designed scalable REST APIs and service-layer architecture for email automation.
