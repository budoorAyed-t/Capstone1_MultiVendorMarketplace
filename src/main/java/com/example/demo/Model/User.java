package com.example.demo.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class User {
    //new User("111211", "Budoor Alghamdi", "ascdkfF&32", "budoor.alghamdi@gmail.com", "admin", 6000);
    @NotEmpty(message = "ID field cannot be empty.")
    @Pattern(regexp = "^[1-9][0-9]*$", message = "The ID consists of only numbers, and cannot start with '0'.")
    @Size(min = 6, max =6, message = "The ID consists of exactly 6 numbers.")
    private String ID;
    @NotEmpty(message = "Username field cannot be empty.")
    @Pattern(regexp = "[a-zA-Z][a-zA-Z ']*$", message = "The username consists of only letters.")
    @Size(min= 6, message = "The username must be at least 6 characters long.")
    @Size(max = 25, message = "The username cannot exceed 25 characters.")
    private String username;
    @NotEmpty(message = "Password field cannot be empty.")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%&!_-]).{8,20}$",
            message = "Password length must be 8 to 20 characters, contain at least 1 uppercase, 1 lowercase, 1 special character and 1 digit.")
    private String password;
    @NotEmpty(message = "Email field cannot be empty.")
    @Email
    @Pattern(regexp = "^[a-zA-Z][a-zA-Z0-9._-]*@[a-zA-Z]+mail.com$", message = "Email address should be in the format 'user@example.com'.")
    private String email;
    @NotEmpty(message = "Role field cannot be empty.")
    @Pattern(regexp = "^(?i)Admin(?-i)|(?i)Customer(?-i)$", message = "The role must be either 'Customer' or 'Admin'.")
    private String role;
    @NotNull(message = "Balance field cannot be empty.")
    @Positive(message = "The balance must be a positive value. A value greater than zero.")
    private double balance;
}

