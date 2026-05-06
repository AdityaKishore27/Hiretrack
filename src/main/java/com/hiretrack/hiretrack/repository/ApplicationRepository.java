package com.hiretrack.hiretrack.repository;

import com.hiretrack.hiretrack.entity.Application;
import com.hiretrack.hiretrack.entity.Job;
import com.hiretrack.hiretrack.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByApplicant(User applicant);
    List<Application> findByJob(Job job);
    Optional<Application> findByApplicantAndJob(User applicant, Job job);
}