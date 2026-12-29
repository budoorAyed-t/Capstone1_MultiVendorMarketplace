package com.example.demo.Service;

import com.example.demo.Model.Product;
import com.example.demo.Model.User;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@Getter
@RequiredArgsConstructor
public class UserService {
    private final MerchantStockService merchantStockService;
    private final ProductService productService;
    private final MerchantService merchantService;
    ArrayList<User> users = new ArrayList<>();
    ArrayList<Product> purchases = new ArrayList<>();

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

    public int updateUser(String ID, User newUser){
        User user = getUserByID(ID);
        if (user == null)
            return -1; // user not found
        for (User user1: users){
            if (user1.getEmail().equalsIgnoreCase(newUser.getEmail()) && !(user1.getID().equals(ID)))
                return -2; // email is already in use
        }
        user.setUsername(newUser.getUsername());
        user.setPassword(newUser.getPassword());
        user.setEmail(newUser.getEmail());
        user.setRole(newUser.getRole());
        user.setBalance(newUser.getBalance());
        return 1;
    }

    public boolean deleteUser(String ID){
        for (int i = 0; i < users.size(); i++){
            if (users.get(i).getID().equals(ID)){
                users.remove(i);
                return true;
            }
        }
        return false;
    }

    private User getUserByID(String ID){
        for (User user: users){
            if (user.getID().equals(ID)){
                return user;
            }
        }
        return null;
    }

    public int purchaseProduct(String ID, String productID, String merchantID){
       User user = getUserByID(ID);
       Product product = productService.getProductByID(productID);
        if (user != null) {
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
                purchases.add(product);
                return 1;// the purchase done successfully, product stock is less by 1, and product price is deducted from user balance.
            }
            else {
                return -7; // balance is low
            }
        }
        return -1; // user not found
    }

    public ArrayList<Product>[] getPresentIdeas(double budget, String category, int numberOfIdeas){
        ArrayList<Product> products = productService.getProducts();
        ArrayList<Product>[] presentIdeas = new ArrayList[numberOfIdeas];
        double balance = budget;
        int start = 0;
        for (int i =0; i < numberOfIdeas; i++){
            presentIdeas[i] = new ArrayList<Product>();
            for (int j = start; j < products.size(); j++){
                if (products.get(j).getPrice() <= balance){
                    presentIdeas[i].add(products.get(j));
                    balance -= products.get(j).getPrice();
                }
            }
        }
        return presentIdeas;
    }
















    public void addUsers(){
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
    }
}
