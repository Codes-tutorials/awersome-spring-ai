package com.example.rag.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.QuestionAnswerAdvisor;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

@Service
public class RagService {

        private final ChatClient chatClient;

        public RagService(ChatClient.Builder chatClientBuilder, VectorStore vectorStore) {
                this.chatClient = chatClientBuilder
                                .defaultSystem("""
                                                You are a helpful assistant that answers questions based on the provided context.
                                                """)
                                .defaultAdvisors(new QuestionAnswerAdvisor(vectorStore, SearchRequest.defaults()))
                                .build();
        }

        public String query(String question) {
                return chatClient.prompt()
                                .user(question)
                                .call()
                                .content();
        }

        public String queryWithTopK(String question, int topK) {
                return chatClient.prompt()
                                .user(question)
                                .advisors(advisor -> advisor.param(QuestionAnswerAdvisor.TOP_K, topK))
                                .call()
                                .content();
        }

        public String rewriteQuery(String originalQuery) {
                // Simple passthrough for stability
                return originalQuery;
        }

        public String queryWithAdvancedFeatures(String question, int topK, boolean rewrite) {
                // Use RAG with Top K
                return queryWithTopK(question, topK);
        }
}
