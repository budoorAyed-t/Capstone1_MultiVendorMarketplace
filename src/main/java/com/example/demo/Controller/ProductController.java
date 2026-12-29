package com.example.demo.Controller;

import com.example.demo.Api.ApiResponse;
import com.example.demo.Model.Product;
import com.example.demo.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping("/get")
    public ResponseEntity<?> getProducts(){
        return ResponseEntity.status(200).body(productService.getProducts());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addProduct(@RequestBody@Valid Product product, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        int response = productService.addProduct(product);
        if (response == -1)
            return ResponseEntity.status(400).body(new ApiResponse("The product already exist."));
        if (response == -2)
            return ResponseEntity.status(400).body(new ApiResponse("The category you are referring to is not found."));

        return ResponseEntity.status(200).body(new ApiResponse("A new product has been added successfully."));
    }

    @PutMapping("/update/{ID}")
    public ResponseEntity<?> updateProduct(@PathVariable String ID, @RequestBody@Valid Product product, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        int response = productService.updateProduct(ID, product);
        if (response == -1)
            return ResponseEntity.status(400).body(new ApiResponse("Product not found."));
        else if(response == -2)
            return ResponseEntity.status(400).body(new ApiResponse("The category you are referring to is not found."));

        return ResponseEntity.status(200).body(new ApiResponse("The product data had been updated successfully."));
    }

    @DeleteMapping("/delete/{productID}")
    public ResponseEntity<?> deleteProduct(@PathVariable String productID){
        if (productService.deleteProduct(productID)){
            return ResponseEntity.status(200).body(new ApiResponse("The product has been deleted successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Product not found."));
    }

    @GetMapping("/recommend-in-price-range/{categoryName}/{minPrice}/{maxPrice}")
    public ResponseEntity<?> recommendProductsInPriceRange(@PathVariable String categoryName, @PathVariable int minPrice, @PathVariable int maxPrice){
        int response = productService.validateRecommendProductsInPriceRangeAttributes(categoryName, minPrice, maxPrice);
        if (response == -1)
            return ResponseEntity.status(400).body(new ApiResponse("Category not found."));
        if (response == -2)
            return ResponseEntity.status(400).body(new ApiResponse("The minimum price must be a positive value."));
        if (response == -3)
            return ResponseEntity.status(400).body(new ApiResponse("The maximum price must be a positive value."));
        if (response == -4)
            return ResponseEntity.status(400).body(new ApiResponse("The minimum price must be less than maximum price."));

        return ResponseEntity.status(200).body(productService.recommendProductsInPriceRange(categoryName, minPrice, maxPrice));
    }

    /*@GetMapping("/get-by-category-name/{categoryName}")
    public ResponseEntity<?> getProductsByCategory(@PathVariable String categoryName){
        if (!categoryName.matches("^[a-zA-Z][a-zA-Z ']*.{3,29}$"))
            return ResponseEntity.status(400).body(new ApiResponse("The category name is invalid."));
        if (productService.getCategoryByCategoryName(categoryName) == null)
            return ResponseEntity.status(400).body(new ApiResponse("Product not found."));
        if (productService.getProductsByCategoryName(categoryName).isEmpty()){
            return ResponseEntity.status(200).body(new ApiResponse("There are no products in the '"+categoryName+"' category yet."));
        }
        return ResponseEntity.status(200).body(productService.getProductsByCategoryName(categoryName));
    }*/





















    /*@PostMapping("/adds")
    public void addProducts(){
        productService.addProducts();
    }*/
}
