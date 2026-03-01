package com.hrtech.workforce.repository;

import com.hrtech.workforce.domain.JobPosting;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
public interface JobPostingRepository extends JpaRepository<JobPosting, UUID> {
  Page<JobPosting> findAllByDeletedFalse(Pageable pageable);
  Optional<JobPosting> findByIdAndDeletedFalse(UUID id);
}
