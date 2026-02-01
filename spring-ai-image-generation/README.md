# Spring AI Image Generation

Text-to-image generation using OpenAI's DALL-E 3 model.

## Features

- 🎨 **DALL-E 3** - Latest image generation model
- 📐 **Custom Sizes** - Multiple output dimensions
- ✨ **Quality Options** - Standard or HD quality
- 🖼️ **Style Modes** - Vivid or natural styles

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

3. **Generate an Image**
   ```bash
   curl -X POST http://localhost:8084/api/images/generate \
     -H "Content-Type: application/json" \
     -d '{"prompt": "A beautiful sunset over mountains with a lake reflection"}'
   ```

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/images/generate` | Generate with defaults |
| POST | `/api/images/generate/custom` | Generate with options |
| GET | `/api/images/health` | Health check |

## Request Examples

**Basic Generation:**
```json
{
  "prompt": "A futuristic city at night"
}
```

**Custom Options:**
```json
{
  "prompt": "A watercolor painting of flowers",
  "size": "1792x1024",
  "quality": "hd",
  "style": "natural"
}
```

## Available Options

| Option | Values |
|--------|--------|
| Size | `1024x1024`, `1792x1024`, `1024x1792` |
| Quality | `standard`, `hd` |
| Style | `vivid`, `natural` |
