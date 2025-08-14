package com.example.Affirmation.to.you;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class AffirmationResponse {
    private final String text;

    @JsonFormat(pattern = "dd MMM yyyy, hh:mm a")
    private final LocalDateTime timestamp;

    public AffirmationResponse(String text, LocalDateTime timestamp) {
        this.text = text;
        this.timestamp = timestamp;
    }
}