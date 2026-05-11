package com.example.jobbackend.controller;

import com.example.jobbackend.model.Job;
import com.example.jobbackend.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
@CrossOrigin(origins = "http://localhost:8081")
public class JobController {

    @Autowired
    private JobService service;

    @PostMapping("/add")
    public Job addJob(@RequestBody Job job) {
        return service.addJob(job);
    }

    @GetMapping("/all")
    public List<Job> getAllJobs() {
        return service.getAllJobs();
    }

    @DeleteMapping("/{id}")
    public void deleteJob(@PathVariable Long id) {
        service.deleteJob(id);
    }
}