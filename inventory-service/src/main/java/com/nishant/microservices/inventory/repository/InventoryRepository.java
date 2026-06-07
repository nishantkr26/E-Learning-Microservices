package com.nishant.microservices.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nishant.microservices.inventory.model.Inventory;

public interface InventoryRepository extends JpaRepository<Inventory, String> {
    boolean existsBySkuCodeAndQuantityGreaterThanEqual(String skuCode, Integer quantity);
}
