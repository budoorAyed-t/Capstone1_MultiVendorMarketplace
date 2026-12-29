package com.example.demo.Service;

import com.example.demo.Model.Category;
import com.example.demo.Model.Product;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
@Getter
public class ProductService {
    private final CategoryService categoryService;

    private final ArrayList<Product> products = new ArrayList<>();

    public int addProduct(Product newProduct) {
        for (Product product: products)
            if (product.getID().equals(newProduct.getID()))
                return -1;
        if (invalidCategoryID(newProduct.getCategoryID()))
            return -2;
        products.add(newProduct);
        return 1;
    }

    public int updateProduct(String productID, Product newProduct){
        if (invalidCategoryID(newProduct.getCategoryID()))
            return -2;
        for (Product product : products) {
            if (product.getID().equals(productID)) {
                product.setName(newProduct.getName());
                product.setPrice(newProduct.getPrice());
                product.setCategoryID(newProduct.getCategoryID());
                return 1;
            }
        }
        return -1;
    }

    public boolean deleteProduct(String productID){
        for (int i = 0; i < products.size(); i++){
            if (products.get(i).getID().equals(productID)){
                products.remove(i);
                return true;
            }
        }
        return false;
    }

    public double getProductPriceByID(String productID){
        for (Product product: products){
            if (product.getID().equals(productID)){
                return product.getPrice();
            }
        }
        return -1;
    }

    public Product getProductByID(String productID){
        for (Product product: products){
            if (product.getID().equals(productID))
                return product;
        }
        return null;
    }

    public int validateRecommendProductsInPriceRangeAttributes(String categoryName, int minPrice, int maxPrice){
        if (!categoryName.equals("alls") && getCategoryByCategoryName(categoryName) == null)
            return -1; // category not found
        if (minPrice < 1)
            return -2; // invali min price -negative value-
        if (maxPrice < 1)
            return -3; // invali max price -negative value-
        if (minPrice > maxPrice)
            return -4; // invalid range prices
        return 1;
    }

    public ArrayList<Product> recommendProductsInPriceRange(String categoryName, int minPrice, int maxPrice){
        if (validateRecommendProductsInPriceRangeAttributes(categoryName, minPrice, maxPrice) != 1){
            return null;
        }
        ArrayList<Product> recommendedProducts = new ArrayList<>();
        String categoryID = getCategoryByCategoryName(categoryName).getID();
        if (categoryName.equalsIgnoreCase("alls")) {
            for (Product product : products) {
                if (product.getCategoryID().equals(categoryID))
                    if (product.getPrice() >= minPrice && product.getPrice() <= maxPrice)
                        recommendedProducts.add(product);
            }
        }
        else {
            for (Product product : getProductsByCategoryName(categoryName)) {
                if (product.getCategoryID().equals(categoryID))
                    if (product.getPrice() >= minPrice && product.getPrice() <= maxPrice)
                        recommendedProducts.add(product);
            }
        }
        return recommendedProducts;
    }

    public ArrayList<Product> getProductsByCategoryName(String categoryName){
        Category category = getCategoryByCategoryName(categoryName);
        ArrayList<Product> productsByCategory = new ArrayList<>();
        for (Product product: products){
            if (product.getCategoryID().equals(category.getID()))
                productsByCategory.add(product);
        }
        return productsByCategory;
    }

    public Category getCategoryByCategoryName(String categoryName){
        return categoryService.getCategoryByName(categoryName);
    }

    private boolean invalidCategoryID(String categoryID){
        for (Category category:  categoryService.getCategories()){
            if (category.getID().equals(categoryID)){
                return false;
            }
        }
        return true;
    }














    /*public void addCategories(){
        addCategory(new Category("1121", "Hair"));
        addCategory(new Category("1122", "Makeup"));
        addCategory(new Category("1123", "Electronics"));
        addCategory(new Category("1124", "Shoes"));
        addCategory(new Category("1125", "Garden"));
        addCategory(new Category("1126", "Food"));
    }*/





    /*public void stockStore(){
        categoryService.addCategories();
        addProducts();
    }

    public void addProducts(){
        addProduct(new Product("11114321", "Hair Mask", 54.8, "1121"));
        addProduct(new Product("11114423", "Hair Strainer", 423.35, "1121"));
        addProduct(new Product("11156423", "Eye Shadow", 550.45, "1122"));
        addProduct(new Product("11156423", "Eye liner", 65.67, "1122"));
        addProduct(new Product("11656423", "Television", 4500.100, "1123"));
        addProduct(new Product("11656423", "Desktop Screen", 790.80, "1123"));
        addProduct(new Product("11691423", "Running Shoes", 1090.90, "1124"));
        addProduct(new Product("11698123", "Walking Shoes", 811.98, "1124"));
        addProduct(new Product("11676622", "Outside Chairs (set of 4)", 544.43, "1125"));
        addProduct(new Product("11797623", "Gardening Tools", 250.40, "1125"));
        addProduct(new Product("19633324", "Rice -10 kilos-", 60.11, "1126"));
        addProduct(new Product("19213376", "All Purpose Flour -10 kilos-", 32.50, "1126"));
        addProduct(new Product("10213376", "Desktop White Screen", 450, "1744"));
    }*/
}
