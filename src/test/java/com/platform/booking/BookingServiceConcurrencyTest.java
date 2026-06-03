package com.platform.booking;

import com.platform.booking.entity.Course;
import com.platform.booking.entity.Offering;
import com.platform.booking.entity.Session;
import com.platform.booking.repository.CourseRepository;
import com.platform.booking.repository.OfferingRepository;
import com.platform.booking.repository.SessionRepository;
import com.platform.booking.service.BookingService;
import com.platform.booking.repository.BookingRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.Instant;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class BookingServiceConcurrencyTest {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private OfferingRepository offeringRepository;

    @Autowired
    private SessionRepository sessionRepository;

    @Autowired
    private BookingRepository bookingRepository;

    private String targetOfferingId;

    @BeforeEach
    public void setupInventoryData() {
        bookingRepository.deleteAll();
        sessionRepository.deleteAll();
        offeringRepository.deleteAll();
        courseRepository.deleteAll();

        // 1. Create a core course
        Course course = new Course("course-java", "Advanced Java", "Core programming class");
        courseRepository.save(course);

        // 2. Create a batch offering container with ONLY 1 capacity slot
        targetOfferingId = "batch-lock-test-" + UUID.randomUUID().toString().substring(0,8);
        Offering offering = new Offering(targetOfferingId, "course-java", "teacher-sam", "Java Concurrency", 1, 0);
        offeringRepository.save(offering);

        // 3. Attach a live active calendar session to avoid initialization checks
        Session session = new Session(UUID.randomUUID().toString(), offering, "teacher-sam", Instant.now().plusSeconds(3600), Instant.now().plusSeconds(7200));
        sessionRepository.save(session);
    }

    @Test
    public void verifyPessimisticWriteLockPreventsOverbookingUnderHighLoad() throws InterruptedException {
        int simulatedTotalParentsCount = 10;
        ExecutorService threadExecutor = Executors.newFixedThreadPool(simulatedTotalParentsCount);
        CountDownLatch gateBarrierLatch = new CountDownLatch(1);
        CountDownLatch executionTrackerLatch = new CountDownLatch(simulatedTotalParentsCount);

        AtomicInteger verifiedSuccessfulCheckouts = new AtomicInteger(0);
        AtomicInteger verifiedRejectedCheckouts = new AtomicInteger(0);

        for (int i = 0; i < simulatedTotalParentsCount; i++) {
            final String distinctParentId = "parent-id-user-" + i;
            threadExecutor.submit(() -> {
                try {
                    gateBarrierLatch.await(); // Synchronizes execution thread starts
                    bookingService.bookOffering(distinctParentId, targetOfferingId);
                    verifiedSuccessfulCheckouts.incrementAndGet();
                } catch (Exception ex) {
                    verifiedRejectedCheckouts.incrementAndGet();
                } finally {
                    executionTrackerLatch.countDown();
                }
            });
        }

        gateBarrierLatch.countDown(); // Release the gate barrier
        executionTrackerLatch.await(); // Hold main execution thread till pool completes checkout runs
        threadExecutor.shutdown();

        // Refresh entity view from target repository layer
        Offering updatedOfferingState = offeringRepository.findById(targetOfferingId).orElseThrow();

        // Verify metrics match inventory constraints perfectly under distributed stress
        assertEquals(1, updatedOfferingState.getBookedCount(), "The database capacity bounds oversold!");
        assertEquals(1, verifiedSuccessfulCheckouts.get(), "Only exactly one parent checkout loop must execute!");
        assertEquals(9, verifiedRejectedCheckouts.get(), "Remaining overlapping attempts must bounce!");
    }
}
