package com.example.structuredoutput.model;

import java.util.List;

public record Product(
        String name,
        String category,
        Double price,
        String currency,
        List<String> features,
        Double rating) {
}
