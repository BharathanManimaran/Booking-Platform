package com.platform.booking.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;


@Entity
@Table(name = "offerings")
public class Offering {
    @Id
    private String id;
    
    @Column(name = "course_id", nullable = false)
    private String courseId;
    
    @Column(name = "teacher_id", nullable = false)
    private String teacherId;
    
    private String title;
    private int capacity;
    
    @Column(name = "booked_count")
    private int bookedCount;


 // 1. Initialize the collection as a new ArrayList right at declaration
    @OneToMany(mappedBy = "offering", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnoreProperties("offering")
    private List<Session> sessions = new ArrayList<>(); // <-- Change this line

   
    // --- Constructors ---
    public Offering() {
        this.sessions = new ArrayList<>();
    }


   

    public Offering(String id, String courseId, String teacherId, String title, int capacity, int bookedCount) {
        this.id = id;
        this.courseId = courseId;
        this.teacherId = teacherId;
        this.title = title;
        this.capacity = capacity;
        this.bookedCount = bookedCount;
    }

    // --- Explicit Getters and Setters ---
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(String teacherId) {
        this.teacherId = teacherId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getBookedCount() {
        return bookedCount;
    }

    public void setBookedCount(int bookedCount) {
        this.bookedCount = bookedCount;
    }

    public List<Session> getSessions() {
        return sessions;
    }

    public void setSessions(List<Session> sessions) {
        this.sessions = sessions;
    }
}
