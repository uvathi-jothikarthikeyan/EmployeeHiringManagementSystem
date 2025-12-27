package com.examly.springapp.service;

import com.examly.springapp.model.InterviewFeedback;
import com.examly.springapp.model.JobApplication;

import java.util.List;

public interface InterviewFeedbackService {

    InterviewFeedback addFeedback(InterviewFeedback feedback);

    List<InterviewFeedback> getAllFeedbacks();

    InterviewFeedback getFeedbackById(Long id);

    InterviewFeedback updateFeedback(Long id, InterviewFeedback feedback);

    List<InterviewFeedback> getFeedbacksByJobApplication(JobApplication jobApplication);
    
    List<InterviewFeedback> getFeedbacksByJobApplicationId(Long jobApplicationId);
}
