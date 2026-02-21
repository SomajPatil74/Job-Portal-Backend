package com.somaj.jobportal.dto;

import com.somaj.jobportal.entity.ApplicationStatus;

public class ApplicationResponseDTO {

    private Long applicationId;
    private String jobTitle;
    private String company;
    private ApplicationStatus status;
    private UserDTO user;

    public ApplicationResponseDTO(Long applicationId,
                                  String jobTitle,
                                  String company,
                                  ApplicationStatus status,
                                  UserDTO user) {
        this.applicationId = applicationId;
        this.jobTitle = jobTitle;
        this.company = company;
        this.status = status;
        this.user = user;
    }

    public Long getApplicationId() { return applicationId; }
    public String getJobTitle() { return jobTitle; }
    public String getCompany() { return company; }
    public ApplicationStatus getStatus() { return status; }
    public UserDTO getUser() { return user; }
}
