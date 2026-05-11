package com.example.jobbackend.repository;

import com.example.jobbackend.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {
}