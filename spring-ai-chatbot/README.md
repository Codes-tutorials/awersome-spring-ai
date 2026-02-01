# Spring AI Chatbot

A conversational AI application using Spring AI with OpenAI integration.

## Features

- 💬 **ChatClient API** - Modern Spring AI chat interface
- 🧠 **Chat Memory** - Conversation history per session
- 🎭 **Custom System Prompts** - Configurable AI personality
- 🔗 **REST API** - Easy integration endpoints

## Prerequisites

- Java 17+
- Maven 3.8+
- OpenAI API Key

## Quick Start

1. **Set API Key**
   ```bash
   set OPENAI_API_KEY=your-api-key-here
   ```

2. **Build & Run**
   ```bash
   mvn spring-boot:run
   ```

3. **Test the API**
   ```bash
   curl -X POST http://localhost:8081/api/chat \
     -H "Content-Type: application/json" \
     -d '{"message": "Hello! What can you do?"}'
   ```

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/chat` | Send a chat message |
| POST | `/api/chat/custom` | Chat with custom system prompt |
| GET | `/api/chat/health` | Health check |

## Request Examples

**Basic Chat:**
```json
{
  "message": "What is Spring AI?",
  "sessionId": "user-123"
}
```

**Custom System Prompt:**
```json
{
  "message": "Explain microservices",
  "sessionId": "user-123",
  "systemPrompt": "You are a senior software architect. Explain concepts with real-world examples."
}
```

## Configuration

Edit `application.yml` to customize:
- Model (default: `gpt-4o-mini`)
- Temperature (default: `0.7`)
- Max tokens (default: `1000`)
