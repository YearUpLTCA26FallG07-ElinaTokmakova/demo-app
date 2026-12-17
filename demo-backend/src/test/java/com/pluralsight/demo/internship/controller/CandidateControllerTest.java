package com.pluralsight.demo.internship.controller;

import com.pluralsight.demo.internship.model.Candidate;
import com.pluralsight.demo.internship.model.Internship;
import com.pluralsight.demo.internship.service.CandidateService;
import com.pluralsight.demo.internship.service.InternshipService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CandidateController.class)
class CandidateControllerTest {

    @Autowired
    private MockMvc mockMvc;  // Simulates HTTP requests

    @MockitoBean
    private CandidateService candidateService;  // Fake service

    @Test
    void getAllCandidates_shouldReturnListOfVisibleCandidates() throws Exception {
        // ARRANGE: Set up test data
        Candidate candidate1 = new Candidate("Jason", "jason@gmail.com", "Computer Science");
        candidate1.setVisible(true);

        Candidate candidate2 = new Candidate("Kate", "kate@gmail.com", "Data Science");
        candidate2.setVisible(false);

        List<Candidate> candidates = Arrays.asList(candidate1, candidate2);

        // Tell mock service what to return
        when(candidateService.getAllCandidates()).thenReturn(candidates);

        // ACT & ASSERT: Make request and verify response
        mockMvc.perform(get("/api/candidates")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())  // 200 OK
                .andExpect(jsonPath("$[0].name").value("Jason"))
                .andExpect(jsonPath("$[0].email").value("jason@gmail.com"))
                .andExpect(jsonPath("$[0].fieldOfStudy").value("Computer Science"))
                .andExpect(jsonPath("$.length()").value(1));  // 1 item
    }

    @Test
    void getAllCandidates_shouldReturnEmptyListWhenNoVisibleCandidatesExist() throws Exception {
        // ARRANGE: Set up test data
        Candidate candidate1 = new Candidate("Jason", "jason@gmail.com", "Computer Science");
        candidate1.setVisible(false);

        Candidate candidate2 = new Candidate("Kate", "kate@gmail.com", "Data Science");
        candidate2.setVisible(false);

        List<Candidate> candidates = Arrays.asList(candidate1, candidate2);

        // Tell mock service what to return
        when(candidateService.getAllCandidates()).thenReturn(Collections.emptyList());

        // ACT & ASSERT: Make request and verify response
        mockMvc.perform(get("/api/candidates")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())  // 200 OK
                .andExpect(jsonPath("$.length()").value(0));  // no items
    }

    // void createCandidate_shouldReturnCreatedCandidate() throws Exception

    // void deleteCandidate_shouldReturnNoContentStatus204() throws Exception

    // void updateCandidate_shouldReturnUpdatedCandidateAndStatus200() throws Exception

}