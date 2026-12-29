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

    @PutMapping("/update/{ID}")
    public ResponseEntity<?> updateUser(@PathVariable String ID, @RequestBody@Valid User user, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        int response = userService.updateUser(ID, user);
        if (response == -1)
            return ResponseEntity.status(400).body(new ApiResponse("User not found."));
        if (response == -2)
            return ResponseEntity.status(400).body(new ApiResponse("The new email address is already in use."));

        return ResponseEntity.status(200).body(new ApiResponse("The user data has been updated successfully."));
    }

    @DeleteMapping("/delete/{ID}")
    public ResponseEntity<?> deleteUser(@PathVariable String ID){
        if (userService.deleteUser(ID)){
            return ResponseEntity.status(200).body(new ApiResponse("The user has been deleted successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User not found."));
    }

    @PutMapping("/purchase/{ID}/{productID}/{merchantID}")
    public ResponseEntity<?> purchaseProduct(@PathVariable String ID, @PathVariable String productID, @PathVariable String merchantID){
        if (!productID.matches("^[1-9][0-9]{7}$"))
            return ResponseEntity.status(400).body(new ApiResponse("Enter the product ID in an 8-digit format."));
        if (!merchantID.matches("^[1-9][0-9]{5}$"))
            return ResponseEntity.status(400).body(new ApiResponse("Enter the merchant ID in an 6-digit format."));
        int response = userService.purchaseProduct(ID, productID, merchantID);
        if (response == -1)
            return ResponseEntity.status(400).body(new ApiResponse("User not found."));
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
        if (!categoryName.matches("^[a-zA-Z][a-zA-Z ']*.{3,29}$"))
            return ResponseEntity.status(400).body(new ApiResponse("The category name is invalid."));
        if (numberOfIdeas < 1)
            return ResponseEntity.status(400).body(new ApiResponse("The number of ideas must be at least 1."));
        if (budget < 1)
            return ResponseEntity.status(400).body(new ApiResponse("The present budget must be higher than zero."));
        if (categoryName.equalsIgnoreCase("alls") || userService.validCategoryName(categoryName)) {
            return ResponseEntity.status(200).body(userService.getPresentIdeas(categoryName, numberOfIdeas, budget));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Category not found."));
    }

    @GetMapping("/get-recommendations")
    public ResponseEntity<?> getRecommendations(){
        if (userService.getPurchases().isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("There are no previous purchases for recommendations."));
        }
        return ResponseEntity.status(200).body(userService.getRecommendations());
    }

















    @PostMapping("/adds")
    public void addUsers(){
        userService.addUsers();
    }
    @PostMapping("/stock-store")
    public void stockStore(){
        userService.stockStore();
    }

}
