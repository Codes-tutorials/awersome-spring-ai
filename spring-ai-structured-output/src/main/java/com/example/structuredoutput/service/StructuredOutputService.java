package com.example.structuredoutput.service;

import com.example.structuredoutput.model.Event;
import com.example.structuredoutput.model.Person;
import com.example.structuredoutput.model.Product;
import com.example.structuredoutput.model.Sentiment;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class StructuredOutputService {

    private final ChatClient chatClient;

    public StructuredOutputService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder
                .defaultSystem(
                        "You are a data extraction expert. Extract information accurately and return it in the requested format.")
                .build();
    }

    public Person extractPerson(String text) {
        return chatClient.prompt()
                .user("Extract person information from: " + text)
                .call()
                .entity(Person.class);
    }

    public Event extractEvent(String text) {
        return chatClient.prompt()
                .user("Extract event information from: " + text)
                .call()
                .entity(Event.class);
    }

    public Product extractProduct(String text) {
        return chatClient.prompt()
                .user("Extract product information from: " + text)
                .call()
                .entity(Product.class);
    }

    public Sentiment analyzeSentiment(String text) {
        return chatClient.prompt()
                .user("""
                        Analyze the sentiment of the following text and provide:
                        - The original text
                        - Sentiment (positive, negative, neutral)
                        - Confidence score (0.0 to 1.0)
                        - Brief reasoning

                        Text: %s
                        """.formatted(text))
                .call()
                .entity(Sentiment.class);
    }
}
