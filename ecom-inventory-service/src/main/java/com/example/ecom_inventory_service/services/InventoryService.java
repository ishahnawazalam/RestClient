package com.example.ecom_inventory_service.services;

import com.example.ecom_inventory_service.model.Inventory;
import com.example.ecom_inventory_service.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class InventoryService {

    @Autowired
    InventoryRepository repo;

    public Inventory checkStock(Long productId){
        Optional<Inventory> inv = repo.findById(productId);
        return inv.get();
    }



    public String addProduct(Inventory inventory) {
        repo.save(inventory);
        return "Product added";
    }


    public String updateProduct(Inventory inventory) {
        repo.save(inventory);
        return "Product Updated";
    }

    public String deleteProduct(Long productId){
        repo.deleteById(productId);
        return "Product Deleted";
    }
}
