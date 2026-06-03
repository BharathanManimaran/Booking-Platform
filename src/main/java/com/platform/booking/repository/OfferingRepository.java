package com.platform.booking.repository;

import com.platform.booking.entity.Offering;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface OfferingRepository extends JpaRepository<Offering, String> {
    
    // Pessimistic Write Lock prevents race conditions during booking capacity updates
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT o FROM Offering o WHERE o.id = :id")
    Optional<Offering> findByIdWithLock(@Param("id") String id);

    // 💡 ADD THIS LINE TO FIX THE COMPILATION ERROR
    List<Offering> findByTeacherId(String teacherId);
}
