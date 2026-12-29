package com.example.demo.Controller;

import com.example.demo.Api.ApiResponse;
import com.example.demo.Model.User;
import com.example.demo.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getUsers(){
        return ResponseEntity.status(200).body(userService.getUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody@Valid User user, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        int response = userService.addUser(user);
        if (response == -1)
            return ResponseEntity.status(400).body(new ApiResponse("The user is already has an account."));
        if (response == -2)
            return ResponseEntity.status(400).body(new ApiResponse("The email address is already in use."));

        return ResponseEntity.status(200).body(new ApiResponse("A new user has been added successfully."));
    }

    @PutMapping("/update/{userID}")
    public ResponseEntity<?> updateUser(@PathVariable String userID, @RequestBody@Valid User user, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        int response = userService.updateUser(userID, user);
        if (response == -1)
            return ResponseEntity.status(400).body(new ApiResponse("User not found."));
        if (response == -2)
            return ResponseEntity.status(400).body(new ApiResponse("The new email address is already in use."));

        return ResponseEntity.status(200).body(new ApiResponse("The user data has been updated successfully."));
    }

    @DeleteMapping("/delete/{userID}")
    public ResponseEntity<?> deleteUser(@PathVariable String userID){
        if (userService.deleteUser(userID)){
            return ResponseEntity.status(200).body(new ApiResponse("The user has been deleted successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User not found."));
    }

    @PutMapping("/purchase/{userID}/{productID}/{merchantID}")
    public ResponseEntity<?> purchaseProduct(@PathVariable String userID, @PathVariable String productID, @PathVariable String merchantID){
        int response = userService.purchaseProduct(userID, productID, merchantID);
        if (response == -1)
            return ResponseEntity.status(400).body(new ApiResponse("User not found."));
        if (response == -8)
            return ResponseEntity.status(400).body(new ApiResponse("Enter the product ID in an 8-digit format."));
        if (response == -9)
            return ResponseEntity.status(400).body(new ApiResponse("Enter the merchant ID in an 6-digit format."));
        if (response == -2)
            return ResponseEntity.status(400).body(new ApiResponse("Purchases cannot be made from an admin account."));
        if (response == -3)
            return ResponseEntity.status(400).body(new ApiResponse("Product not found."));
        if (response == -4)
            return ResponseEntity.status(400).body(new ApiResponse("Merchant not found."));
        if (response == -5)
            return ResponseEntity.status(400).body(new ApiResponse("The product is not available in the merchant's store."));
        if (response == -6)
            return ResponseEntity.status(400).body(new ApiResponse("The product is out of stock."));
        if (response == -7)
            return ResponseEntity.status(400).body(new ApiResponse("The balance is low, the purchase cannot be completed."));

        return ResponseEntity.status(200).body(new ApiResponse("The purchase was completed successfully."));
    }

    @GetMapping("/present-ideas/{categoryName}/{numberOfIdeas}/{budget}")
    public ResponseEntity<?> getPresentIdeas(@PathVariable String categoryName, @PathVariable int numberOfIdeas, @PathVariable double budget){
        int response = userService.validGetPresentIdeasValues(categoryName, numberOfIdeas, budget);
        if (response == -1)
            return ResponseEntity.status(400).body(new ApiResponse("The category name is invalid."));
        if (response == -2)
            return ResponseEntity.status(400).body(new ApiResponse("The number of ideas must be at least 1."));
        if (response == -3)
            return ResponseEntity.status(400).body(new ApiResponse("The present budget must be higher than zero."));
        if (response == -4)
            return ResponseEntity.status(400).body(new ApiResponse("Category not found."));

        return ResponseEntity.status(200).body(userService.getPresentIdeas(categoryName, numberOfIdeas, budget));
    }

    @GetMapping("/get-recommendations/{userID}")
    public ResponseEntity<?> getRecommendations(@PathVariable String userID){
        if (userService.getRecommendations(userID).isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("There are no previous user purchases to use for recommendations."));
        }
        return ResponseEntity.status(200).body(userService.getRecommendations(userID));
    }

















    /*@PostMapping("/adds")
    public void addUsers(){
        userService.addUsers();
    }
    @PostMapping("/stock-store")
    public void stockStore(){
        userService.stockStore();
    }*/

}
