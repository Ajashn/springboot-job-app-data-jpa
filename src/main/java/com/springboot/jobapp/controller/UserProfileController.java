package com.springboot.jobapp.controller;


import com.springboot.jobapp.model.UserProfile;
import com.springboot.jobapp.service.UserProfileService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/profiles")
public class UserProfileController {

    private UserProfileService profileService;

    public UserProfileController(UserProfileService profileService) {
        this.profileService = profileService;
    }

    @PostMapping("/{userId}")
    public ResponseEntity<String> createProfile(@PathVariable Long userId,
                                                @RequestBody UserProfile profile)
    {
        return profileService.createProfile(userId,profile);
    }
}
