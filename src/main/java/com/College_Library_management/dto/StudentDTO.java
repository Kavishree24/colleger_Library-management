package com.College_Library_management.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentDTO {

    private Long id;
    @NotBlank(message = "name cannot be empty")
    private String name;
    @Email(message = "Email should be valid")
    private String email;
    @NotNull(message = "Department Id is required")
    private Long departmentId;
}
