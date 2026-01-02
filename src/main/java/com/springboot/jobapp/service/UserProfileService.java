package com.springboot.jobapp.service;


import com.springboot.jobapp.exceptions.UserNotFoundException;
import com.springboot.jobapp.model.User;
import com.springboot.jobapp.model.UserProfile;
import com.springboot.jobapp.repo.UserProfileRepo;
import com.springboot.jobapp.repo.UserRepo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class UserProfileService {

    private UserRepo userRepo;

    private UserProfileRepo userProfileRepo;

    public UserProfileService(UserRepo repo, UserProfileRepo userProfileRepo) {
        this.userRepo = repo;
        this.userProfileRepo = userProfileRepo;
    }

    public ResponseEntity<String> createProfile(Long userId, UserProfile profile) {
        User user = userRepo.findById(userId).orElseThrow(() -> new UserNotFoundException("user with id" + userId + " is not found"));

        if (user.getProfile() != null) {
            throw new RuntimeException("user profile already exists");
        }

        profile.setUser(user);
        user.setProfile(profile);

        userProfileRepo.save(profile);
        return new ResponseEntity<>("Profile saved successfully", HttpStatus.OK);
    }
}
