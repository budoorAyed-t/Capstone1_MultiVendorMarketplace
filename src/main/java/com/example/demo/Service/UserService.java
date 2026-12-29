package com.example.demo.Service;

import com.example.demo.Model.Product;
import com.example.demo.Model.User;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Objects;

@Service
@Getter
@RequiredArgsConstructor
public class UserService {
    private final MerchantStockService merchantStockService;
    private final ProductService productService;
    private final MerchantService merchantService;
    private final CategoryService categoryService;
    ArrayList<User> users = new ArrayList<>();
    ArrayList<ArrayList<Product>> purchases = new ArrayList<>();
    ArrayList<User> usersPurchases = new ArrayList<>();

    public int addUser(User newUser){
        for (User user: users){
            if (user.getID().equals(newUser.getID()))
                return -1; // ID is already in use
            if (user.getEmail().equalsIgnoreCase(newUser.getEmail()))
                return -2; // email is already in use
        }
        newUser.setUsername(newUser.getUsername().trim());
        users.add(newUser);
        return 1;
    }

    public int updateUser(String userID, User newUser){
        User user = getUserByID(userID);
        if (user == null)
            return -1; // user not found
        for (User user1: users){
            if (user1.getEmail().equalsIgnoreCase(newUser.getEmail()) && !(user1.getID().equals(userID)))
                return -2; // email is already in use
        }
        user.setUsername(newUser.getUsername());
        user.setPassword(newUser.getPassword());
        user.setEmail(newUser.getEmail());
        user.setRole(newUser.getRole());
        user.setBalance(newUser.getBalance());
        return 1;
    }

    public boolean deleteUser(String userID){
        for (int i = 0; i < users.size(); i++){
            if (users.get(i).getID().equals(userID)){
                users.remove(i);
                return true;
            }
        }
        return false;
    }

    private User getUserByID(String userID){
        for (User user: users){
            if (user.getID().equals(userID)){
                return user;
            }
        }
        return null;
    }

    public int purchaseProduct(String userID, String productID, String merchantID){
       User user = getUserByID(userID);
       if (user == null)
           return -1; // user not found
        if (!productID.matches("^[1-9][0-9]{7}$"))
            return -8;
        if (!merchantID.matches("^[1-9][0-9]{5}$"))
            return -9;
       Product product = productService.getProductByID(productID);
            if (user.getRole().equalsIgnoreCase("Admin"))
                return -2;
            if (product == null)
                return -3; // product not found
            if (merchantService.getMerchantByID(merchantID) == null)
                return -4; // merchant not found
            if (product.getPrice() <= user.getBalance()) { // the user balance is more than or equal product price
                int response = merchantStockService.decreaseStock(productID, merchantID, 1);
                if (response == -1)
                    return -5; // merchant stock not found
                if (response == -2)
                    return -6; // No stock remaining
                user.setBalance(user.getBalance() - product.getPrice());
                if (getUserPurchaseIndex(userID) != -1) {
                    purchases.get(getUserPurchaseIndex(userID)).add(product);
                    return 1;
                }
                usersPurchases.add(user);
                purchases.add(new ArrayList<Product>());
                purchases.get(purchases.size() - 1).add(product);
                return 1;// the purchase done successfully, product stock is less by 1, and product price is deducted from user balance.
            }
            else {
                return -7; // balance is low
            }
    }

    public int validGetPresentIdeasValues(String categoryName, int numberOfIdeas, double budget){
        if (!categoryName.matches("^[a-zA-Z][a-zA-Z ']*.{3,29}$") && !categoryName.equalsIgnoreCase("alls"))
            return -1;
        if (numberOfIdeas < 1)
            return -2;
        if (budget < 1)
            return -3;
        if (!validCategoryName(categoryName))
            return -4;
        return 1;
    }

