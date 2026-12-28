package com.example.demo.Service;

import com.example.demo.Model.Category;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CategoryService {
    private final ArrayList<Category> categories = new ArrayList<>();

    public ArrayList<Category> getCategories(){
        return categories;
    }

    public void addCategory(Category category){
        categories.add(category);
    }

    public boolean updateCategory(String ID, Category newCategory){
        for (Category category: categories){
            if (category.getID().equals(ID)){
                category.setName(newCategory.getName());
                return true;
            }
        }
        return false;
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
}
