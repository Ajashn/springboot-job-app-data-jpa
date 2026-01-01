package com.springboot.jobapp.controller;


import com.springboot.jobapp.service.JobService;
import com.springboot.jobapp.model.Job;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class JobController {


    @Autowired
    JobService service;
    @GetMapping("/hello")
    public String hello() {
        return "Hello from Job App";
    }

    @GetMapping("/jobPosts")
    public List<Job> getAllJobs() {
        return service.getAllJobs();

    }

    @GetMapping("/jobPost/{postId}")
    public Job getJob(@PathVariable int postId) {
        return service.getJob(postId);
    }

    @PostMapping("/jobPost")
    public Job addJob(@RequestBody Job jobPost) {
        service.addJob(jobPost);
        return service.getJob(jobPost.getPostId());
    }

    @PutMapping("/jobPost")
    public Job updateJob(@RequestBody Job jobPost) {
        service.updateJob(jobPost);
        return service.getJob(jobPost.getPostId());
    }

    @DeleteMapping("/jobPost/{postId}")
    public String deleteJob(@PathVariable int postId)
    {
        service.deleteJob(postId);
        return "Job Deleted";
    }
}
