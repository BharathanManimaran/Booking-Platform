package com.platform.booking.entity;

import jakarta.persistence.*;
import java.time.Instant;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "bookings")
public class Booking {
	@Id
	private String id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "offering_id", nullable = false)
	@JsonIgnoreProperties({ "sessions", "hibernateLazyInitializer", "handler" }) // <-- Update this line
	private Offering offering;

	@Column(name = "parent_id", nullable = false)
	private String parentId;

	@Column(name = "booked_at", nullable = false)
	private Instant bookedAt;

	// --- Constructors ---
	public Booking() {
	}

	public Booking(String id, Offering offering, String parentId, Instant bookedAt) {
		this.id = id;
		this.offering = offering;
		this.parentId = parentId;
		this.bookedAt = bookedAt;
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

	public String getParentId() {
		return parentId;
	}

	public void setParentId(String parentId) {
		this.parentId = parentId;
	}

	public Instant getBookedAt() {
		return bookedAt;
	}

	public void setBookedAt(Instant bookedAt) {
		this.bookedAt = bookedAt;
	}
}
