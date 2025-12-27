package com.examly.springapp.service;

import com.examly.springapp.model.JobApplication;
import com.examly.springapp.repository.JobApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JobApplicationServiceImpl implements JobApplicationService {

    @Autowired
    private JobApplicationRepository repository;

    @Override
    public JobApplication addJobApplication(JobApplication jobApplication) {
        return repository.save(jobApplication);
    }

    @Override
    public List<JobApplication> getAllJobApplications() {
        return repository.findAll();
    }

    @Override
    public JobApplication getJobApplicationById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job application not found"));
    }

    @Override
    public JobApplication updateJobApplication(Long id, JobApplication jobApplication) {
        JobApplication existing = getJobApplicationById(id);
        existing.setCoverLetter(jobApplication.getCoverLetter());
        existing.setResumeUrl(jobApplication.getResumeUrl());
        existing.setStatus(jobApplication.getStatus());
        existing.setPriority(jobApplication.getPriority());
        return repository.save(existing);
    }

    @Override
    public void deleteJobApplication(Long id) {
        repository.deleteById(id);
    }
}
