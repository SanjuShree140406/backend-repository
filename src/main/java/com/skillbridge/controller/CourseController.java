package com.skillbridge.controller;

import com.skillbridge.dto.ApiResponse;
import com.skillbridge.dto.CourseDto.CreateCourseRequest;
import com.skillbridge.dto.CourseDto.UpdateCourseRequest;
import com.skillbridge.dto.CourseDto.CourseResponse;
import com.skillbridge.dto.CourseDto.EnrollmentResponse;
import com.skillbridge.model.Course.DifficultyLevel;
import com.skillbridge.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    @Autowired
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    /** POST /api/courses — Create a new course */
    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<CourseResponse>> createCourse(
            @Valid @RequestBody CreateCourseRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        CourseResponse course = courseService.createCourse(request, userDetails.getUsername());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Course created successfully", course));
    }

    /** GET /api/courses — List all published courses */
    @GetMapping
    public ResponseEntity<ApiResponse<Page<CourseResponse>>> getAllCourses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {
        return ResponseEntity.ok(ApiResponse.success(
                courseService.getAllCourses(page, size, sortBy, sortDir)));
    }

    /** GET /api/courses/{id} — Get course by ID */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CourseResponse>> getCourseById(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        String username = userDetails != null ? userDetails.getUsername() : null;
        return ResponseEntity.ok(ApiResponse.success(
                courseService.getCourseById(id, username)));
    }

    /** GET /api/courses/search — Search and filter courses */
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<Page<CourseResponse>>> searchCourses(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String level,
            @RequestParam(required = false) Boolean free,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {
        DifficultyLevel difficultyLevel = null;
        if (level != null && !level.trim().isEmpty()) {
            try {
                difficultyLevel = DifficultyLevel.valueOf(level.trim().toUpperCase());
            } catch (IllegalArgumentException e) {
                difficultyLevel = null;
            }
        }
        return ResponseEntity.ok(ApiResponse.success(
                courseService.searchCourses(keyword, category, difficultyLevel,
                        free, page, size, sortBy, sortDir)));
    }

    /** GET /api/courses/popular — Top 5 enrolled courses */
    @GetMapping("/popular")
    public ResponseEntity<ApiResponse<List<CourseResponse>>> getPopularCourses() {
        return ResponseEntity.ok(ApiResponse.success(courseService.getPopularCourses()));
    }

    /** GET /api/courses/categories — All distinct categories */
    @GetMapping("/categories")
    public ResponseEntity<ApiResponse<List<String>>> getCategories() {
        return ResponseEntity.ok(ApiResponse.success(courseService.getCategories()));
    }

    /** PUT /api/courses/{id} — Update a course */
    @PutMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<CourseResponse>> updateCourse(
            @PathVariable Long id,
            @RequestBody UpdateCourseRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(ApiResponse.success("Course updated successfully",
                courseService.updateCourse(id, request, userDetails.getUsername())));
    }

    /** DELETE /api/courses/{id} — Delete a course */
    @DeleteMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<Void>> deleteCourse(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        courseService.deleteCourse(id, userDetails.getUsername());
        return ResponseEntity.ok(ApiResponse.success("Course deleted successfully", null));
    }

    /** POST /api/courses/{id}/enroll — Enroll in a course */
    @PostMapping("/{id}/enroll")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<EnrollmentResponse>> enrollInCourse(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(ApiResponse.success(
                courseService.enrollInCourse(id, userDetails.getUsername())));
    }

    /** DELETE /api/courses/{id}/enroll — Unenroll from a course */
    @DeleteMapping("/{id}/enroll")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<Void>> unenrollFromCourse(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        courseService.unenrollFromCourse(id, userDetails.getUsername());
        return ResponseEntity.ok(ApiResponse.success("Successfully unenrolled from course", null));
    }

    /** GET /api/courses/my-courses — Instructor's own courses */
    @GetMapping("/my-courses")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<Page<CourseResponse>>> getMyCourses(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(
                courseService.getMyCourses(userDetails.getUsername(), page, size)));
    }

    /** GET /api/courses/enrolled — User's enrolled courses */
    @GetMapping("/enrolled")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<List<CourseResponse>>> getEnrolledCourses(
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(ApiResponse.success(
                courseService.getEnrolledCourses(userDetails.getUsername())));
    }

    /** GET /api/courses/stats — Admin statistics */
    @GetMapping("/stats")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse<Map<String, Long>>> getCourseStats() {
        return ResponseEntity.ok(ApiResponse.success(courseService.getCourseStats()));
    }
}