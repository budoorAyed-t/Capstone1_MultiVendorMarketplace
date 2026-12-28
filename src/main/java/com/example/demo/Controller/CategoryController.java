package com.example.demo.Controller;

import com.example.demo.Api.ApiResponse;
import com.example.demo.Model.Category;
import com.example.demo.Service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/category")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping("/dispaly")
    public ResponseEntity<?> getCategories(){
        return ResponseEntity.status(200).body(categoryService.getCategories());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCategory(@RequestBody@Valid Category category, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        categoryService.addCategory(category);
        return ResponseEntity.status(200).body(new ApiResponse("A new category has been added successfully."));
    }

    @PutMapping("/update/{ID}")
    public ResponseEntity<?> updateCategory(@PathVariable String ID, @RequestBody@Valid Category category, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if (categoryService.updateCategory(ID, category)){
            return ResponseEntity.status(200).body(new ApiResponse("The category data has been updated successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Category not found."));
    }

    @DeleteMapping("/delete/{ID}")
    public ResponseEntity<?> deleteCategory(@PathVariable String ID){
        if (categoryService.deleteCategory(ID)){
            return ResponseEntity.status(200).body(new ApiResponse("The category has been deleted successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Category not found."));
    }
}
