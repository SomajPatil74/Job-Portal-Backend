package com.somaj.jobportal.service;

import com.somaj.jobportal.dto.ApplicationResponseDTO;
import com.somaj.jobportal.dto.UserDTO;
import com.somaj.jobportal.entity.*;
import com.somaj.jobportal.exception.ResourceNotFoundException;
import com.somaj.jobportal.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepo;
    private final UserRepository userRepo;
    private final JobRepository jobRepo;

    public ApplicationService(ApplicationRepository applicationRepo,
                              UserRepository userRepo,
                              JobRepository jobRepo) {
        this.applicationRepo = applicationRepo;
        this.userRepo = userRepo;
        this.jobRepo = jobRepo;
    }

    // USER applies
    public String applyJob(Long jobId, String userEmail) {

        User user = userRepo.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Job job = jobRepo.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found"));

        // Duplicate check
        if (applicationRepo.findByUserAndJob(user, job).isPresent()) {
            return "You have already applied for this job";
        }

        Application application = new Application(user, job);
        applicationRepo.save(application);

        return "Applied successfully";
    }

    // ADMIN view applicants
    public List<ApplicationResponseDTO> getApplicants(Long jobId) {

        Job job = jobRepo.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found"));

        List<Application> applications = applicationRepo.findByJob(job);

        return applications.stream().map(app -> {

            User user = app.getUser();

            UserDTO userDTO = new UserDTO(
                    user.getId(),
                    user.getName(),
                    user.getEmail(),
                    user.getRole().name()
            );

            return new ApplicationResponseDTO(
                    app.getId(),
                    app.getJob().getTitle(),
                    app.getJob().getCompany(),
                    app.getStatus(),
                    userDTO
            );
        }).toList();
    }

    // Update application status
    public String updateStatus(Long applicationId, ApplicationStatus status) {

        Application application = applicationRepo.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        application.setStatus(status);
        applicationRepo.save(application);

        return "Application status updated to " + status;
    }
}
