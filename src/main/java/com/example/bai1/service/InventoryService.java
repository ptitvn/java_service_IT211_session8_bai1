package com.example.bai1.service;

import com.example.bai1.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InventoryService {

    private final ProductRepository productRepository;

    public InventoryService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional
    public void stockIn(String sku, int quantity, String username, String role) {
        int updated = productRepository.stockIn(sku, quantity);
        if (updated == 0) {
            throw new RuntimeException("SKU not found");
        }
    }

    @Transactional
    public void stockOut(String sku, int quantity, String username, String role) {
        int updated = productRepository.stockOut(sku, quantity);
        if (updated == 0) {
            throw new RuntimeException("Not enough stock");
        }
    }

    public double inspectInventory() {
        return productRepository.findAll()
                .stream()
                .mapToDouble(p -> p.getQuantity() * p.getPrice())
                .sum();
    }


    @Transactional
    public void deleteProduct(Long id, String username, String role) {
        productRepository.deleteById(id);
    }
}
