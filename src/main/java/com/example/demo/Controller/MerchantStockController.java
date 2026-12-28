package com.example.demo.Controller;

import com.example.demo.Api.ApiResponse;
import com.example.demo.Model.MerchantStock;
import com.example.demo.Service.MerchantStockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/merchant-stock")
@RequiredArgsConstructor
public class MerchantStockController {
    private final MerchantStockService merchantStockService;

    public ResponseEntity<?> getMerchantStocks(){
        return ResponseEntity.status(200).body(merchantStockService.getMerchantStocks());
    }

    public ResponseEntity<?> addMerchantStock(@RequestBody@Valid MerchantStock merchantStock, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        int response = merchantStockService.addMerchantStock(merchantStock);
        if (response == 1){
            return ResponseEntity.status(200).body(new ApiResponse("A new merchant stock has been added successfully."));
        }
        else if (response == -2){
            return ResponseEntity.status(400).body(new ApiResponse("The product you are referring to is not found."));
        }
        else if (response == -3){
            return ResponseEntity.status(400).body(new ApiResponse("The merchant you are referring to is not found."));
        }
        else{
            return ResponseEntity.status(400).body(new ApiResponse("The merchant and product you are referring to is already have a stock, try adding stock instead."));
        }
    }

    public ResponseEntity<?> updateMerchantStock(@PathVariable String ID, @RequestBody@Valid MerchantStock merchantStock, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        int response = merchantStockService.updateMerchantStock(ID, merchantStock);
        if (response == 1){
            return ResponseEntity.status(200).body(new ApiResponse("The merchant stock data has been updated successfully."));
        }
        else if (response == -2){
            return ResponseEntity.status(400).body(new ApiResponse("The product you are referring to is not found."));
        }
        else if (response == -3){
            return ResponseEntity.status(400).body(new ApiResponse("The merchant you are referring to is not found."));
        }
        else{
            return ResponseEntity.status(400).body(new ApiResponse("Merchant stock not found."));
        }
    }

    public ResponseEntity<?> deleteMerchantStock(@PathVariable String ID){
        if (merchantStockService.deleteMerchantStock(ID)){
            return ResponseEntity.status(200).body(new ApiResponse("The merchant stock has been deleted successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Merchant stock not found."));
    }

    public ResponseEntity<?> addStock(@PathVariable String productID, @PathVariable String merchantID, @PathVariable int stock){
        if (stock < 1){
            return ResponseEntity.status(400).body(new ApiResponse("The additional stock amount is invalid; it must be 1 or higher."));
        }
        if (merchantStockService.addStock(productID, merchantID, stock)){
            return ResponseEntity.status(200).body(new ApiResponse("The product stock quantity has been updated successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Merchant stock not found, try adding new merchant stock instead."));
    }
}
