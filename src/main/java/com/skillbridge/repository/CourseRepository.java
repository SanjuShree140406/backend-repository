package com.skillbridge.repository;

import com.skillbridge.model.Course;
import com.skillbridge.model.Course.CourseStatus;
import com.skillbridge.model.Course.DifficultyLevel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    Page<Course> findByStatus(CourseStatus status, Pageable pageable);

    Page<Course> findByStatusAndCategory(CourseStatus status, String category, Pageable pageable);

    Page<Course> findByStatusAndDifficultyLevel(CourseStatus status, DifficultyLevel level, Pageable pageable);

    Page<Course> findByStatusAndFree(CourseStatus status, boolean free, Pageable pageable);

    Page<Course> findByInstructorId(Long instructorId, Pageable pageable);

    @Query("""
            SELECT c FROM Course c
            WHERE c.status = 'PUBLISHED'
            AND (:keyword IS NULL OR LOWER(c.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
                 OR LOWER(c.description) LIKE LOWER(CONCAT('%', :keyword, '%'))
                 OR LOWER(c.category) LIKE LOWER(CONCAT('%', :keyword, '%')))
            AND (:category IS NULL OR c.category = :category)
            AND (:level IS NULL OR c.difficultyLevel = :level)
            AND (:free IS NULL OR c.free = :free)
            """)
    Page<Course> searchCourses(
            @Param("keyword") String keyword,
            @Param("category") String category,
            @Param("level") DifficultyLevel level,
            @Param("free") Boolean free,
            Pageable pageable);

    @Query("SELECT c FROM Course c LEFT JOIN FETCH c.enrolledStudents WHERE c.id = :id")
    Optional<Course> findByIdWithStudents(@Param("id") Long id);

    @Query("""
            SELECT c FROM Course c
            JOIN c.enrolledStudents u
            WHERE u.id = :userId AND c.status = 'PUBLISHED'
            """)
    List<Course> findEnrolledCoursesByUserId(@Param("userId") Long userId);

    List<Course> findTop5ByStatusOrderByEnrollmentCountDesc(CourseStatus status);

    @Query("SELECT DISTINCT c.category FROM Course c WHERE c.status = :status")
    List<String> findDistinctCategoryByStatus(@Param("status") CourseStatus status);

    long countByStatus(CourseStatus status);

    long countByInstructorId(Long instructorId);
}