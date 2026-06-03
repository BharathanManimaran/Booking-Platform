package com.platform.booking.repository;

import com.platform.booking.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, String> {
    List<Booking> findByParentId(String parentId);
    boolean existsByParentIdAndOfferingId(String parentId, String offeringId);
}
