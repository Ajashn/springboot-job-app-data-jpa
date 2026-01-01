package com.springboot.jobapp.service;

import com.springboot.jobapp.exceptions.JobNotFoundException;
import com.springboot.jobapp.model.Job;
import com.springboot.jobapp.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    @Autowired
    public JobRepo repo;

    public List<Job> getAllJobs() {
        return repo.findAll();
    }

    public void addJob(Job jobPost) {
        repo.save(jobPost);

    }

    public Job getJob(int postId) {

        return repo.findById(postId)
                .orElseThrow(() ->
                        new JobNotFoundException(
                                "Job with id " + postId + "is not Found"
                        )
                );
    }

    public void updateJob(Job jobPost) {
        if (!repo.existsById(jobPost.getPostId())) {
            throw new JobNotFoundException(
                    "Job with id " + jobPost.getPostId() + " does not exist"
            );
        }

        repo.save(jobPost);

    }

    public void deleteJob(int postId) {
        if (!repo.existsById(postId)) {
            throw new JobNotFoundException(
                    "Job with id " + postId + " does not exist"
            );
        }

        repo.deleteById(postId);
    }


}
