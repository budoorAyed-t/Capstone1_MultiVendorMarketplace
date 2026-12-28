package com.example.demo.Service;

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

    public void addUser(User user){
        users.add(user);
    }

    public boolean updateUser(String ID, User newUser){
        for (User user : users){
            if (user.getID().equals(ID)){
                user.setUsername(newUser.getUsername());
                user.setPassword(newUser.getPassword());
                user.setEmail(newUser.getEmail());
                user.setRole(newUser.getRole());
                user.setBalance(newUser.getBalance());
                return true;
            }
        }
        return false;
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

    public User getUserByID(String ID){
        for (User user: users){
            if (user.getID().equals(ID)){
                return user;
            }
        }
        return null;
    }

    public int purchaseProduct(String ID, String productID, String merchantID){
       User user = getUserByID(ID);
       double productPrice = productService.getPriceByID(productID);
        if (user != null) {
            if (productPrice == -1)
                return -2; // product not found
            if (merchantService.getMerchantByID(merchantID) == null)
                return -3; // merchant not found
            if (productPrice <= user.getBalance()) { // the user balance is more than or equal product price
                int response = merchantStockService.decreaseStock(productID, merchantID, 1);
                if (response == -1)
                    return -4; // merchant stock not found
                if (response == -2)
                    return -5; // No stock remaining
                user.setBalance(user.getBalance() - productPrice);
                return 1;// the purchase done successfully, product stock is less by 1, and product price is deducted from user balance.
            }
        }
        return -1; // user not found
    }
}
