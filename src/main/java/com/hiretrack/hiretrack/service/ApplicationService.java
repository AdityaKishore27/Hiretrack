package com.hiretrack.hiretrack.service;

import com.hiretrack.hiretrack.dto.ApplicationResponse;
import com.hiretrack.hiretrack.dto.StatusUpdateRequest;
import com.hiretrack.hiretrack.entity.Application;
import com.hiretrack.hiretrack.entity.Job;
import com.hiretrack.hiretrack.entity.User;
import com.hiretrack.hiretrack.enums.ApplicationStatus;
import com.hiretrack.hiretrack.repository.ApplicationRepository;
import com.hiretrack.hiretrack.repository.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final JobRepository jobRepository;
    private final UserService userService;

    public ApplicationResponse applyToJob(Long jobId, String applicantEmail) {
        User applicant = userService.getCurrentUser(applicantEmail);

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        applicationRepository.findByApplicantAndJob(applicant, job)
                .ifPresent(a -> {
                    throw new RuntimeException("Already applied to this job");
                });

        Application application = new Application();
        application.setApplicant(applicant);
        application.setJob(job);
        application.setStatus(ApplicationStatus.PENDING);
        application.setAppliedAt(LocalDateTime.now());

        Application saved = applicationRepository.save(application);
        return mapToResponse(saved);
    }

    public List<ApplicationResponse> getMyApplications(String applicantEmail) {
        User applicant = userService.getCurrentUser(applicantEmail);
        return applicationRepository.findByApplicant(applicant)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<ApplicationResponse> getApplicationsForJob(Long jobId,
                                                           String employerEmail) {
        User employer = userService.getCurrentUser(employerEmail);

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        if (!job.getEmployer().getId().equals(employer.getId())) {
            throw new RuntimeException("Not authorized to view these applications");
        }

        return applicationRepository.findByJob(job)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public ApplicationResponse updateStatus(Long applicationId,
                                            StatusUpdateRequest request,
                                            String employerEmail) {
        User employer = userService.getCurrentUser(employerEmail);

        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        if (!application.getJob().getEmployer().getId().equals(employer.getId())) {
            throw new RuntimeException("Not authorized to update this application");
        }

        application.setStatus(request.getStatus());
        Application saved = applicationRepository.save(application);
        return mapToResponse(saved);
    }

    private ApplicationResponse mapToResponse(Application application) {
        ApplicationResponse response = new ApplicationResponse();
        response.setId(application.getId());
        response.setJobTitle(application.getJob().getTitle());
        response.setApplicantName(application.getApplicant().getName());
        response.setApplicantEmail(application.getApplicant().getEmail());
        response.setStatus(application.getStatus());
        response.setAppliedAt(application.getAppliedAt());
        return response;
    }
}