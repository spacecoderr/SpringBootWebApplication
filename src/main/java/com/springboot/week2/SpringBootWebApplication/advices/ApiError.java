package com.springboot.week2.SpringBootWebApplication.advices;

import lombok.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@Data
@Builder
public class ApiError {
    private HttpStatus status;
    private String message;

}
