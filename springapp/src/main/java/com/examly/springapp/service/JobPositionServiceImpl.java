package com.examly.springapp.service;

import com.examly.springapp.model.JobPosition;
import com.examly.springapp.repository.JobPositionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JobPositionServiceImpl implements JobPositionService {

    @Autowired
    private JobPositionRepository repository;

    @Override
    public JobPosition addJobPosition(JobPosition jobPosition) {
        return repository.save(jobPosition);
    }

    @Override
    public List<JobPosition> getAllJobPositions() {
        return repository.findAll();
    }

    @Override
    public JobPosition getJobPositionById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("JobPosition not found"));
    }

    @Override
    public JobPosition updateJobPosition(Long id, JobPosition jobPosition) {
        JobPosition existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("JobPosition not found"));
        existing.setPositionTitle(jobPosition.getPositionTitle());
        existing.setDescription(jobPosition.getDescription());
        existing.setLocation(jobPosition.getLocation());
        existing.setExperienceRequired(jobPosition.getExperienceRequired());
        existing.setOpenings(jobPosition.getOpenings());
        return repository.save(existing);
    }

    @Override
    public List<JobPosition> searchJobPositions(String keyword) {
        return repository.findByPositionTitleContainingIgnoreCase(keyword);
    }
}
