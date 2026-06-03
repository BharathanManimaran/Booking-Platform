package com.platform.booking.service;

import com.platform.booking.entity.Booking;
import com.platform.booking.entity.Offering;
import com.platform.booking.entity.Session;
import com.platform.booking.exception.BookingException;
import com.platform.booking.repository.BookingRepository;
import com.platform.booking.repository.OfferingRepository;
import com.platform.booking.repository.SessionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class BookingService {

    private final OfferingRepository offeringRepository;
    private final SessionRepository sessionRepository;
    private final BookingRepository bookingRepository;

    public BookingService(OfferingRepository offeringRepository, 
                          SessionRepository sessionRepository, 
                          BookingRepository bookingRepository) {
        this.offeringRepository = offeringRepository;
        this.sessionRepository = sessionRepository;
        this.bookingRepository = bookingRepository;
    }

    @Transactional
    public Booking bookOffering(String parentId, String offeringId) {
        // 1. Prevent duplicate bookings upfront
        if (bookingRepository.existsByParentIdAndOfferingId(parentId, offeringId)) {
            throw new BookingException("You have already booked this offering.");
        }

        // 2. Lock the offering record row to serialize parallel ticket purchases
        Offering offering = offeringRepository.findByIdWithLock(offeringId)
                .orElseThrow(() -> new BookingException("Offering not found."));

        // 3. Validate seat availability
        if (offering.getBookedCount() >= offering.getCapacity()) {
            throw new BookingException("Class offering batch is completely full.");
        }

        // 4. Fetch target sessions to inspect timezone conflict matrices
        List<Session> prospectiveSessions = sessionRepository.findByOfferingId(offeringId);
        if (prospectiveSessions.isEmpty()) {
            throw new BookingException("Cannot book an offering without scheduled sessions.");
        }

        // 5. Cross-verify overlaps against the parent's entire schedule
        for (Session session : prospectiveSessions) {
            long overlaps = sessionRepository.countOverlappingSessions(
                    parentId, session.getStartTime(), session.getEndTime()
            );
            if (overlaps > 0) {
                throw new BookingException("Schedule conflict detected with your existing bookings.");
            }
        }

        // 6. Persist booking and increment count
        offering.setBookedCount(offering.getBookedCount() + 1);
        offeringRepository.save(offering);

        // 7. Instantiate and configure the new booking token
        Booking booking = new Booking();
        booking.setId(UUID.randomUUID().toString());
        booking.setOffering(offering);
        booking.setParentId(parentId);
        booking.setBookedAt(Instant.now());

        // 8. Save to database and RETURN the final result to fix the compilation error
        return bookingRepository.save(booking);
    }
}
