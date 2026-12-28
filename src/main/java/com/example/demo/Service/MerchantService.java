package com.example.demo.Service;

import com.example.demo.Model.Merchant;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Getter
@Service
public class MerchantService {
    ArrayList<Merchant> merchants = new ArrayList<>();

    public void addMerchant(Merchant merchant){
        merchants.add(merchant);
    }

    public boolean updateMerchant(String ID, Merchant newMerchant){
        for (Merchant merchant: merchants){
            if (merchant.getID().equals(ID)){
                merchant.setName(newMerchant.getName());
                return true;
            }
        }
        return false;
    }

    public boolean deleteMerchant(String ID){
        for (int i = 0; i < merchants.size(); i++){
            if (merchants.get(i).getID().equals(ID)){
                merchants.remove(i);
                return true;
            }
        }
        return false;
    }

    public Merchant getMerchantByID(String ID){
        for (Merchant merchant: merchants){
            if (merchant.getID().equals(ID)){
                return merchant;
            }
        }
        return null;
    }
}
