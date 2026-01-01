package com.springboot.jobapp.repo;

import com.springboot.jobapp.model.Job;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;


@Repository
public interface JobRepo extends JpaRepository<Job,Integer> {

}

