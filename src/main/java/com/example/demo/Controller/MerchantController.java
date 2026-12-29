package com.example.demo.Controller;

import com.example.demo.Api.ApiResponse;
import com.example.demo.Model.Merchant;
import com.example.demo.Service.MerchantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/merchant")
@RequiredArgsConstructor
public class MerchantController {
    private final MerchantService merchantService;

    @GetMapping("/get")
    public ResponseEntity<?> getMerchants(){
        return ResponseEntity.status(200).body(merchantService.getMerchants());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchant(@RequestBody@Valid Merchant merchant, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if (merchantService.addMerchant(merchant))
            return ResponseEntity.status(200).body(new ApiResponse("A new merchant has been added successfully."));

        return ResponseEntity.status(400).body(new ApiResponse("The merchant already exist."));
    }

    @PutMapping("/update/{merchantID}")
    public ResponseEntity<?> updateMerchant(@PathVariable String merchantID, @RequestBody@Valid Merchant merchant, Errors errors){
        if (errors.hasErrors()){
            FieldError fieldError = errors.getFieldError();
            assert fieldError != null;
            return ResponseEntity.status(400).body(fieldError.getDefaultMessage());
        }
        if (merchantService.updateMerchant(merchantID, merchant)){
            return ResponseEntity.status(200).body(new ApiResponse("The merchant data has been updated successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Merchant not found."));
    }

    @DeleteMapping("/delete/{merchantID}")
    public ResponseEntity<?> deleteMerchant(@PathVariable String merchantID){
        if (merchantService.deleteMerchant(merchantID)){
            return ResponseEntity.status(200).body(new ApiResponse("The merchant has been deleted successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Merchant not found."));
    }
}
