package com.springboot.jobapp.repo;

import com.springboot.jobapp.model.Job;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class JobRepo {
    List<Job> jobs= new ArrayList<>() ;


    public JobRepo() {
        jobs.add(new Job(
                1,
                "Java Developer",
                "Backend development using Spring Boot",
                3,
                List.of("Java", "Spring Boot", "MySQL")
        ));

        jobs.add(new Job(
                2,
                "Frontend Developer",
                "UI development using React",
                2,
                List.of("React", "JavaScript", "HTML", "CSS")
        ));

        jobs.add(new Job(
                3,
                "DevOps Engineer",
                "CI/CD and cloud deployment",
                4,
                List.of("Docker", "Kubernetes", "AWS")
        ));
        jobs.add(new Job(
                4,
                "Python Developer",
                "Backend development using Django and Flask",
                2,
                List.of("Python", "Django", "Flask", "PostgreSQL")
        ));

        jobs.add(new Job(
                5,
                "Mobile App Developer",
                "Android application development using Kotlin",
                3,
                List.of("Kotlin", "Android", "Firebase")
        ));

        jobs.add(new Job(
                6,
                "Data Engineer",
                "Data pipelines and big data processing",
                5,
                List.of("Python", "Spark", "Kafka", "AWS")
        ));
    }

    //method to get all jobs
        public List<Job> getAllJobs() {
            return jobs;
        }
        // method to save a job post object into arrayList
        public void addJob(Job job) {
            jobs.add(job);

        }
        //method to get a job by postId
        public Job getJob(int postId) {
            for (Job job : jobs) {
                if (job.getPostId() == postId) {
                    return job;
                }
            }

            return null;
        }

    public void updateJob(Job jobPost) {
        for (Job jobPost1 : jobs) {
            if (jobPost1.getPostId() == jobPost.getPostId()) {

                jobPost1.setPostProfile(jobPost.getPostProfile());
                jobPost1.setPostDesc(jobPost.getPostDesc());
                jobPost1.setReqExperience(jobPost.getReqExperience());
                jobPost.setTechStack(jobPost.getTechStack());

            }
        }


    }

    public void deleteJob(int postId) {
        jobs.removeIf(jobPost -> jobPost.getPostId() == postId);

    }
}

