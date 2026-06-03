package com.platform.booking.controller;

import com.platform.booking.dto.CreateSessionRequest;
import com.platform.booking.entity.Offering;
import com.platform.booking.entity.Session;
import com.platform.booking.repository.OfferingRepository;
import com.platform.booking.repository.SessionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/teachers")
public class TeacherController {

	private final OfferingRepository offeringRepository;
	private final SessionRepository sessionRepository;

	public TeacherController(OfferingRepository offeringRepository, SessionRepository sessionRepository) {
		this.offeringRepository = offeringRepository;
		this.sessionRepository = sessionRepository;
	}

	// Endpoint: POST /api/teachers/offerings
	@PostMapping("/offerings")
	public ResponseEntity<Offering> createOffering(@RequestBody Offering offering) {
		Offering savedOffering = offeringRepository.save(offering);
		return ResponseEntity.ok(savedOffering);
	}

	// Endpoint: POST /api/teachers/offerings/{offeringId}/sessions
	@PostMapping("/offerings/{offeringId}/sessions")
	public ResponseEntity<List<Session>> addSessions(@PathVariable String offeringId, @RequestParam String teacherId,
			@RequestBody List<CreateSessionRequest> sessionRequests) {

		Offering offering = offeringRepository.findById(offeringId)
				.orElseThrow(() -> new RuntimeException("Offering batch not found"));

		List<Session> savedSessions = new ArrayList<>();

		for (CreateSessionRequest request : sessionRequests) {
			Session session = new Session();
			session.setId(UUID.randomUUID().toString());
			session.setOffering(offering);
			session.setTeacherId(teacherId);
			session.setStartTime(request.getStartInstant());
			session.setEndTime(request.getEndInstant());

			savedSessions.add(sessionRepository.save(session));
		}

		return ResponseEntity.ok(savedSessions);
	}

	// Endpoint: GET /api/teachers/{teacherId}/offerings
	@GetMapping("/{teacherId}/offerings")
	public ResponseEntity<List<Offering>> getTeacherOfferings(@PathVariable String teacherId) {
		// Requires a custom finder method in your OfferingRepository if not already
		// present
		List<Offering> offerings = offeringRepository.findByTeacherId(teacherId);
		return ResponseEntity.ok(offerings);
	}

}
