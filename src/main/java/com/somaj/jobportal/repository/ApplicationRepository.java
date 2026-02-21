package com.somaj.jobportal.repository;

import com.somaj.jobportal.entity.Application;
import com.somaj.jobportal.entity.User;
import com.somaj.jobportal.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

    Optional<Application> findByUserAndJob(User user, Job job);

    List<Application> findByJob(Job job);
}
