package com.example.demo.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Product {
    @NotEmpty(message = "ID field cannot be empty.")
    @Pattern(regexp = "^[1-9][0-9]*$", message = "The ID consists of only numbers, and cannot start with '0'.")
    @Size(min = 8, max =8, message = "The ID consists of exactly 8 numbers.")
    private String ID;
    @NotEmpty(message = "Name field cannot be empty.")
    @Pattern(regexp = "[a-zA-Z][a-zA-Z 0-9_)('-]*$", message = "The name must begin with a letter and may contain letters, numbers, and special characters as '-_()'..")
    @Size(min= 4, message = "The name must be at least 4 characters long.")
    @Size(max = 100, message = "The name cannot exceed 100 characters.")
    private String name;
    @NotNull(message = "Price field cannot be empty.")
    @Positive(message = "The price must be a positive value. A value greater than zero.")
    private double price;
    @NotEmpty(message = "Category ID field cannot be empty.")
    @Pattern(regexp = "^[1-9][0-9]*$", message = "The category ID consists of only numbers, and cannot start with '0'.")
    @Size(min = 4, max = 4, message = "The category ID consists of exactly 4 numbers.")
    private String categoryID;
}
