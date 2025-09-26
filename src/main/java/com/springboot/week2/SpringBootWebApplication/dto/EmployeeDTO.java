package com.springboot.week2.SpringBootWebApplication.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.springboot.week2.SpringBootWebApplication.annotations.EmployeeRoleValidation;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {
    private Long id;
    @NotBlank(message = "Required field in Employee: name")
    @Size(min = 3,max = 10,message = "Number of characters in name should range:[3,10")
    private String name;
    @Email(message="Should be a valid email")
    private String email;
    @Max(value=80,message = "Shouldn't be greater than 80")
    @Min(value=18,message = "Age of employee can't be less than 18")
    private Integer age;
    @NotBlank(message = "Role can't be blank")
    //@Pattern(regexp = "^(ADMIN|USER)$",message = "Role of employee can be USER or ADMIN")
    @EmployeeRoleValidation
    private String role;
    private LocalDateTime dateOfJoining;
    @JsonProperty("isActive")
    private Boolean isActive;
}


