package com.example.demo.Service;

import com.example.demo.Model.Merchant;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Getter
@Service
public class MerchantService {
    ArrayList<Merchant> merchants = new ArrayList<>();

    public boolean addMerchant(Merchant newMerchant){
        for (Merchant merchant: merchants)
            if (merchant.getID().equals(newMerchant.getID()))
                return false;
        newMerchant.setName(newMerchant.getName().trim());
        merchants.add(newMerchant);
        return true;
    }

    public boolean updateMerchant(String merchantID, Merchant newMerchant){
        for (Merchant merchant: merchants){
            if (merchant.getID().equals(merchantID)){
                merchant.setName(newMerchant.getName());
                return true;
            }
        }
        return false;
    }

    public boolean deleteMerchant(String merchantID){
        for (int i = 0; i < merchants.size(); i++){
            if (merchants.get(i).getID().equals(merchantID)){
                merchants.remove(i);
                return true;
            }
        }
        return false;
    }

    public Merchant getMerchantByID(String merchantID){
        for (Merchant merchant: merchants){
            if (merchant.getID().equals(merchantID)){
                return merchant;
            }
        }
        return null;
    }





















    public void addMerchants(){
        addMerchant(new Merchant("153778", "Workout Shoes Seller"));
        addMerchant(new Merchant("156234", "Hair Tools Seller"));
        addMerchant(new Merchant("172364", "Eye Makeup Seller"));
        addMerchant(new Merchant("167233", "Screens Seller"));
        addMerchant(new Merchant("278332", "Wholesale Food Vendor"));
        addMerchant(new Merchant("199087", "Garden Store"));
    }
}
