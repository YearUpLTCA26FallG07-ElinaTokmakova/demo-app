package com.pluralsight.demo.internship.controller;

import com.pluralsight.demo.internship.model.Candidate;
import com.pluralsight.demo.internship.service.CandidateService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Controllers is an http/web layer. Handles incoming http requests, extracts query parameters
// Doesn't contain business or filtering logic
@RestController
@RequestMapping("/api/candidates")
@CrossOrigin(origins = "*")
public class CandidateController {

    private final CandidateService candidateService;

    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    @GetMapping
    public ResponseEntity<List<Candidate>> getAllCandidates(
            // Tells Spring to look for a query parameter called fieldOfStudy in the url, but not to throw an error if it's missing
            @RequestParam(required = false) String fieldOfStudy,
            @RequestParam(required = false) String name) {

        List<Candidate> candidates;

        // Decide which service method to call
        if (fieldOfStudy != null && !fieldOfStudy.isBlank()) {
            candidates = candidateService.getCandidatesByFieldOfStudy(fieldOfStudy);
        } else if (name != null && !name.isBlank()){
            candidates = candidateService.getCandidatesByName(name);
        } else {
            candidates = candidateService.getAllCandidates();
        }

        return ResponseEntity.ok(candidates);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Candidate> getCandidateById(@PathVariable Long id) {
        Candidate candidate = candidateService.getCandidateById(id);
        return ResponseEntity.ok(candidate);
    }

    @GetMapping("/search/name/{name}")
    public ResponseEntity<List<Candidate>> searchByName(@PathVariable String name) {
        // Call the service and return the result
        List<Candidate> results = candidateService.getCandidatesByName(name);
        return ResponseEntity.ok(results);
    }

    @GetMapping("/search/email/{email}")
    public ResponseEntity<List<Candidate>> searchByEmail(@PathVariable String email) {
        // Call the service and return the result
        List<Candidate> results = candidateService.getCandidatesByEmail(email);
        return ResponseEntity.ok(results);
    }

    @PostMapping
    public ResponseEntity<Candidate> createCandidate(@RequestBody Candidate candidate) {
        // Same flaw: returns 200 instead of 201
        Candidate created = candidateService.createCandidate(candidate);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Candidate> updateCandidate(
            @PathVariable Long id,
            @RequestBody Candidate candidate) {
        Candidate updated = candidateService.updateCandidate(id, candidate);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCandidate(@PathVariable Long id) {
        candidateService.deleteCandidate(id);
        return ResponseEntity.noContent().build();
    }
}
