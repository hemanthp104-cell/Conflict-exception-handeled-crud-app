package com.example.crudapp.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NegativeOrZero;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeRequest {

    @NotBlank(message = "Employee must have a name")
    private String name;

    @NotBlank(message = "Employee must have a mail id")
    @Email(message = "Please enter valid email id")
    private String email;

    @NotBlank(message = "Please provide department info")
    private String department;
}