package com.example.jobtrackerbe.repository;

import com.example.jobtrackerbe.entity.ApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ApplicationStatusRepository extends JpaRepository<ApplicationStatus, Integer> {
    Optional<ApplicationStatus> findByStatusName(String statusName);
}