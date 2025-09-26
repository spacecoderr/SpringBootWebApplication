package com.springboot.week2.SpringBootWebApplication.advices;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
@Data
public class ApiResponse<T> {
    @JsonFormat(pattern = "hh:mm:ss dd-M-yyyy")
    private LocalDateTime timeStamp;
    private T data;
    private ApiError error;
    public ApiResponse() {
        this.timeStamp = LocalDateTime.now();
    }

    public ApiResponse(T data) {
        this.timeStamp = LocalDateTime.now();
        this.data = data;
    }

    // Constructor for error responses
    public ApiResponse(ApiError error) {
        this.timeStamp = LocalDateTime.now();
        this.error = error;
    }
}
