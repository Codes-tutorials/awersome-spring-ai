package com.example.rag.controller;

import com.example.rag.dto.IngestRequest;
import com.example.rag.dto.IngestResponse;
import com.example.rag.dto.QueryRequest;
import com.example.rag.dto.QueryResponse;
import com.example.rag.service.DocumentIngestionService;
import com.example.rag.service.RagService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rag")
public class RagController {

    private final DocumentIngestionService ingestionService;
    private final RagService ragService;

    public RagController(DocumentIngestionService ingestionService, RagService ragService) {
        this.ingestionService = ingestionService;
        this.ragService = ragService;
    }

    @PostMapping("/ingest")
    public ResponseEntity<IngestResponse> ingestDocument(@RequestBody IngestRequest request) {
        int chunks = ingestionService.ingestWithConfig(
                request.content(),
                request.source(),
                request.chunkSize(),
                request.overlap(),
                request.extractMetadata());
        return ResponseEntity.ok(new IngestResponse(
                "Document ingested successfully",
                chunks,
                request.source()));
    }

    @PostMapping("/query")
    public ResponseEntity<QueryResponse> query(@RequestBody QueryRequest request) {
        int topK = request.topK() != null ? request.topK() : 5;
        // Rewrite enabled by default
        String answer = ragService.queryWithAdvancedFeatures(request.question(), topK, true);
        return ResponseEntity.ok(new QueryResponse(request.question(), answer));
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("RAG service is running!");
    }
}
