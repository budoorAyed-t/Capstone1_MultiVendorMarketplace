package com.example.demo.Service;

import com.example.demo.Model.Merchant;
import com.example.demo.Model.MerchantStock;
import com.example.demo.Model.Product;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class MerchantStockService {
    private final ProductService productService;
    private final MerchantService merchantService;
    @Getter
    ArrayList<MerchantStock> merchantStocks = new ArrayList<>();

    public int addMerchantStock(MerchantStock merchantStock){
        if (invalidProductID(merchantStock.getProductID()))
            return -2;
        if (invalidMerchantID(merchantStock.getMerchantID()))
            return -3;
        merchantStocks.add(merchantStock);
        return 1;
    }

    public int updateMerchantStock(String ID, MerchantStock newMerchantStock){
        if (invalidProductID(newMerchantStock.getProductID()))
            return -2;
        if (invalidMerchantID(newMerchantStock.getMerchantID()))
            return -3;
        for (MerchantStock merchantStock: merchantStocks){
            if (merchantStock.getID().equals(ID)){
                merchantStock.setProductID(newMerchantStock.getProductID());
                merchantStock.setMerchantID(newMerchantStock.getMerchantID());
                merchantStock.setStock(newMerchantStock.getStock());
                return 1;
            }
        }
        return -1;
    }

    public boolean deleteMerchantStock(String ID){
        for (int i=0; i < merchantStocks.size(); i++){
            if (merchantStocks.get(i).getID().equals(ID)){
                merchantStocks.remove(i);
                return true;
            }
        }
        return false;
    }



    private boolean invalidProductID(String productID){
        for (Product product: productService.getProducts()){
            if (product.getID().equals(productID))
                return false;
        }
        return true;
    }

    private boolean invalidMerchantID(String merchantID){
        for (Merchant merchant: merchantService.getMerchants()){
            if (merchant.getID().equals(merchantID))
                return false;
        }
        return true;
    }

}
