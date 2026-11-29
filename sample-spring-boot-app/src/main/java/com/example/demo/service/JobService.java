package com.example.demo.service;

import com.example.demo.dto.JobDto;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Job;
import com.example.demo.repository.JobRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class JobService {

    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public Job createJob(JobDto dto) {
        Job job = new Job(
            dto.title(),
            dto.company(),
            dto.location(),
            dto.salary(),
            dto.experience(),
            dto.skills(),
            dto.description(),
            dto.originalUrl()
        );
        return jobRepository.save(job);
    }

    @Transactional(readOnly = true)
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Job getJobById(Long id) {
        return jobRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<Job> searchJobs(String query) {
        if (query == null || query.isBlank()) {
            return jobRepository.findAll();
        }
        return jobRepository.findByTitleContainingIgnoreCase(query.trim());
    }
}
