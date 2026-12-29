package com.example.demo.Service;

import com.example.demo.Model.Category;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Getter
@Service
public class CategoryService {
    private final ArrayList<Category> categories = new ArrayList<>();

    public int addCategory(Category newCategory){
        if (getCategoryByID(newCategory.getID()) != null)
            return -1;
        if (getCategoryByName(newCategory.getName()) != null)
            return -2;
        categories.add(newCategory);
        return 1;
    }

    public int updateCategory(String categoryID, Category newCategory){
        Category category = getCategoryByID(categoryID);
        if (category == null)
            return -1;
        if (getCategoryByName(newCategory.getName()) != null && !getCategoryByName(newCategory.getName()).getID().equals(categoryID))
            return -2;
        category.setName(newCategory.getName());
        return 1;
    }

    public boolean deleteCategory(String categoryID){
        for (int i=0; i < categories.size(); i++){
            if (categories.get(i).getID().equals(categoryID)){
                categories.remove(i);
                return true;
            }
        }
        return false;
    }

    private Category getCategoryByID(String categoryID){
        for (Category category: categories){
            if (category.getID().equals(categoryID)){
                return category;
            }
        }
        return null;
    }

    public Category getCategoryByName(String categoryName){
        for (Category category: categories) {
            if (category.getName().equalsIgnoreCase(categoryName)) {
                return category;
            }
        }
        return null;
    }



















     public void addCategories(){
         addCategory(new Category("1121", "Hair"));
         addCategory(new Category("1122", "Makeup"));
         addCategory(new Category("1123", "Electronics"));
         addCategory(new Category("1124", "Shoes"));
         addCategory(new Category("1125", "Garden"));
         addCategory(new Category("1126", "Food"));
     }
}
