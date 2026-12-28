package com.example.demo.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Category {
    @NotEmpty(message = "ID field cannot be empty.")
    @Pattern(regexp = "^[1-9][0-9]*$", message = "The ID consists of only numbers, and cannot start with '0'.")
    @Size(min = 4, max = 4, message = "The ID consists of exactly 4 numbers.")
    private String ID;
    @NotEmpty(message = "Name field cannot be empty.")
    @Pattern(regexp = "[a-zA-Z][a-zA-Z ']*$", message = "The name consists of only letters.")
    @Size(min= 4, message = "The name must be at least 4 characters long.")
    @Size(max = 30, message = "The name cannot exceed 30 characters.")
    private String name;
}
