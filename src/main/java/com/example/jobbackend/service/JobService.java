package com.example.jobbackend.service;

import com.example.jobbackend.model.Job;
import com.example.jobbackend.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepository repository;

    public Job addJob(Job job) {
        return repository.save(job);
    }

    public List<Job> getAllJobs() {
        return repository.findAll();
    }

    public void deleteJob(Long id) {
        repository.deleteById(id);
    }
}