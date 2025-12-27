package com.examly.springapp.service;

import com.examly.springapp.model.InterviewFeedback;
import com.examly.springapp.model.JobApplication;
import com.examly.springapp.repository.InterviewFeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InterviewFeedbackServiceImpl implements InterviewFeedbackService {

    @Autowired
    private InterviewFeedbackRepository repository;

    @Override
    public InterviewFeedback addFeedback(InterviewFeedback feedback) {
        return repository.save(feedback);
    }

    @Override
    public List<InterviewFeedback> getAllFeedbacks() {
        return repository.findAll();
    }

    @Override
    public InterviewFeedback getFeedbackById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Feedback not found with id " + id));
    }

    @Override
    public InterviewFeedback updateFeedback(Long id, InterviewFeedback feedback) {
        InterviewFeedback existing = getFeedbackById(id);
        existing.setContent(feedback.getContent());
        existing.setIsInternal(feedback.getIsInternal());
        existing.setInterviewRound(feedback.getInterviewRound());
        if (feedback.getUser() != null) {
            existing.setUser(feedback.getUser());
        }
        // Don't update jobApplication if it's not provided in the request
        return repository.save(existing);
    }

    @Override
    public List<InterviewFeedback> getFeedbacksByJobApplication(JobApplication jobApplication) {
        return repository.findByJobApplication(jobApplication);
    }

    @Override
    public List<InterviewFeedback> getFeedbacksByJobApplicationId(Long jobApplicationId) {
        return repository.findByJobApplicationApplicationId(jobApplicationId);
    }
}
