package com.example.demo.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MerchantStock {
    @NotEmpty(message = "ID field cannot be empty.")
    @Pattern(regexp = "^[1-9][0-9]*$", message = "The ID consists of only numbers, and cannot start with '0'.")
    @Size(min = 4, max = 4, message = "The ID consists of exactly 4 numbers.")
    private String ID;
    @NotEmpty(message = "Product ID field cannot be empty.")
    @Pattern(regexp = "^[1-9][0-9]*$", message = "The product ID consists of only numbers, and cannot start with '0'.")
    @Size(min = 8, max =8, message = "The product ID consists of exactly 8 numbers.")
    private String productID;
    @NotEmpty(message = "Merchant ID field cannot be empty.")
    @Pattern(regexp = "^[1-9][0-9]*$", message = "The merchant ID consists of only numbers, and cannot start with '0'.")
    @Size(min = 6, max =6, message = "The merchant ID consists of exactly 6 numbers.")
    private String merchantID;
    @NotNull(message = "Stock field cannot be empty.")
    @Min(value = 11, message = "The stock must consist of at least 11 items.")
    private int stock;
}
