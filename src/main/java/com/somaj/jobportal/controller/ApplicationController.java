package com.somaj.jobportal.controller;

import com.somaj.jobportal.dto.ApplicationResponseDTO;
import com.somaj.jobportal.entity.Application;
import com.somaj.jobportal.entity.ApplicationStatus;
import com.somaj.jobportal.service.ApplicationService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    private final ApplicationService service;

    public ApplicationController(ApplicationService service) {
        this.service = service;
    }

    // USER applies
    @PostMapping("/{jobId}")
    public String apply(@PathVariable Long jobId,
                        Authentication authentication) {

        String email = authentication.getName();
        return service.applyJob(jobId, email);
    }

    // ADMIN views applicants for a job
    @GetMapping("/job/{jobId}")
    public List<ApplicationResponseDTO> viewApplicants(@PathVariable Long jobId) {
        return service.getApplicants(jobId);
    }

    // ADMIN updates application status
    @PutMapping("/{applicationId}/status")
    public String updateStatus(@PathVariable Long applicationId,
                               @RequestParam ApplicationStatus status) {

        return service.updateStatus(applicationId, status);
    }
}
