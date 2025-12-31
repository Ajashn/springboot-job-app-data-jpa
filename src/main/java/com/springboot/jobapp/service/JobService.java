package com.springboot.jobapp.service;

import com.springboot.jobapp.model.Job;
import com.springboot.jobapp.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    @Autowired
    public JobRepo repo;



    //method to return all JobPosts
    public List<Job> getAllJobs() {
        return repo.getAllJobs();
    }

    public void addJob(Job jobPost) {
        repo.addJob(jobPost);

    }

    public Job getJob(int postId) {
        return repo.getJob(postId);
    }

    public void updateJob(Job jobPost) {
        repo.updateJob(jobPost);

    }

    public void deleteJob(int postId) {
        repo.deleteJob(postId);

    }


}
