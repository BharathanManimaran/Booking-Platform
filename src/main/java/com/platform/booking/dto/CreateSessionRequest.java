package com.platform.booking.dto;

import java.time.Instant;
import java.time.ZonedDateTime;

public class CreateSessionRequest {
    private String startTimeIso;
    private String endTimeIso;

    // --- Constructors ---
    public CreateSessionRequest() {}

    public CreateSessionRequest(String startTimeIso, String endTimeIso) {
        this.startTimeIso = startTimeIso;
        this.endTimeIso = endTimeIso;
    }

    // --- Conversion Methods ---
    public Instant getStartInstant() {
        if (this.startTimeIso == null) {
            throw new IllegalArgumentException("The field startTimeIso is completely missing or null in the payload.");
        }
        return ZonedDateTime.parse(this.startTimeIso).toInstant();
    }

    public Instant getEndInstant() {
        if (this.endTimeIso == null) {
            throw new IllegalArgumentException("The field endTimeIso is completely missing or null in the payload.");
        }
        return ZonedDateTime.parse(this.endTimeIso).toInstant();
    }

    // --- Getters and Setters ---
    public String getStartTimeIso() {
        return startTimeIso;
    }

    public void setStartTimeIso(String startTimeIso) {
        this.startTimeIso = startTimeIso;
    }

    public String getEndTimeIso() {
        return endTimeIso;
    }

    public void setEndTimeIso(String endTimeIso) {
        this.endTimeIso = endTimeIso;
    }
}
