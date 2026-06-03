package com.platform.booking.repository;

import com.platform.booking.entity.Session;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.Instant;
import java.util.List;

public interface SessionRepository extends JpaRepository<Session, String> {
    
    List<Session> findByOfferingId(String offeringId);

    // Dynamic conflict detection: checks if a parent's booked offerings overlap with new session slots
    @Query("SELECT COUNT(s) FROM Session s " +
           "JOIN Booking b ON s.offering.id = b.offering.id " +
           "WHERE b.parentId = :parentId " +
           "AND s.startTime < :endTime " +
           "AND s.endTime > :startTime")
    long countOverlappingSessions(@Param("parentId") String parentId, 
                                 @Param("startTime") Instant startTime, 
                                 @Param("endTime") Instant endTime);
}
