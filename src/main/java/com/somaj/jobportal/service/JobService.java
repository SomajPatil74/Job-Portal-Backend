package com.somaj.jobportal.service;

import com.somaj.jobportal.entity.Job;
import com.somaj.jobportal.repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {
    private final JobRepository repo;

    public JobService(JobRepository repo) {
        this.repo = repo;
    }

    public Job addJob(Job job) {
        return repo.save(job);
    }

    public List<Job> getAllJobs() {
        return repo.findAll();
    }

    public void deleteJob(Long id) {
        repo.deleteById(id);
    }
}
