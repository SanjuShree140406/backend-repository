package com.skillbridge.service;

import com.skillbridge.dto.CourseDto.CreateCourseRequest;
import com.skillbridge.dto.CourseDto.UpdateCourseRequest;
import com.skillbridge.dto.CourseDto.CourseResponse;
import com.skillbridge.dto.CourseDto.EnrollmentResponse;
import com.skillbridge.exception.BadRequestException;
import com.skillbridge.exception.ForbiddenException;
import com.skillbridge.exception.ResourceNotFoundException;
import com.skillbridge.model.Course;
import com.skillbridge.model.Course.CourseStatus;
import com.skillbridge.model.User;
import com.skillbridge.repository.CourseRepository;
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

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class CourseService {

    private static final Logger log = LoggerFactory.getLogger(CourseService.class);

    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    @Autowired
    public CourseService(CourseRepository courseRepository,
                         UserRepository userRepository) {
        this.courseRepository = courseRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public CourseResponse createCourse(CreateCourseRequest request, String username) {
        User instructor = getUserByUsername(username);

        Course course = new Course();
        course.setTitle(request.getTitle());
        course.setDescription(request.getDescription());
        course.setCategory(request.getCategory());
        course.setDifficultyLevel(request.getDifficultyLevel());
        course.setPrice(request.getPrice());
        course.setFree(request.isFree());
        course.setThumbnailUrl(request.getThumbnailUrl());
        course.setVideoUrl(request.getVideoUrl());
        course.setDurationHours(request.getDurationHours());
        course.setTags(request.getTags() != null
                ? request.getTags() : new ArrayList<>());
        course.setRequirements(request.getRequirements() != null
                ? request.getRequirements() : new ArrayList<>());
        course.setLearningOutcomes(request.getLearningOutcomes() != null
                ? request.getLearningOutcomes() : new ArrayList<>());
        course.setLanguage(request.getLanguage() != null
                ? request.getLanguage() : "English");
        course.setInstructor(instructor);
        course.setStatus(CourseStatus.PUBLISHED);
        course.setEnrollmentCount(0);
        course.setRatingAverage(0.0);
        course.setRatingCount(0);

        courseRepository.save(course);
        log.info("Course created: {} by {}", course.getTitle(), username);
        return mapToResponse(course, false);
    }

    @Transactional(readOnly = true)
    public Page<CourseResponse> getAllCourses(int page, int size,
                                              String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return courseRepository.findByStatus(CourseStatus.PUBLISHED, pageable)
                .map(c -> mapToResponse(c, false));
    }

    @Transactional(readOnly = true)
    public CourseResponse getCourseById(Long id, String username) {
        Course course = courseRepository.findByIdWithStudents(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course", id));
        boolean enrolled = false;
        if (username != null) {
            enrolled = course.getEnrolledStudents().stream()
                    .anyMatch(u -> u.getUsername().equals(username));
        }
        return mapToResponse(course, enrolled);
    }

    @Transactional(readOnly = true)
    public Page<CourseResponse> searchCourses(String keyword, String category,
                                               Course.DifficultyLevel level,
                                               Boolean isFree,
                                               int page, int size,
                                               String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return courseRepository.searchCourses(keyword, category, level, isFree, pageable)
                .map(c -> mapToResponse(c, false));
    }

    @Transactional
    public CourseResponse updateCourse(Long id, UpdateCourseRequest request,
                                        String username) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course", id));

        User user = getUserByUsername(username);
        boolean isAdmin = user.getRole() == User.Role.ROLE_ADMIN;

        if (!course.getInstructor().getUsername().equals(username) && !isAdmin) {
            throw new ForbiddenException("You can only update your own courses");
        }

        if (request.getTitle() != null)
            course.setTitle(request.getTitle());
        if (request.getDescription() != null)
            course.setDescription(request.getDescription());
        if (request.getCategory() != null)
            course.setCategory(request.getCategory());
        if (request.getDifficultyLevel() != null)
            course.setDifficultyLevel(request.getDifficultyLevel());
        if (request.getPrice() != null)
            course.setPrice(request.getPrice());
        if (request.getThumbnailUrl() != null)
            course.setThumbnailUrl(request.getThumbnailUrl());
        if (request.getVideoUrl() != null)
            course.setVideoUrl(request.getVideoUrl());
        if (request.getDurationHours() != null)
            course.setDurationHours(request.getDurationHours());
        if (request.getTags() != null)
            course.setTags(request.getTags());
        if (request.getRequirements() != null)
            course.setRequirements(request.getRequirements());
        if (request.getLearningOutcomes() != null)
            course.setLearningOutcomes(request.getLearningOutcomes());
        if (request.getLanguage() != null)
            course.setLanguage(request.getLanguage());
        if (request.getStatus() != null)
            course.setStatus(request.getStatus());
        course.setFree(request.isFree());

        courseRepository.save(course);
        log.info("Course updated: {} by {}", course.getTitle(), username);
        return mapToResponse(course, false);
    }

    @Transactional
    public void deleteCourse(Long id, String username) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course", id));

        User user = getUserByUsername(username);
        boolean isAdmin = user.getRole() == User.Role.ROLE_ADMIN;

        if (!course.getInstructor().getUsername().equals(username) && !isAdmin) {
            throw new ForbiddenException("You can only delete your own courses");
        }

        courseRepository.delete(course);
        log.info("Course deleted: {} by {}", id, username);
    }

    @Transactional
    public EnrollmentResponse enrollInCourse(Long courseId, String username) {
        Course course = courseRepository.findByIdWithStudents(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course", courseId));

        User user = getUserByUsername(username);

        boolean alreadyEnrolled = course.getEnrolledStudents().stream()
                .anyMatch(u -> u.getId().equals(user.getId()));
        if (alreadyEnrolled) {
            throw new BadRequestException("You are already enrolled in this course");
        }

        course.getEnrolledStudents().add(user);
        user.getEnrolledCourses().add(course);
        course.setEnrollmentCount(course.getEnrollmentCount() + 1);
        courseRepository.save(course);
        log.info("User {} enrolled in course: {}", username, course.getTitle());

        EnrollmentResponse response = new EnrollmentResponse();
        response.setCourseId(course.getId());
        response.setCourseTitle(course.getTitle());
        response.setUserId(user.getId());
        response.setUsername(user.getUsername());
        response.setMessage("Successfully enrolled in " + course.getTitle());
        response.setEnrolledAt(LocalDateTime.now());
        return response;
    }

    @Transactional
    public void unenrollFromCourse(Long courseId, String username) {
        Course course = courseRepository.findByIdWithStudents(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course", courseId));

        User user = getUserByUsername(username);

        boolean wasEnrolled = course.getEnrolledStudents()
                .removeIf(u -> u.getId().equals(user.getId()));
        if (!wasEnrolled) {
            throw new BadRequestException("You are not enrolled in this course");
        }

        user.getEnrolledCourses().removeIf(c -> c.getId().equals(courseId));
        course.setEnrollmentCount(Math.max(0, course.getEnrollmentCount() - 1));
        courseRepository.save(course);
    }

    @Transactional(readOnly = true)
    public List<CourseResponse> getEnrolledCourses(String username) {
        User user = getUserByUsername(username);
        return courseRepository.findEnrolledCoursesByUserId(user.getId())
                .stream().map(c -> mapToResponse(c, true)).toList();
    }

    @Transactional(readOnly = true)
    public Page<CourseResponse> getMyCourses(String username, int page, int size) {
        User user = getUserByUsername(username);
        Pageable pageable = PageRequest.of(page, size,
                Sort.by("createdAt").descending());
        return courseRepository.findByInstructorId(user.getId(), pageable)
                .map(c -> mapToResponse(c, false));
    }

    @Transactional(readOnly = true)
    public List<CourseResponse> getPopularCourses() {
        return courseRepository
                .findTop5ByStatusOrderByEnrollmentCountDesc(CourseStatus.PUBLISHED)
                .stream().map(c -> mapToResponse(c, false)).toList();
    }

    @Transactional(readOnly = true)
    public List<String> getCategories() {
        return courseRepository.findDistinctCategoryByStatus(CourseStatus.PUBLISHED);
    }

    @Transactional(readOnly = true)
    public Map<String, Long> getCourseStats() {
        return Map.of(
                "totalPublished", courseRepository.countByStatus(CourseStatus.PUBLISHED),
                "totalDraft",     courseRepository.countByStatus(CourseStatus.DRAFT),
                "total",          courseRepository.count()
        );
    }

    private CourseResponse mapToResponse(Course course, boolean enrolled) {
        CourseResponse response = new CourseResponse();
        response.setId(course.getId());
        response.setTitle(course.getTitle());
        response.setDescription(course.getDescription());
        response.setCategory(course.getCategory());
        response.setDifficultyLevel(course.getDifficultyLevel().name());
        response.setPrice(course.getPrice());
        response.setFree(course.isFree());
        response.setThumbnailUrl(course.getThumbnailUrl());
        response.setVideoUrl(course.getVideoUrl());
        response.setDurationHours(course.getDurationHours());
        response.setTags(course.getTags());
        response.setRequirements(course.getRequirements());
        response.setLearningOutcomes(course.getLearningOutcomes());
        response.setInstructorId(course.getInstructor().getId());
        response.setInstructorName(course.getInstructor().getFullName() != null
                ? course.getInstructor().getFullName()
                : course.getInstructor().getUsername());
        response.setEnrollmentCount(course.getEnrollmentCount());
        response.setRatingAverage(course.getRatingAverage());
        response.setRatingCount(course.getRatingCount());
        response.setStatus(course.getStatus().name());
        response.setLanguage(course.getLanguage());
        response.setEnrolled(enrolled);
        response.setCreatedAt(course.getCreatedAt());
        response.setUpdatedAt(course.getUpdatedAt());
        return response;
    }

    private User getUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found: " + username));
    }
}