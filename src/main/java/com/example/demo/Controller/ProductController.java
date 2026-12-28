package com.example.demo.Controller;

import com.example.demo.Api.ApiResponse;
import com.example.demo.Model.Product;
import com.example.demo.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    public ResponseEntity<?> getProducts(){
        return ResponseEntity.status(200).body(productService.getProducts());
    }

    public ResponseEntity<?> addProduct(@RequestBody@Valid Product product, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if (productService.addProduct(product) == 1){
            return ResponseEntity.status(200).body(new ApiResponse("A new product has been added successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("The category you are referring to is not found."));
    }

    public ResponseEntity<?> updateProduct(@PathVariable String ID, @RequestBody@Valid Product product, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        int response = productService.updateProduct(ID, product);
        if (response == 1){
            return ResponseEntity.status(200).body(new ApiResponse("The product data had been updated successfully."));
        }
        else if(response == -2){
            return ResponseEntity.status(400).body(new ApiResponse("The category you are referring to is not found."));
        }
        else{
            return ResponseEntity.status(400).body(new ApiResponse("Product not found."));
        }
    }

    public ResponseEntity<?> deleteProduct(@PathVariable String ID){
        if (productService.deleteProduct(ID)){
            return ResponseEntity.status(200).body(new ApiResponse("The product has been deleted successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Product not found."));
    }
}
