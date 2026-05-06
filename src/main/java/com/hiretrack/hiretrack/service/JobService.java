package com.hiretrack.hiretrack.service;

import com.hiretrack.hiretrack.dto.JobRequest;
import com.hiretrack.hiretrack.dto.JobResponse;
import com.hiretrack.hiretrack.entity.Job;
import com.hiretrack.hiretrack.entity.User;
import com.hiretrack.hiretrack.repository.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class JobService {

    private final JobRepository jobRepository;
    private final UserService userService;

    public JobResponse createJob(JobRequest request, String employerEmail) {
        User employer = userService.getCurrentUser(employerEmail);

        Job job = new Job();
        job.setTitle(request.getTitle());
        job.setLocation(request.getLocation());
        job.setJobType(request.getJobType());
        job.setDescription(request.getDescription());
        job.setEmployer(employer);

        Job saved = jobRepository.save(job);
        return mapToResponse(saved);
    }

    public Page<JobResponse> searchJobs(String title, String location,
                                        String jobType, Pageable pageable) {
        return jobRepository.searchJobs(title, location, jobType, pageable)
                .map(this::mapToResponse);
    }

    public JobResponse getJobById(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));
        return mapToResponse(job);
    }

    private JobResponse mapToResponse(Job job) {
        JobResponse response = new JobResponse();
        response.setId(job.getId());
        response.setTitle(job.getTitle());
        response.setLocation(job.getLocation());
        response.setJobType(job.getJobType());
        response.setDescription(job.getDescription());
        response.setEmployerName(job.getEmployer().getName());
        return response;
    }
}
