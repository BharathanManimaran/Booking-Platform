package com.platform.booking.entity;

import jakarta.persistence.*;
import java.time.Instant;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;


@Entity
@Table(name = "sessions")
public class Session {
    @Id
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "offering_id", nullable = false)
    @JsonIgnoreProperties("sessions") // <-- Add this line
    private Offering offering;

    @Column(name = "teacher_id", nullable = false)
    private String teacherId;

    @Column(name = "start_time", nullable = false)
    private Instant startTime;

    @Column(name = "end_time", nullable = false)
    private Instant endTime;

    // --- Constructors ---
    public Session() {}

    public Session(String id, Offering offering, String teacherId, Instant startTime, Instant endTime) {
        this.id = id;
        this.offering = offering;
        this.teacherId = teacherId;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    // --- Getters and Setters ---
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Offering getOffering() {
        return offering;
    }

    public void setOffering(Offering offering) {
        this.offering = offering;
    }

    public String getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(String teacherId) {
        this.teacherId = teacherId;
    }

    public Instant getStartTime() {
        return startTime;
    }

    public void setStartTime(Instant startTime) {
        this.startTime = startTime;
    }

    public Instant getEndTime() {
        return endTime;
    }

    public void setEndTime(Instant endTime) {
        this.endTime = endTime;
    }
}
