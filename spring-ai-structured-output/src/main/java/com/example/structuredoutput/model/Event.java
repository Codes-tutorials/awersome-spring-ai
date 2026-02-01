package com.example.structuredoutput.model;

import java.time.LocalDate;
import java.util.List;

public record Event(
        String name,
        String date,
        String location,
        String description,
        List<String> speakers,
        Integer expectedAttendees) {
}
