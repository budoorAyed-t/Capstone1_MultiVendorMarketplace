package com.example.demo.Service;

import com.example.demo.Model.Category;
import com.example.demo.Model.Product;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final CategoryService categoryService;

    @Getter
    private final ArrayList<Product> products = new ArrayList<>();

    public int addProduct(Product product) {
        if (invalidCategoryID(product.getCategoryID()))
            return -2;
        products.add(product);
        return 1;
    }

    public int updateProduct(String ID, Product newProduct){
        if (invalidCategoryID(newProduct.getCategoryID()))
            return -2;
        for (Product product : products) {
            if (product.getID().equals(ID)) {
                product.setName(newProduct.getName());
                product.setPrice(newProduct.getPrice());
                product.setCategoryID(newProduct.getCategoryID());
                return 1;
            }
        }
        return -1;
    }

    public boolean deleteProduct(String ID){
        for (int i = 0; i < products.size(); i++){
            if (products.get(i).getID().equals(ID)){
                products.remove(i);
                return true;
            }
        }
        return false;
    }

    public double getPriceByID(String ID){
        for (Product product: products){
            if (product.getID().equals(ID)){
                return product.getPrice();
            }
        }
        return -1;
    }

    private boolean invalidCategoryID(String categoryID){
        for (Category category:  categoryService.getCategories()){
            if (category.getID().equals(categoryID)){
                return false;
            }
        }
        return true;
    }
}
