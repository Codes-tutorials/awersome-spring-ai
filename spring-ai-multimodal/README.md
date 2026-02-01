# Spring AI Multimodal

Vision AI application for image analysis using GPT-4o.

## Features

- 👁️ **Image Analysis** - Describe image contents
- 📝 **OCR** - Extract text from images
- 🎯 **Object Detection** - Identify objects in images
- 🔄 **Image Comparison** - Compare two images
- 📤 **File Upload** - Analyze uploaded images

## Prerequisites

- Java 17+
- Maven 3.8+
- OpenAI API Key (GPT-4o access required)

## Quick Start

1. **Set API Key**
   ```bash
   set OPENAI_API_KEY=your-api-key-here
   ```

2. **Build & Run**
   ```bash
   mvn spring-boot:run
   ```

3. **Analyze an Image**
   ```bash
   curl -X POST http://localhost:8086/api/vision/analyze \
     -H "Content-Type: application/json" \
     -d '{
       "imageUrl": "https://upload.wikimedia.org/wikipedia/commons/thumb/a/a7/Camponotus_flavomarginatus_ant.jpg/320px-Camponotus_flavomarginatus_ant.jpg",
       "question": "What insect is this?"
     }'
   ```

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/vision/analyze` | Analyze image from URL |
| POST | `/api/vision/analyze/upload` | Analyze uploaded image |
| POST | `/api/vision/ocr` | Extract text from image |
| POST | `/api/vision/objects` | Identify objects |
| POST | `/api/vision/compare` | Compare two images |
| GET | `/api/vision/health` | Health check |

## Request Examples

**Analyze Image:**
```json
{
  "imageUrl": "https://example.com/image.jpg",
  "question": "What is shown in this image?"
}
```

**Compare Images:**
```json
{
  "imageUrl1": "https://example.com/before.jpg",
  "imageUrl2": "https://example.com/after.jpg"
}
```

**Upload Image:**
```bash
curl -X POST http://localhost:8086/api/vision/analyze/upload \
  -F "file=@/path/to/image.jpg" \
  -F "question=Describe this image"
```
