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

    @GetMapping("/get")
    public ResponseEntity<?> getCategories(){
        return ResponseEntity.status(200).body(categoryService.getCategories());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCategory(@RequestBody@Valid Category category, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        int response = categoryService.addCategory(category);
        if (response == -1)
            return ResponseEntity.status(400).body(new ApiResponse("The category already exists."));
        if (response == -2)
            return ResponseEntity.status(400).body(new ApiResponse("A category with the same name already exists."));

        return ResponseEntity.status(200).body(new ApiResponse("A new category has been added successfully."));
    }

    @PutMapping("/update/{categoryID}")
    public ResponseEntity<?> updateCategory(@PathVariable String categoryID, @RequestBody@Valid Category category, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        int response = categoryService.updateCategory(categoryID, category);
        if (response == -1)
            return ResponseEntity.status(400).body(new ApiResponse("Category not found."));
        if (response == -2)
            return ResponseEntity.status(400).body(new ApiResponse("A category with the same new name already exists."));

        return ResponseEntity.status(200).body(new ApiResponse("The category data has been updated successfully."));
    }

    @DeleteMapping("/delete/{categoryID}")
    public ResponseEntity<?> deleteCategory(@PathVariable String categoryID){
        if (categoryService.deleteCategory(categoryID)){
            return ResponseEntity.status(200).body(new ApiResponse("The category has been deleted successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Category not found."));
    }

















    /*@PostMapping("/adds")
    public void addCategories(){
        categoryService.addCategories();
    }*/
}
