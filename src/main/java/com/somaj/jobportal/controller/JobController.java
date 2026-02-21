package com.somaj.jobportal.controller;

import com.somaj.jobportal.entity.Job;
import com.somaj.jobportal.service.JobService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {

    private final JobService service;

    public JobController(JobService service) {
        this.service = service;
    }

    // ADMIN only
    @PostMapping
    public Job addJob(@RequestBody Job job) {
        return service.addJob(job);
    }

    // ALL authenticated users
    @GetMapping
    public List<Job> getJobs() {
        return service.getAllJobs();
    }

    // ADMIN only
    @DeleteMapping("/{id}")
    public String deleteJob(@PathVariable Long id) {
        service.deleteJob(id);
        return "Job deleted successfully";
    }
}
