package com.example.structuredoutput.model;

import java.util.List;

public record Person(
        String name,
        Integer age,
        String email,
        String phone,
        String occupation,
        List<String> skills) {
}
