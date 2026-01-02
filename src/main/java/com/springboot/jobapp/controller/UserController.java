package com.springboot.jobapp.controller;


import com.springboot.jobapp.model.User;
import com.springboot.jobapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody User user) {
        return userService.registerUser(user);
    }

    //   @PostMapping("/login")
//    public ResponseEntity<String> login(@RequestParam String email,
//                                        @RequestParam String password){
//        return userService.userLogin(email, password);
//    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String password = body.get("password");
        return userService.userLogin(email, password);
    }

}
