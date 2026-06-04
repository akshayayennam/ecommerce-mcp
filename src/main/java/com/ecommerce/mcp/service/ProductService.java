package com.ecommerce.mcp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ecommerce.mcp.dto.InventoryResponse;
import com.ecommerce.mcp.entity.Product;
import com.ecommerce.mcp.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> searchProducts(String query) {
        return repository.findByNameContainingIgnoreCase(query);
    }

    public Product getProductDetails(String productId) {
        return repository.findById(productId).orElse(null);
    }

    public InventoryResponse checkInventory(String sku) {

        Product product = repository.findBySku(sku).orElse(null);

        if (product == null) {
            return null;
        }

        InventoryResponse response = new InventoryResponse();

        response.setSku(product.getSku());
        response.setAvailableQty(product.getStock());
        response.setWarehouse("Main Warehouse");

        return response;
    }
}