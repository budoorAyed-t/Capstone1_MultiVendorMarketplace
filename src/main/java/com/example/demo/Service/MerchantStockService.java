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

    public int addMerchantStock(MerchantStock newMerchantStock){
        if (newMerchantStock.getStock() < 11)
            return -5;
        if (getMerchantStockByID(newMerchantStock.getID()) != null)
            return -1;
        if (invalidProductID(newMerchantStock.getProductID()))
            return -2;
        if (invalidMerchantID(newMerchantStock.getMerchantID()))
            return -3;
        for (MerchantStock merchantStock: merchantStocks){
            if (merchantStock.getProductID().equals(newMerchantStock.getProductID()) && merchantStock.getMerchantID().equals(newMerchantStock.getMerchantID())){
                return -4;
            }
        }
        merchantStocks.add(newMerchantStock);
        return 1;
    }

    public int updateMerchantStock(String merchantStockID, MerchantStock newMerchantStock){
        MerchantStock merchantStock = getMerchantStockByID(merchantStockID);
        if (merchantStock == null)
            return -1;
        if (invalidProductID(newMerchantStock.getProductID()))
            return -2;
        if (invalidMerchantID(newMerchantStock.getMerchantID()))
            return -3;
        merchantStock.setProductID(newMerchantStock.getProductID());
        merchantStock.setMerchantID(newMerchantStock.getMerchantID());
        merchantStock.setStock(newMerchantStock.getStock());
        return 1;
    }

    public boolean deleteMerchantStock(String merchantStockID){
        for (int i=0; i < merchantStocks.size(); i++){
            if (merchantStocks.get(i).getID().equals(merchantStockID)){
                merchantStocks.remove(i);
                return true;
            }
        }
        return false;
    }

    public int addStock(String productID, String merchantID, int addStock){
        if (addStock < 1)
            return -2;
        for (MerchantStock merchantStock: merchantStocks){
            if (merchantStock.getProductID().equals(productID) && merchantStock.getMerchantID().equals(merchantID)){
                merchantStock.setStock(merchantStock.getStock() + addStock);
                return 1;
            }
        }
        return -1;
    }

    public int decreaseStock(String productID, String merchantID, int amount){
        for (MerchantStock merchantStock: merchantStocks){
            if (merchantStock.getProductID().equals(productID) && merchantStock.getMerchantID().equals(merchantID)){
                if (merchantStock.getStock() >= amount){
                    merchantStock.setStock(merchantStock.getStock() - amount);
                    return 1;
                }
                return -2;
            }
        }
        return -1;
    }

    public int productStock(String productID, String merchantID){
        for (MerchantStock merchantStock: merchantStocks){
            if (merchantStock.getProductID().equals(productID) && merchantStock.getMerchantID().equals(merchantID)){
                return merchantStock.getStock();
            }
        }
        return -1;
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

    private MerchantStock getMerchantStockByID(String merchantStockID){
        for (MerchantStock merchantStock: merchantStocks)
            if (merchantStock.getID().equals(merchantStockID))
                return merchantStock;
        return null;
    }


















    /*public void addMerchantStocks(){

    }*/

}
