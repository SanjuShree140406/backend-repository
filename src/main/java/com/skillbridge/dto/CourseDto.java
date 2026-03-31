package com.skillbridge.dto;

import com.skillbridge.model.Course;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class CourseDto {

    public static class CreateCourseRequest {
        @NotBlank(message = "Course title is required")
        private String title;
        private String description;
        @NotBlank(message = "Category is required")
        private String category;
        @NotNull(message = "Difficulty level is required")
        private Course.DifficultyLevel difficultyLevel;
        private BigDecimal price;
        private boolean free;
        private String thumbnailUrl;
        private String videoUrl;
        private Double durationHours;
        private List<String> tags;
        private List<String> requirements;
        private List<String> learningOutcomes;
        private String language;

        public CreateCourseRequest() {}
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public String getCategory() { return category; }
        public void setCategory(String category) { this.category = category; }
        public Course.DifficultyLevel getDifficultyLevel() { return difficultyLevel; }
        public void setDifficultyLevel(Course.DifficultyLevel difficultyLevel) { this.difficultyLevel = difficultyLevel; }
        public BigDecimal getPrice() { return price; }
        public void setPrice(BigDecimal price) { this.price = price; }
        public boolean isFree() { return free; }
        public void setFree(boolean free) { this.free = free; }
        public String getThumbnailUrl() { return thumbnailUrl; }
        public void setThumbnailUrl(String thumbnailUrl) { this.thumbnailUrl = thumbnailUrl; }
        public String getVideoUrl() { return videoUrl; }
        public void setVideoUrl(String videoUrl) { this.videoUrl = videoUrl; }
        public Double getDurationHours() { return durationHours; }
        public void setDurationHours(Double durationHours) { this.durationHours = durationHours; }
        public List<String> getTags() { return tags; }
        public void setTags(List<String> tags) { this.tags = tags; }
        public List<String> getRequirements() { return requirements; }
        public void setRequirements(List<String> requirements) { this.requirements = requirements; }
        public List<String> getLearningOutcomes() { return learningOutcomes; }
        public void setLearningOutcomes(List<String> learningOutcomes) { this.learningOutcomes = learningOutcomes; }
        public String getLanguage() { return language; }
        public void setLanguage(String language) { this.language = language; }
    }

    public static class UpdateCourseRequest {
        private String title;
        private String description;
        private String category;
        private Course.DifficultyLevel difficultyLevel;
        private BigDecimal price;
        private boolean free;
        private String thumbnailUrl;
        private String videoUrl;
        private Double durationHours;
        private List<String> tags;
        private List<String> requirements;
        private List<String> learningOutcomes;
        private String language;
        private Course.CourseStatus status;

        public UpdateCourseRequest() {}
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public String getCategory() { return category; }
        public void setCategory(String category) { this.category = category; }
        public Course.DifficultyLevel getDifficultyLevel() { return difficultyLevel; }
        public void setDifficultyLevel(Course.DifficultyLevel difficultyLevel) { this.difficultyLevel = difficultyLevel; }
        public BigDecimal getPrice() { return price; }
        public void setPrice(BigDecimal price) { this.price = price; }
        public boolean isFree() { return free; }
        public void setFree(boolean free) { this.free = free; }
        public String getThumbnailUrl() { return thumbnailUrl; }
        public void setThumbnailUrl(String thumbnailUrl) { this.thumbnailUrl = thumbnailUrl; }
        public String getVideoUrl() { return videoUrl; }
        public void setVideoUrl(String videoUrl) { this.videoUrl = videoUrl; }
        public Double getDurationHours() { return durationHours; }
        public void setDurationHours(Double durationHours) { this.durationHours = durationHours; }
        public List<String> getTags() { return tags; }
        public void setTags(List<String> tags) { this.tags = tags; }
        public List<String> getRequirements() { return requirements; }
        public void setRequirements(List<String> requirements) { this.requirements = requirements; }
        public List<String> getLearningOutcomes() { return learningOutcomes; }
        public void setLearningOutcomes(List<String> learningOutcomes) { this.learningOutcomes = learningOutcomes; }
        public String getLanguage() { return language; }
        public void setLanguage(String language) { this.language = language; }
        public Course.CourseStatus getStatus() { return status; }
        public void setStatus(Course.CourseStatus status) { this.status = status; }
    }

    public static class CourseResponse {
        private Long id;
        private String title;
        private String description;
        private String category;
        private String difficultyLevel;
        private BigDecimal price;
        private boolean free;
        private String thumbnailUrl;
        private String videoUrl;
        private Double durationHours;
        private List<String> tags;
        private List<String> requirements;
        private List<String> learningOutcomes;
        private Long instructorId;
        private String instructorName;
        private Integer enrollmentCount;
        private Double ratingAverage;
        private Integer ratingCount;
        private String status;
        private String language;
        private boolean enrolled;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public CourseResponse() {}
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public String getCategory() { return category; }
        public void setCategory(String category) { this.category = category; }
        public String getDifficultyLevel() { return difficultyLevel; }
        public void setDifficultyLevel(String difficultyLevel) { this.difficultyLevel = difficultyLevel; }
        public BigDecimal getPrice() { return price; }
        public void setPrice(BigDecimal price) { this.price = price; }
        public boolean isFree() { return free; }
        public void setFree(boolean free) { this.free = free; }
        public String getThumbnailUrl() { return thumbnailUrl; }
        public void setThumbnailUrl(String thumbnailUrl) { this.thumbnailUrl = thumbnailUrl; }
        public String getVideoUrl() { return videoUrl; }
        public void setVideoUrl(String videoUrl) { this.videoUrl = videoUrl; }
        public Double getDurationHours() { return durationHours; }
        public void setDurationHours(Double durationHours) { this.durationHours = durationHours; }
        public List<String> getTags() { return tags; }
        public void setTags(List<String> tags) { this.tags = tags; }
        public List<String> getRequirements() { return requirements; }
        public void setRequirements(List<String> requirements) { this.requirements = requirements; }
        public List<String> getLearningOutcomes() { return learningOutcomes; }
        public void setLearningOutcomes(List<String> learningOutcomes) { this.learningOutcomes = learningOutcomes; }
        public Long getInstructorId() { return instructorId; }
        public void setInstructorId(Long instructorId) { this.instructorId = instructorId; }
        public String getInstructorName() { return instructorName; }
        public void setInstructorName(String instructorName) { this.instructorName = instructorName; }
        public Integer getEnrollmentCount() { return enrollmentCount; }
        public void setEnrollmentCount(Integer enrollmentCount) { this.enrollmentCount = enrollmentCount; }
        public Double getRatingAverage() { return ratingAverage; }
        public void setRatingAverage(Double ratingAverage) { this.ratingAverage = ratingAverage; }
        public Integer getRatingCount() { return ratingCount; }
        public void setRatingCount(Integer ratingCount) { this.ratingCount = ratingCount; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        public String getLanguage() { return language; }
        public void setLanguage(String language) { this.language = language; }
        public boolean isEnrolled() { return enrolled; }
        public void setEnrolled(boolean enrolled) { this.enrolled = enrolled; }
        public LocalDateTime getCreatedAt() { return createdAt; }
        public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
        public LocalDateTime getUpdatedAt() { return updatedAt; }
        public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    }

    public static class EnrollmentResponse {
        private Long courseId;
        private String courseTitle;
        private Long userId;
        private String username;
        private String message;
        private LocalDateTime enrolledAt;

        public EnrollmentResponse() {}
        public Long getCourseId() { return courseId; }
        public void setCourseId(Long courseId) { this.courseId = courseId; }
        public String getCourseTitle() { return courseTitle; }
        public void setCourseTitle(String courseTitle) { this.courseTitle = courseTitle; }
        public Long getUserId() { return userId; }
        public void setUserId(Long userId) { this.userId = userId; }
        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
        public LocalDateTime getEnrolledAt() { return enrolledAt; }
        public void setEnrolledAt(LocalDateTime enrolledAt) { this.enrolledAt = enrolledAt; }
    }
}