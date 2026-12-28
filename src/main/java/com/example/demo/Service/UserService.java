package com.example.demo.Service;

import com.example.demo.Model.User;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class UserService {
    @Getter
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
}
