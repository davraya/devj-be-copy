package com.dr.devj.controllers;

import com.dr.devj.models.Interview;
import com.dr.devj.models.InterviewStatus;
import com.dr.devj.services.InterviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interviews")
public class InterviewController {

    private final InterviewService interviewService;

    @Autowired
    public InterviewController(InterviewService interviewService) {
        this.interviewService = interviewService;
    }

    // Add Interview
    @PatchMapping("/{userId}/add")
    public Interview addInterview(
            @PathVariable String userId,
            @RequestParam String position,
            @RequestParam String company,
            @RequestParam String status,
            @RequestParam String interviewer,
            @RequestParam String notes
    ) {
        return interviewService.addInterview(userId, position, company, status, interviewer, notes);
    }

    // Edit Interview
    @PatchMapping("/{userId}/{interviewId}/edit")
    public Interview editInterview(
            @PathVariable String userId,
            @PathVariable String interviewId,
            @RequestParam(required = false) String position,
            @RequestParam(required = false) String company,
            @RequestParam(required = false) InterviewStatus status,
            @RequestParam(required = false) String interviewer,
            @RequestParam(required = false) String notes
    ) {
        return interviewService.editInterview(userId, interviewId, position, company, status, interviewer, notes);
    }

    // Delete Interview
    @DeleteMapping("/{userId}/{interviewId}/delete")
    public void deleteInterview(
            @PathVariable String userId,
            @PathVariable String interviewId
    ) {
        interviewService.deleteInterview(userId, interviewId);
    }

    // Get all Interviews for a user
    @GetMapping("/{userId}")
    public List<Interview> getUserInterviews(
            @PathVariable String userId
    ) {
        return interviewService.getUserInterviews(userId);
    }

    // Get single Interview by ID
    @GetMapping("/{userId}/{interviewId}")
    public Interview getInterviewById(
            @PathVariable String userId,
            @PathVariable String interviewId
    ) {
        return interviewService.getInterviewById(userId, interviewId);
    }
}
