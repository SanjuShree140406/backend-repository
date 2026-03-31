package com.skillbridge.repository;

import com.skillbridge.model.Job;
import com.skillbridge.model.Job.JobStatus;
import com.skillbridge.model.Job.JobType;
import com.skillbridge.model.Job.WorkMode;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {

    Page<Job> findByStatus(JobStatus status, Pageable pageable);

    Page<Job> findByStatusAndJobType(JobStatus status, JobType jobType, Pageable pageable);

    Page<Job> findByStatusAndWorkMode(JobStatus status, WorkMode workMode, Pageable pageable);

    Page<Job> findByPostedById(Long userId, Pageable pageable);

    @Query("""
            SELECT j FROM Job j
            WHERE j.status = 'ACTIVE'
            AND (:keyword IS NULL OR LOWER(j.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
                 OR LOWER(j.company) LIKE LOWER(CONCAT('%', :keyword, '%'))
                 OR LOWER(j.description) LIKE LOWER(CONCAT('%', :keyword, '%')))
            AND (:location IS NULL OR LOWER(j.location) LIKE LOWER(CONCAT('%', :location, '%')))
            AND (:jobType IS NULL OR j.jobType = :jobType)
            AND (:workMode IS NULL OR j.workMode = :workMode)
            """)
    Page<Job> searchJobs(
            @Param("keyword") String keyword,
            @Param("location") String location,
            @Param("jobType") JobType jobType,
            @Param("workMode") WorkMode workMode,
            Pageable pageable);

    @Modifying
    @Query("UPDATE Job j SET j.viewCount = j.viewCount + 1 WHERE j.id = :id")
    void incrementViewCount(@Param("id") Long id);

    List<Job> findTop5ByStatusOrderByCreatedAtDesc(JobStatus status);

    long countByStatus(JobStatus status);

    long countByPostedById(Long userId);
}