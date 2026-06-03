package com.platform.booking.controller;

import com.platform.booking.dto.AvailableOfferingResponseDTO;
import com.platform.booking.dto.SessionResponseDTO;
import com.platform.booking.entity.Booking;
import com.platform.booking.entity.Offering;
import com.platform.booking.entity.Session;
import com.platform.booking.repository.BookingRepository;
import com.platform.booking.repository.OfferingRepository;
import com.platform.booking.repository.SessionRepository;
import com.platform.booking.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/parents")
public class ParentController {

    private final BookingService bookingService;
    private final OfferingRepository offeringRepository;
    private final BookingRepository bookingRepository;
    private final SessionRepository sessionRepository; // Ensure this is wired in

    public ParentController(BookingService bookingService, 
                            OfferingRepository offeringRepository, 
                            BookingRepository bookingRepository,
                            SessionRepository sessionRepository) {
        this.bookingService = bookingService;
        this.offeringRepository = offeringRepository;
        this.bookingRepository = bookingRepository;
        this.sessionRepository = sessionRepository;
    }

    // Endpoint 1: Book an entire offering container
    @PostMapping("/{parentId}/bookings/{offeringId}")
    public ResponseEntity<Booking> bookOffering(@PathVariable String parentId, @PathVariable String offeringId) {
        Booking booking = bookingService.bookOffering(parentId, offeringId);
        return ResponseEntity.ok(booking);
    }
    
 // 💡 ADD THIS METHOD TO FIX THE 404 ERROR FOR SINGLE OFFERINGS
    @GetMapping("/offerings/{offeringId}/sessions")
    public ResponseEntity<List<com.platform.booking.dto.SessionResponseDTO>> getSessionsInLocalTimezone(
            @PathVariable String offeringId,
            @RequestParam(defaultValue = "UTC") String timezoneId) {
        
        // 1. Fetch the target sessions belonging to this specific offering container
        List<Session> sessions = sessionRepository.findByOfferingId(offeringId);
        
      
        List<com.platform.booking.dto.SessionResponseDTO> response = sessions.stream()
                .map(s -> new com.platform.booking.dto.SessionResponseDTO(
                        s.getId(),
                        offeringId,
                        s.getStartTime(),
                        s.getEndTime(),
                        timezoneId))
                .collect(Collectors.toList());

                
        return ResponseEntity.ok(response);
    }


    // Endpoint 2: Unified list that applies dynamic localized zone shifts to parents
    @GetMapping("/offerings/available")
    public ResponseEntity<List<AvailableOfferingResponseDTO>> getAvailableOfferings(
            @RequestParam(defaultValue = "UTC") String timezoneId) { 
        
        List<Offering> availableOfferings = offeringRepository.findAll().stream()
                .filter(o -> o.getBookedCount() < o.getCapacity())
                .collect(Collectors.toList());

        List<AvailableOfferingResponseDTO> response = availableOfferings.stream().map(o -> {
            List<SessionResponseDTO> localizedSessions = o.getSessions().stream()
                    .map(s -> new SessionResponseDTO(
                            s.getId(), o.getId(), s.getStartTime(), s.getEndTime(), timezoneId))
                    .collect(Collectors.toList());

            return new AvailableOfferingResponseDTO(
                    o.getId(), o.getCourseId(), o.getTeacherId(), o.getTitle(), o.getCapacity(), o.getBookedCount(), localizedSessions);
        }).collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    // Endpoint 3: View bookings registered to a parent account
    @GetMapping("/{parentId}/bookings")
    public ResponseEntity<List<Booking>> getBookings(@PathVariable String parentId) {
        List<Booking> parentBookings = bookingRepository.findByParentId(parentId);
        return ResponseEntity.ok(parentBookings);
    }
}
