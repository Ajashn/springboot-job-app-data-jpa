package com.springboot.jobapp.service;

import com.springboot.jobapp.model.User;
import com.springboot.jobapp.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    UserRepo userRepo;

    public ResponseEntity<String> registerUser(User user){
        userRepo.findByEmail(user.getEmail()).ifPresent(u -> {
            throw new RuntimeException("User with email " + user.getEmail() + " already exists");
        });
            userRepo.save(user);
        return  new ResponseEntity<>("User registered successfully", HttpStatus.OK);
    }


    public ResponseEntity<String> userLogin(String email, String password) {
        User user = userRepo.findByEmail(email).orElseThrow(() ->
                new RuntimeException("user not found"));

        if(user.getPassword().equals(password)){
            return new ResponseEntity<>("User logged in successfully",HttpStatus.ACCEPTED);
        }
        else{
            throw new RuntimeException("Invalid credentials");
        }
    }

}
