package com.springboot.jobapp.exceptions;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(JobNotFoundException.class)
    public ResponseEntity<Map<String,Object>> handleJobNotFoundException(JobNotFoundException ex){
        Map<String,Object> errorResponse=new HashMap<>();
        errorResponse.put("timestamp", LocalDateTime.now());
        errorResponse.put("HTTP Status", HttpStatus.NOT_FOUND.value());
        errorResponse.put("Error Message", "Job Not Found");
        errorResponse.put("Exception ",ex.getMessage());

        return  new ResponseEntity<>(errorResponse,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<Map<String,Object>> handleUserNotFoundException(UserNotFoundException ex){
        Map<String,Object> errorResponse=new HashMap<>();
        errorResponse.put("timestamp", LocalDateTime.now());
        errorResponse.put("HTTP Status", HttpStatus.NOT_FOUND.value());
        errorResponse.put("Error Message", "User Not Found");
        errorResponse.put("Exception ",ex.getMessage());
        return  new ResponseEntity<>(errorResponse,HttpStatus.NOT_FOUND);
    }





    @ExceptionHandler(Throwable.class)
    public ResponseEntity<Map<String, Object>> catchAll(Throwable ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of(
                        "error", "FALLBACK",
                        "message", ex.getMessage()
                ));
    }

}
