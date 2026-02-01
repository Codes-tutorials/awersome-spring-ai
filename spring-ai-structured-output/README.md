# Spring AI Structured Output

Extract structured data from unstructured text using AI and Java records.

## Features

- 📋 **POJO Mapping** - AI responses to Java records
- 👤 **Person Extraction** - Names, contacts, skills
- 📅 **Event Extraction** - Dates, locations, speakers
- 🛍️ **Product Extraction** - Prices, features, ratings
- 💬 **Sentiment Analysis** - Positive/negative/neutral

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

3. **Extract Person Data**
   ```bash
   curl -X POST http://localhost:8085/api/extract/person \
     -H "Content-Type: application/json" \
     -d '{"text": "John Smith is a 35-year-old software engineer at Google. Contact him at john@gmail.com or 555-1234. He specializes in Java, Python, and cloud computing."}'
   ```

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/extract/person` | Extract person info |
| POST | `/api/extract/event` | Extract event info |
| POST | `/api/extract/product` | Extract product info |
| POST | `/api/extract/sentiment` | Analyze sentiment |
| GET | `/api/extract/health` | Health check |

## Example Outputs

**Person Extraction:**
```json
{
  "name": "John Smith",
  "age": 35,
  "email": "john@gmail.com",
  "phone": "555-1234",
  "occupation": "Software Engineer",
  "skills": ["Java", "Python", "Cloud Computing"]
}
```

**Sentiment Analysis:**
```json
{
  "text": "This product is amazing!",
  "sentiment": "positive",
  "confidenceScore": 0.95,
  "reasoning": "Enthusiastic language with exclamation"
}
```
