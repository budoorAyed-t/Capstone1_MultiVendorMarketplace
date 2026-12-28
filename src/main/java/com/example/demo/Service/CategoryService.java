package com.example.demo.Service;

import com.example.demo.Model.Category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Objects;

@Service
public class CategoryService {
    private final ArrayList<Category> categories = new ArrayList<>();

    public ArrayList<Category> getCategories(){
        return categories;
    }

    public int addCategory(Category newCategory){
        if (getCategoryByID(newCategory.getID()) != null)
            return -1;
        if (getCategoryByName(newCategory.getName()) != null)
            return -2;
        categories.add(newCategory);
        return 1;
    }

    public int updateCategory(String ID, Category newCategory){
        Category category = getCategoryByID(ID);
        if (category == null)
            return -1;
        if (getCategoryByName(newCategory.getName()) != null && !getCategoryByName(newCategory.getName()).getID().equals(ID))
            return -2;
        category.setName(newCategory.getName());
        return 1;
    }

    public boolean deleteCategory(String ID){
        for (int i=0; i < categories.size(); i++){
            if (categories.get(i).getID().equals(ID)){
                categories.remove(i);
                return true;
            }
        }
        return false;
    }

    private Category getCategoryByID(String ID){
        for (Category category: categories){
            if (category.getID().equals(ID)){
                return category;
            }
        }
        return null;
    }

    private Category getCategoryByName(String name){
        for (Category category: categories) {
            if (category.getName().equals(name)) {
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
