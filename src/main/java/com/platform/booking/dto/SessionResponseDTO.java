package com.platform.booking.dto;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class SessionResponseDTO {
    private String sessionId;
    private String offeringId;
    private String formattedStartTime;
    private String formattedEndTime;

    public SessionResponseDTO(String sessionId, String offeringId, Instant start, Instant end, String targetZoneId) {
        this.sessionId = sessionId;
        this.offeringId = offeringId;
        
        // Dynamic localized timezone transformation
        ZoneId zone = ZoneId.of(targetZoneId);
        DateTimeFormatter formatter = DateTimeFormatter.ISO_OFFSET_DATE_TIME;
        
        this.formattedStartTime = ZonedDateTime.ofInstant(start, zone).format(formatter);
        this.formattedEndTime = ZonedDateTime.ofInstant(end, zone).format(formatter);
    }

    // 💡 PUBLIC GETTERS REQURED BY JACKSON TO PREVENT THE ERROR
    public String getSessionId() {
        return sessionId;
    }

    public String getOfferingId() {
        return offeringId;
    }

    public String getFormattedStartTime() {
        return formattedStartTime;
    }

    public String getFormattedEndTime() {
        return formattedEndTime;
    }
}
