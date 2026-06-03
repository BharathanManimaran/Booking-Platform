package com.platform.booking.repository;

import com.platform.booking.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, String> {
    // Inherits all standard CRUD operations for the Course entity
}
