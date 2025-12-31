package com.springboot.jobapp.model;

import lombok.*;
import org.springframework.stereotype.Component;

import java.util.List;


@AllArgsConstructor
@NoArgsConstructor
@Data
@Component
public class Job {

    private int postId;
    private String postProfile;
    private String postDesc;
    private int reqExperience;
    private List<String> techStack;
}
