package com.platform.booking.exception;

/**
 * Custom runtime exception thrown when a business rule or validation 
 * is violated during the booking or scheduling workflow.
 */
public class BookingException extends RuntimeException {
    
    public BookingException(String message) {
        super(message);
    }
}
