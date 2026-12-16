package com.pluralsight.demo.internship.service;

import com.pluralsight.demo.internship.model.Candidate;
import com.pluralsight.demo.internship.repository.CandidateRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

// Service is a business logic layer.
// Decides how candidates are retrieved, filtered, and combined
// Delegates data access to the repository.
@Service
public class CandidateService {

    private final CandidateRepository candidateRepository;

    @Value("${candidates.visible-by-default}")
    private boolean visibleByDefault;

    public CandidateService(CandidateRepository candidateRepository,
                            @Value("${candidates.visible-by-default:false}") boolean visibleByDefault) {
        this.candidateRepository = candidateRepository;
        this.visibleByDefault = visibleByDefault;
    }

    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll().stream()
                .filter(Candidate::isVisible)
                .collect(Collectors.toList());
    }

    public List<Candidate> getCandidatesByFieldOfStudy(String fieldOfStudy) {
        return candidateRepository.findAll().stream() // Get all candidates from the database
                // .stream() lets us use java stream API to filter the list
                .filter(Candidate::isVisible)
                .filter(c -> c.getFieldOfStudy() != null &&
                        c.getFieldOfStudy().toLowerCase().contains(fieldOfStudy.toLowerCase()))
                .collect(Collectors.toList()); // Turns the filtered stream back into a list
    }

    public List<Candidate> getCandidatesByName(String name) {
        return candidateRepository.findAll().stream() // Get all candidates from the database
                // .stream() lets us use java stream API to filter the list
                .filter(Candidate::isVisible)
                .filter(c -> c.getName() != null &&
                        c.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList()); // Turns the filtered stream back into a list
    }

    public List<Candidate> getCandidatesByEmail(String email) {
        return candidateRepository.findAll().stream() // Get all candidates from the database
                // .stream() lets us use java stream API to filter the list
                .filter(Candidate::isVisible)
                .filter(c -> c.getEmail() != null &&
                        c.getEmail().toLowerCase().contains(email.toLowerCase()))
                .collect(Collectors.toList()); // Turns the filtered stream back into a list
    }

    public Candidate getCandidateById(Long id) {
        // Same flaw as InternshipService for consistency
        return candidateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Candidate not found with id: " + id));
    }

    public Candidate createCandidate(Candidate candidate) {
        candidate.setRegisteredAt(LocalDateTime.now());
        candidate.setVisible(visibleByDefault);
        return candidateRepository.save(candidate);
    }

    public Candidate updateCandidate(Long id, Candidate updatedCandidate) {
        Candidate existing = getCandidateById(id);
        existing.setName(updatedCandidate.getName());
        existing.setEmail(updatedCandidate.getEmail());
        existing.setFieldOfStudy(updatedCandidate.getFieldOfStudy());
        return candidateRepository.save(existing);
    }

    public void deleteCandidate(Long id) {
        candidateRepository.deleteById(id);
    }
}
