package com.skillbridge.dto;

import com.skillbridge.model.Job;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class JobDto {

    public static class CreateJobRequest {
        @NotBlank(message = "Job title is required")
        private String title;
        @NotBlank(message = "Job description is required")
        private String description;
        @NotBlank(message = "Company name is required")
        private String company;
        @NotBlank(message = "Location is required")
        private String location;
        @NotNull(message = "Job type is required")
        private Job.JobType jobType;
        private Job.WorkMode workMode;
        private BigDecimal salaryMin;
        private BigDecimal salaryMax;
        private String salaryCurrency;
        private String experienceRequired;
        private List<String> skillsRequired;
        private LocalDateTime applicationDeadline;
        private String contactEmail;
        private String applicationUrl;

        public CreateJobRequest() {}
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public String getCompany() { return company; }
        public void setCompany(String company) { this.company = company; }
        public String getLocation() { return location; }
        public void setLocation(String location) { this.location = location; }
        public Job.JobType getJobType() { return jobType; }
        public void setJobType(Job.JobType jobType) { this.jobType = jobType; }
        public Job.WorkMode getWorkMode() { return workMode; }
        public void setWorkMode(Job.WorkMode workMode) { this.workMode = workMode; }
        public BigDecimal getSalaryMin() { return salaryMin; }
        public void setSalaryMin(BigDecimal salaryMin) { this.salaryMin = salaryMin; }
        public BigDecimal getSalaryMax() { return salaryMax; }
        public void setSalaryMax(BigDecimal salaryMax) { this.salaryMax = salaryMax; }
        public String getSalaryCurrency() { return salaryCurrency; }
        public void setSalaryCurrency(String salaryCurrency) { this.salaryCurrency = salaryCurrency; }
        public String getExperienceRequired() { return experienceRequired; }
        public void setExperienceRequired(String experienceRequired) { this.experienceRequired = experienceRequired; }
        public List<String> getSkillsRequired() { return skillsRequired; }
        public void setSkillsRequired(List<String> skillsRequired) { this.skillsRequired = skillsRequired; }
        public LocalDateTime getApplicationDeadline() { return applicationDeadline; }
        public void setApplicationDeadline(LocalDateTime applicationDeadline) { this.applicationDeadline = applicationDeadline; }
        public String getContactEmail() { return contactEmail; }
        public void setContactEmail(String contactEmail) { this.contactEmail = contactEmail; }
        public String getApplicationUrl() { return applicationUrl; }
        public void setApplicationUrl(String applicationUrl) { this.applicationUrl = applicationUrl; }
    }

    public static class UpdateJobRequest {
        private String title;
        private String description;
        private String company;
        private String location;
        private Job.JobType jobType;
        private Job.WorkMode workMode;
        private BigDecimal salaryMin;
        private BigDecimal salaryMax;
        private String salaryCurrency;
        private String experienceRequired;
        private List<String> skillsRequired;
        private LocalDateTime applicationDeadline;
        private String contactEmail;
        private String applicationUrl;
        private Job.JobStatus status;

        public UpdateJobRequest() {}
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public String getCompany() { return company; }
        public void setCompany(String company) { this.company = company; }
        public String getLocation() { return location; }
        public void setLocation(String location) { this.location = location; }
        public Job.JobType getJobType() { return jobType; }
        public void setJobType(Job.JobType jobType) { this.jobType = jobType; }
        public Job.WorkMode getWorkMode() { return workMode; }
        public void setWorkMode(Job.WorkMode workMode) { this.workMode = workMode; }
        public BigDecimal getSalaryMin() { return salaryMin; }
        public void setSalaryMin(BigDecimal salaryMin) { this.salaryMin = salaryMin; }
        public BigDecimal getSalaryMax() { return salaryMax; }
        public void setSalaryMax(BigDecimal salaryMax) { this.salaryMax = salaryMax; }
        public String getSalaryCurrency() { return salaryCurrency; }
        public void setSalaryCurrency(String salaryCurrency) { this.salaryCurrency = salaryCurrency; }
        public String getExperienceRequired() { return experienceRequired; }
        public void setExperienceRequired(String experienceRequired) { this.experienceRequired = experienceRequired; }
        public List<String> getSkillsRequired() { return skillsRequired; }
        public void setSkillsRequired(List<String> skillsRequired) { this.skillsRequired = skillsRequired; }
        public LocalDateTime getApplicationDeadline() { return applicationDeadline; }
        public void setApplicationDeadline(LocalDateTime applicationDeadline) { this.applicationDeadline = applicationDeadline; }
        public String getContactEmail() { return contactEmail; }
        public void setContactEmail(String contactEmail) { this.contactEmail = contactEmail; }
        public String getApplicationUrl() { return applicationUrl; }
        public void setApplicationUrl(String applicationUrl) { this.applicationUrl = applicationUrl; }
        public Job.JobStatus getStatus() { return status; }
        public void setStatus(Job.JobStatus status) { this.status = status; }
    }

    public static class JobResponse {
        private Long id;
        private String title;
        private String description;
        private String company;
        private String location;
        private String jobType;
        private String workMode;
        private BigDecimal salaryMin;
        private BigDecimal salaryMax;
        private String salaryCurrency;
        private String experienceRequired;
        private List<String> skillsRequired;
        private LocalDateTime applicationDeadline;
        private String contactEmail;
        private String applicationUrl;
        private String status;
        private Integer viewCount;
        private Long postedById;
        private String postedByUsername;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public JobResponse() {}
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public String getCompany() { return company; }
        public void setCompany(String company) { this.company = company; }
        public String getLocation() { return location; }
        public void setLocation(String location) { this.location = location; }
        public String getJobType() { return jobType; }
        public void setJobType(String jobType) { this.jobType = jobType; }
        public String getWorkMode() { return workMode; }
        public void setWorkMode(String workMode) { this.workMode = workMode; }
        public BigDecimal getSalaryMin() { return salaryMin; }
        public void setSalaryMin(BigDecimal salaryMin) { this.salaryMin = salaryMin; }
        public BigDecimal getSalaryMax() { return salaryMax; }
        public void setSalaryMax(BigDecimal salaryMax) { this.salaryMax = salaryMax; }
        public String getSalaryCurrency() { return salaryCurrency; }
        public void setSalaryCurrency(String salaryCurrency) { this.salaryCurrency = salaryCurrency; }
        public String getExperienceRequired() { return experienceRequired; }
        public void setExperienceRequired(String experienceRequired) { this.experienceRequired = experienceRequired; }
        public List<String> getSkillsRequired() { return skillsRequired; }
        public void setSkillsRequired(List<String> skillsRequired) { this.skillsRequired = skillsRequired; }
        public LocalDateTime getApplicationDeadline() { return applicationDeadline; }
        public void setApplicationDeadline(LocalDateTime applicationDeadline) { this.applicationDeadline = applicationDeadline; }
        public String getContactEmail() { return contactEmail; }
        public void setContactEmail(String contactEmail) { this.contactEmail = contactEmail; }
        public String getApplicationUrl() { return applicationUrl; }
        public void setApplicationUrl(String applicationUrl) { this.applicationUrl = applicationUrl; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        public Integer getViewCount() { return viewCount; }
        public void setViewCount(Integer viewCount) { this.viewCount = viewCount; }
        public Long getPostedById() { return postedById; }
        public void setPostedById(Long postedById) { this.postedById = postedById; }
        public String getPostedByUsername() { return postedByUsername; }
        public void setPostedByUsername(String postedByUsername) { this.postedByUsername = postedByUsername; }
        public LocalDateTime getCreatedAt() { return createdAt; }
        public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
        public LocalDateTime getUpdatedAt() { return updatedAt; }
        public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    }
}