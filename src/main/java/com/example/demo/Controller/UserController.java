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

    @GetMapping("/display")
    public ResponseEntity<?> getUsers(){
        return ResponseEntity.status(200).body(userService.getUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody@Valid User user, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        userService.addUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("A new user has been added successfully."));
    }

    @PutMapping("/update/{ID}")
    public ResponseEntity<?> updateUser(@PathVariable String ID, @RequestBody@Valid User user, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if (userService.updateUser(ID, user)){
            return ResponseEntity.status(200).body(new ApiResponse("The user data has been updated successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User not found."));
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
        int response = userService.purchaseProduct(ID, productID, merchantID);
        if (response == -1)
            return ResponseEntity.status(400).body(new ApiResponse("User not found."));
        if (response == -2)
            return ResponseEntity.status(400).body(new ApiResponse("Product not found."));
        if (response == -3)
            return ResponseEntity.status(400).body(new ApiResponse("Merchant not found."));
        if (response == -4)
            return ResponseEntity.status(400).body(new ApiResponse("The product is not available in the merchant's store."));
        if (response == -5)
            return ResponseEntity.status(400).body(new ApiResponse("The product is out of stock."));

        return ResponseEntity.status(200).body(new ApiResponse("The purchase was completed successfully."));
    }

}
