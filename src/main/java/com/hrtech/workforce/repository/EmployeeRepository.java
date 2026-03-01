package com.hrtech.workforce.repository;

import com.hrtech.workforce.domain.Employee;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, UUID> {
  Page<Employee> findAllByDeletedFalse(Pageable pageable);
  Optional<Employee> findByIdAndDeletedFalse(UUID id);
}
