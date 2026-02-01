# Spring AI Function Calling

AI application with external tools/functions that the AI can invoke dynamically.

## Features

- 🔧 **Function Registration** - Java methods as AI-callable tools
- 🌤️ **Weather Tool** - Get weather for any city
- 🧮 **Calculator Tool** - Math operations
- 🕐 **DateTime Tool** - Current date/time info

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

3. **Test Function Calling**
   ```bash
   curl -X POST http://localhost:8083/api/functions/chat \
     -H "Content-Type: application/json" \
     -d '{"message": "What is the weather in Tokyo and what is 15 * 7?"}'
   ```

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/functions/chat` | Chat with all tools available |
| POST | `/api/functions/weather` | Chat with weather tool only |
| POST | `/api/functions/calculator` | Chat with calculator only |
| GET | `/api/functions/health` | Health check |

## Available Functions

### getWeather
Get weather for a city (simulated data).
```
"What's the weather like in New York?"
```

### calculate
Perform math operations (add, subtract, multiply, divide, power).
```
"Calculate 2 to the power of 10"
```

### getCurrentDateTime
Get current date and time.
```
"What day of the week is it?"
```

## How It Works

1. User sends a message
2. AI analyzes if a function call is needed
3. AI calls the appropriate function(s)
4. Function results are sent back to AI
5. AI formulates the final response
