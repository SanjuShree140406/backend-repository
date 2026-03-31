package com.skillbridge.service;

import com.skillbridge.dto.JobDto.CreateJobRequest;
import com.skillbridge.dto.JobDto.UpdateJobRequest;
import com.skillbridge.dto.JobDto.JobResponse;
import com.skillbridge.exception.ForbiddenException;
import com.skillbridge.exception.ResourceNotFoundException;
import com.skillbridge.model.Job;
import com.skillbridge.model.Job.JobStatus;
import com.skillbridge.model.Job.JobType;
import com.skillbridge.model.Job.WorkMode;
import com.skillbridge.model.User;
import com.skillbridge.repository.JobRepository;
import com.skillbridge.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class JobService {

    private static final Logger log = LoggerFactory.getLogger(JobService.class);

    private final JobRepository jobRepository;
    private final UserRepository userRepository;

    @Autowired
    public JobService(JobRepository jobRepository,
                      UserRepository userRepository) {
        this.jobRepository = jobRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public JobResponse createJob(CreateJobRequest request, String username) {
        User user = getUserByUsername(username);

        Job job = new Job();
        job.setTitle(request.getTitle());
        job.setDescription(request.getDescription());
        job.setCompany(request.getCompany());
        job.setLocation(request.getLocation());
        job.setJobType(request.getJobType() != null
                ? request.getJobType() : JobType.FULL_TIME);
        job.setWorkMode(request.getWorkMode() != null
                ? request.getWorkMode() : WorkMode.ON_SITE);
        job.setSalaryMin(request.getSalaryMin());
        job.setSalaryMax(request.getSalaryMax());
        job.setSalaryCurrency(request.getSalaryCurrency() != null
                ? request.getSalaryCurrency() : "USD");
        job.setExperienceRequired(request.getExperienceRequired());
        job.setSkillsRequired(request.getSkillsRequired() != null
                ? request.getSkillsRequired() : new ArrayList<>());
        job.setApplicationDeadline(request.getApplicationDeadline());
        job.setContactEmail(request.getContactEmail());
        job.setApplicationUrl(request.getApplicationUrl());
        job.setPostedBy(user);
        job.setStatus(JobStatus.ACTIVE);
        job.setViewCount(0);

        jobRepository.save(job);
        log.info("Job created: {} by {}", job.getTitle(), username);
        return mapToResponse(job);
    }

    @Transactional(readOnly = true)
    public Page<JobResponse> getAllJobs(int page, int size,
                                        String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return jobRepository.findByStatus(JobStatus.ACTIVE, pageable)
                .map(this::mapToResponse);
    }

    @Transactional
    public JobResponse getJobById(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job", id));
        jobRepository.incrementViewCount(id);
        return mapToResponse(job);
    }

    @Transactional(readOnly = true)
    public Page<JobResponse> searchJobs(String keyword, String location,
                                         JobType jobType, WorkMode workMode,
                                         int page, int size,
                                         String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return jobRepository.searchJobs(keyword, location, jobType, workMode, pageable)
                .map(this::mapToResponse);
    }

    @Transactional
    public JobResponse updateJob(Long id, UpdateJobRequest request,
                                  String username) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job", id));

        if (!job.getPostedBy().getUsername().equals(username)) {
            throw new ForbiddenException("You can only update your own job postings");
        }

        if (request.getTitle() != null)
            job.setTitle(request.getTitle());
        if (request.getDescription() != null)
            job.setDescription(request.getDescription());
        if (request.getCompany() != null)
            job.setCompany(request.getCompany());
        if (request.getLocation() != null)
            job.setLocation(request.getLocation());
        if (request.getJobType() != null)
            job.setJobType(request.getJobType());
        if (request.getWorkMode() != null)
            job.setWorkMode(request.getWorkMode());
        if (request.getSalaryMin() != null)
            job.setSalaryMin(request.getSalaryMin());
        if (request.getSalaryMax() != null)
            job.setSalaryMax(request.getSalaryMax());
        if (request.getSalaryCurrency() != null)
            job.setSalaryCurrency(request.getSalaryCurrency());
        if (request.getExperienceRequired() != null)
            job.setExperienceRequired(request.getExperienceRequired());
        if (request.getSkillsRequired() != null)
            job.setSkillsRequired(request.getSkillsRequired());
        if (request.getApplicationDeadline() != null)
            job.setApplicationDeadline(request.getApplicationDeadline());
        if (request.getContactEmail() != null)
            job.setContactEmail(request.getContactEmail());
        if (request.getApplicationUrl() != null)
            job.setApplicationUrl(request.getApplicationUrl());
        if (request.getStatus() != null)
            job.setStatus(request.getStatus());

        jobRepository.save(job);
        log.info("Job updated: {} by {}", job.getTitle(), username);
        return mapToResponse(job);
    }

    @Transactional
    public void deleteJob(Long id, String username) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job", id));

        User user = getUserByUsername(username);
        boolean isAdmin = user.getRole() == User.Role.ROLE_ADMIN;

        if (!job.getPostedBy().getUsername().equals(username) && !isAdmin) {
            throw new ForbiddenException("You can only delete your own job postings");
        }

        jobRepository.delete(job);
        log.info("Job deleted: {} by {}", id, username);
    }

    @Transactional(readOnly = true)
    public Page<JobResponse> getMyJobs(String username, int page, int size) {
        User user = getUserByUsername(username);
        Pageable pageable = PageRequest.of(page, size,
                Sort.by("createdAt").descending());
        return jobRepository.findByPostedById(user.getId(), pageable)
                .map(this::mapToResponse);
    }

    @Transactional(readOnly = true)
    public List<JobResponse> getLatestJobs() {
        return jobRepository
                .findTop5ByStatusOrderByCreatedAtDesc(JobStatus.ACTIVE)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public Map<String, Long> getJobStats() {
        return Map.of(
                "totalActive", jobRepository.countByStatus(JobStatus.ACTIVE),
                "totalClosed", jobRepository.countByStatus(JobStatus.CLOSED),
                "total", jobRepository.count()
        );
    }

    private JobResponse mapToResponse(Job job) {
        JobResponse r = new JobResponse();
        r.setId(job.getId());
        r.setTitle(job.getTitle());
        r.setDescription(job.getDescription());
        r.setCompany(job.getCompany());
        r.setLocation(job.getLocation());
        r.setJobType(job.getJobType().name());
        r.setWorkMode(job.getWorkMode().name());
        r.setSalaryMin(job.getSalaryMin());
        r.setSalaryMax(job.getSalaryMax());
        r.setSalaryCurrency(job.getSalaryCurrency());
        r.setExperienceRequired(job.getExperienceRequired());
        r.setSkillsRequired(job.getSkillsRequired());
        r.setApplicationDeadline(job.getApplicationDeadline());
        r.setContactEmail(job.getContactEmail());
        r.setApplicationUrl(job.getApplicationUrl());
        r.setStatus(job.getStatus().name());
        r.setViewCount(job.getViewCount());
        r.setPostedById(job.getPostedBy().getId());
        r.setPostedByUsername(job.getPostedBy().getUsername());
        r.setCreatedAt(job.getCreatedAt());
        r.setUpdatedAt(job.getUpdatedAt());
        return r;
    }

    private User getUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found: " + username));
    }
}