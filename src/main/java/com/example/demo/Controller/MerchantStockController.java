package com.example.demo.Controller;

import com.example.demo.Api.ApiResponse;
import com.example.demo.Model.MerchantStock;
import com.example.demo.Service.MerchantStockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/merchant-stock")
@RequiredArgsConstructor
public class MerchantStockController {
    private final MerchantStockService merchantStockService;

    @GetMapping("/get")
    public ResponseEntity<?> getMerchantStocks(){
        return ResponseEntity.status(200).body(merchantStockService.getMerchantStocks());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchantStock(@RequestBody@Valid MerchantStock merchantStock, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if (merchantStock.getStock() < 11)
            return ResponseEntity.status(400).body(new ApiResponse("The product stock must consist of at least 11 items at start."));
        int response = merchantStockService.addMerchantStock(merchantStock);
        if (response == -1)
            return ResponseEntity.status(400).body(new ApiResponse("The merchant stock already exist."));
        if (response == -2)
            return ResponseEntity.status(400).body(new ApiResponse("The product you are referring to is not found."));
        if (response == -3)
            return ResponseEntity.status(400).body(new ApiResponse("The merchant you are referring to is not found."));
        if (response == -4)
            return ResponseEntity.status(400).body(new ApiResponse("The merchant and product you are referring to is already have a stock, try adding stock instead."));

        return ResponseEntity.status(200).body(new ApiResponse("A new merchant stock has been added successfully."));
    }

    @PutMapping("/update/{ID}")
    public ResponseEntity<?> updateMerchantStock(@PathVariable String ID, @RequestBody@Valid MerchantStock merchantStock, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        int response = merchantStockService.updateMerchantStock(ID, merchantStock);
        if (response == -1){
            return ResponseEntity.status(400).body(new ApiResponse("Merchant stock not found."));
        }
        else if (response == -2){
            return ResponseEntity.status(400).body(new ApiResponse("The product you are referring to is not found."));
        }
        else if (response == -3){
            return ResponseEntity.status(400).body(new ApiResponse("The merchant you are referring to is not found."));
        }
        return ResponseEntity.status(200).body(new ApiResponse("The merchant stock data has been updated successfully."));
    }

    @DeleteMapping("/delete/{ID}")
    public ResponseEntity<?> deleteMerchantStock(@PathVariable String ID){
        if (merchantStockService.deleteMerchantStock(ID)){
            return ResponseEntity.status(200).body(new ApiResponse("The merchant stock has been deleted successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Merchant stock not found."));
    }

    @PutMapping("/add-stock/{productID}/{merchantID}/{stock}")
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
