package com.example.ecom_inventory_service.controller;

import com.example.ecom_inventory_service.model.Inventory;
import com.example.ecom_inventory_service.services.InventoryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }


// 1. GET method jab implement kar rhe the uske liye ye method
//    @GetMapping("/{productId}")
//    public String checkInventory(@PathVariable String productId){
//
//        System.out.println("Checking Inventory for Product ID:" + productId);
//        return productId.equals("1") ? "IN STOCK" : "OUT OF STOCK" ;
//    }

// 2. POST method jab implement kar rhe uske liye ye sara method

    @GetMapping("/{productId}")
    public Inventory checkInventory(@PathVariable Long productId){
        return inventoryService.checkStock(productId);
    }

    @PostMapping
    public String addProduct(@RequestBody Inventory inventory){
        return  inventoryService.addProduct(inventory);
    }

    @PutMapping
    public String updateProduct(@RequestBody Inventory inventory){
        return inventoryService.updateProduct(inventory);
    }

    @DeleteMapping("/{productId}")
    public String deleteProduct(@PathVariable Long productId){
        return inventoryService.deleteProduct(productId);
    }
 }
