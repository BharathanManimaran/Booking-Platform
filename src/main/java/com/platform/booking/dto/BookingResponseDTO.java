package com.platform.booking.dto;

import java.util.List;

public class BookingResponseDTO {
    private String bookingId;
    private String parentId;
    private String offeringId;
    private String offeringTitle;
    private List<SessionResponseDTO> localizedSessions;

    public BookingResponseDTO(String bookingId, String parentId, String offeringId, String offeringTitle, List<SessionResponseDTO> localizedSessions) {
        this.bookingId = bookingId;
        this.parentId = parentId;
        this.offeringId = offeringId;
        this.offeringTitle = offeringTitle;
        this.localizedSessions = localizedSessions;
    }

    // Getters and Setters
    public String getBookingId() { return bookingId; }
    public String getParentId() { return parentId; }
    public String getOfferingId() { return offeringId; }
    public String getOfferingTitle() { return offeringTitle; }
    public List<SessionResponseDTO> getLocalizedSessions() { return localizedSessions; }
}
