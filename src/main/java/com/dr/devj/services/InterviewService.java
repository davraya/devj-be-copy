package com.dr.devj.services;

import com.dr.devj.models.Interview;
import com.dr.devj.models.InterviewStatus;
import com.dr.devj.models.User;
import com.dr.devj.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InterviewService {

    private final UserRepository userRepository;

    @Autowired
    public InterviewService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Add Interview
    public Interview addInterview(String userId, String position, String company,
                                  String status, String interviewer, String notes) {
        Optional<User> optionalUser = userRepository.findById(userId);
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            Interview newInterview = new Interview();
            newInterview.setPosition(position);
            newInterview.setCompany(company);
            InterviewStatus enumStatus = InterviewStatus.valueOf(status);
            newInterview.setStatus(enumStatus);

            newInterview.setInterviewer(interviewer);
            newInterview.setNotes(notes);

            user.getInterviews().add(newInterview);
            userRepository.save(user);
            return newInterview;
        }
        throw new RuntimeException("User not found with ID: " + userId);
    }

    // Edit Interview
    public Interview editInterview(String userId, String interviewId,
                                   String position, String company,
                                   InterviewStatus status,
                                   String interviewer, String notes) {
        Optional<User> optionalUser = userRepository.findById(userId);
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();

            Optional<Interview> optionalInterview = user.getInterviews().stream()
                    .filter(interview -> interview.getId().equals(interviewId))
                    .findFirst();

            if (optionalInterview.isPresent()) {
                Interview interview = optionalInterview.get();

                if (position != null) interview.setPosition(position);
                if (company != null) interview.setCompany(company);
                if (status != null) interview.setStatus(status);
                if (interviewer != null) interview.setInterviewer(interviewer);
                if (notes != null) interview.setNotes(notes);

                userRepository.save(user);
                return interview;
            } else {
                throw new RuntimeException("Interview not found with ID: " + interviewId);
            }
        }
        throw new RuntimeException("User not found with ID: " + userId);
    }

    // Delete Interview
    public void deleteInterview(String userId, String interviewId) {
        Optional<User> optionalUser = userRepository.findById(userId);
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();

            boolean removed = user.getInterviews()
                    .removeIf(interview -> interview.getId().equals(interviewId));

            if (removed) {
                userRepository.save(user);
                return;
            } else {
                throw new RuntimeException("Interview not found with ID: " + interviewId);
            }
        }
        throw new RuntimeException("User not found with ID: " + userId);
    }

    // ✅ Get all Interviews for a user
    public List<Interview> getUserInterviews(String userId) {
        Optional<User> optionalUser = userRepository.findById(userId);
        if (optionalUser.isPresent()) {
            return (List<Interview>) optionalUser.get().getInterviews();
        }
        throw new RuntimeException("User not found with ID: " + userId);
    }

    // ✅ Get single Interview by ID
    public Interview getInterviewById(String userId, String interviewId) {
        Optional<User> optionalUser = userRepository.findById(userId);
        if (optionalUser.isPresent()) {
            return optionalUser.get().getInterviews().stream()
                    .filter(interview -> interview.getId().equals(interviewId))
                    .findFirst()
                    .orElseThrow(() -> new RuntimeException("Interview not found with ID: " + interviewId));
        }
        throw new RuntimeException("User not found with ID: " + userId);
    }
}