    public ArrayList<ArrayList<Product>> getPresentIdeas(String categoryName, int numberOfIdeas, double budget) {
        ArrayList<Product> productsByCategory;
        if (categoryName.equalsIgnoreCase("alls")) {
            productsByCategory = productService.getProducts();
            if (productsByCategory.isEmpty()) return null;
        } else {
            productsByCategory = productService.getProductsByCategoryName(categoryName);
            if (productsByCategory.isEmpty()) return null;
        }
        ArrayList<ArrayList<Product>> presentIdeas = new ArrayList<>();
        for (int i = 0; i < productsByCategory.size(); i++) { //i <= numberOfIdeas &&
            int probabilities = (int) Math.pow(2, (productsByCategory.size() - i) - 1);
            ArrayList<Product> presentIdea = new ArrayList<>();
            double balance = budget;
            for (int j = i + 1; j < productsByCategory.size() && j <= probabilities; j++) { //i <= numberOfIdeas &&
                presentIdea = new ArrayList<>();
                balance = budget;
                if (productsByCategory.get(i).getPrice() <= balance) {
                    presentIdea.add(productsByCategory.get(i));
                    balance -= productsByCategory.get(i).getPrice();
                }
                for (int k = j; k <= productsByCategory.size() - j && balance > 0; k++) {
                    if (productsByCategory.get(k).getPrice() <= balance) {
                        presentIdea.add(productsByCategory.get(k));
                        balance -= productsByCategory.get(k).getPrice();
                    }
                }
                if (presentIdeas.size() == numberOfIdeas)
                    return presentIdeas;
                if (notDoubles(presentIdeas, presentIdea) && !presentIdea.isEmpty())
                    presentIdeas.add(presentIdea);
            }
            if (productsByCategory.get(i).getPrice() <= balance && presentIdeas.size() != numberOfIdeas) {
                presentIdea = new ArrayList<>();
                presentIdea.add(productsByCategory.get(i));
                if (notDoubles(presentIdeas, presentIdea)) {
                    presentIdeas.add(presentIdea);
                }
            }
        }
        return presentIdeas;
    }

    public ArrayList<Product> getRecommendations(String userID){
        if (getUserPurchaseIndex(userID) == -1)
            return null;
        ArrayList<Product> recommendations = new ArrayList<>();
        for (Product purchase: purchases.get(getUserPurchaseIndex(userID))){
            for (Product product: productService.getProducts()){
                if (purchase.getCategoryID().equals(product.getCategoryID()) && !purchase.getID().equals(product.getID()))
                    recommendations.add(product);
            }
        }
        return recommendations;
    }


    public boolean validCategoryName(String categoryName){
        return categoryService.getCategoryByName(categoryName) != null;
    }

    private boolean notDoubles(ArrayList<ArrayList<Product>> productsList, ArrayList<Product> newProducts){
        for (ArrayList<Product> products: productsList){
            if (Objects.equals(products, newProducts)) {
                return false;
            }
        }
        return true;
    }

    private int getUserPurchaseIndex(String userID){
        for (int i=0; i < usersPurchases.size(); i++){
            if (usersPurchases.get(i).getID().equals(userID)){
                return i;
            }
        }
        return -1;
    }












    /*public void addUsers(){
        addUser(new User("111211", "Budoor Alghamdi", "ascdkfF&32", "budoor.alghamdi@gmail.com", "admin", 6000));
        addUser(new User("111212", "Ahmed", "ascdkfF&32", "ahmed@gmail.com", "customer", 5000));
        addUser(new User("111213", "Huda", "ascdkfF&32", "huda@gmail.com", "customer", 4000));
        addUser(new User("111214", "Khalid", "ascdkfF&32", "khalid@gmail.com", "customer", 3000));
        addUser(new User("111215", "Mohammad", "ascdkfF&32", "mohammad@gmail.com", "customer", 2000));
        addUser(new User("111216", "Hadeel", "ascdkfF&32", "hadeel@gmail.com", "customer", 0));
    }

    public void stockStore(){
        addUsers();
        productService.stockStore();
        merchantService.addMerchants();
        //merchantStockService.addMerchantStocks();
    }*/
}
