package com.springboot.jobapp.model;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "technologies")
public class Technology {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String name; // Java, Spring Boot, React

    @ManyToMany(mappedBy = "technologies")
    private Set<UserProfile> userProfiles = new HashSet<>();

    // getters & setters
}
