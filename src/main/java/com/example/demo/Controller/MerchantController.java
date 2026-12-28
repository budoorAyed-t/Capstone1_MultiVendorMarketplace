package com.example.demo.Controller;

import com.example.demo.Api.ApiResponse;
import com.example.demo.Model.Merchant;
import com.example.demo.Service.MerchantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/merchant")
@RequiredArgsConstructor
public class MerchantController {
    private final MerchantService merchantService;

    public ResponseEntity<?> getMerchants(){
        return ResponseEntity.status(200).body(merchantService.getMerchants());
    }

    public ResponseEntity<?> addMerchant(@RequestBody@Valid Merchant merchant, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        merchantService.addMerchant(merchant);
        return ResponseEntity.status(200).body(new ApiResponse("A new merchant has been added successfully."));
    }

    public ResponseEntity<?> updateMerchant(@PathVariable String ID, @RequestBody@Valid Merchant merchant, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if (merchantService.updateMerchant(ID, merchant)){
            return ResponseEntity.status(200).body(new ApiResponse("The merchant data has been updated successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Merchant not found."));
    }

    public ResponseEntity<?> deleteMerchant(@PathVariable String ID){
        if (merchantService.deleteMerchant(ID)){
            return ResponseEntity.status(200).body(new ApiResponse("The merchant has been deleted successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Merchant not found."));
    }
}
