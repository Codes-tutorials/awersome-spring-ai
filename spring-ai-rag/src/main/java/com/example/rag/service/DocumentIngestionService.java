package com.example.rag.service;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.ai.reader.TextReader;

import java.util.List;

@Service
public class DocumentIngestionService {

    private final VectorStore vectorStore;

    public DocumentIngestionService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public int ingestText(String content, String source) {
        return ingestWithConfig(content, source, null, null, false);
    }

    public int ingestWithConfig(String content, String source, Integer chunkSize, Integer overlap,
            Boolean extractMetadata) {
        Document document = new Document(content);
        document.getMetadata().put("source", source);

        // Splitter temporarily disabled to resolve dependency issues
        // In production, use TokenTextSplitter here
        List<Document> chunks = List.of(document);

        vectorStore.add(chunks);

        return chunks.size();
    }

    public int ingestTextFile(Resource resource) {
        TextReader textReader = new TextReader(resource);
        List<Document> documents = textReader.get();
        // Splitter temporarily disabled
        vectorStore.add(documents);
        return documents.size();
    }
}
