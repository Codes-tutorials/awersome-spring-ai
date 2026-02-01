# Spring AI RAG

Retrieval-Augmented Generation (RAG) application for document Q&A using Spring AI.

## Features

- 📄 **Document Ingestion** - Store text documents in vector database
- 🔍 **Semantic Search** - Find relevant context using embeddings
- 🤖 **RAG Pipeline** - Answer questions using document context
- 🐘 **PostgreSQL + pgvector** - Production-ready vector storage

## Prerequisites

- Java 17+
- Maven 3.8+
- Docker (for PostgreSQL)
- OpenAI API Key

## Quick Start

1. **Start PostgreSQL with pgvector**
   ```bash
   docker-compose up -d
   ```

2. **Set API Key**
   ```bash
   set OPENAI_API_KEY=your-api-key-here
   ```

3. **Build & Run**
   ```bash
   mvn spring-boot:run
   ```

4. **Ingest a Document**
   ```bash
   curl -X POST http://localhost:8082/api/rag/ingest \
     -H "Content-Type: application/json" \
     -d '{
       "content": "Spring AI is a framework for building AI applications with Spring Boot. It provides abstractions for working with various AI models.",
       "source": "spring-ai-docs"
     }'
   ```

5. **Query the Document**
   ```bash
   curl -X POST http://localhost:8082/api/rag/query \
     -H "Content-Type: application/json" \
     -d '{"question": "What is Spring AI?"}'
   ```

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/rag/ingest` | Ingest a text document |
| POST | `/api/rag/query` | Query documents with RAG |
| GET | `/api/rag/health` | Health check |

## Request Examples

**Ingest Document:**
```json
{
  "content": "Your document text here...",
  "source": "document-name"
}
```

**Query with TopK:**
```json
{
  "question": "What is the main topic?",
  "topK": 3
}
```

## Architecture

```
User Query → Embedding → Vector Search → Context Retrieval → LLM → Response
```
