package com.ecommerce.mcp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.mcp.entity.Product;
import com.ecommerce.mcp.service.ProductService;

import org.springframework.web.bind.annotation.PathVariable;

import com.ecommerce.mcp.dto.InventoryResponse;

@RestController
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products/search")
    public List<Product> searchProducts(
            @RequestParam String q) {

        return productService.searchProducts(q);
    }
    
    @GetMapping("/products/{id}")
    public Product getProductDetails(
            @PathVariable String id) {

        return productService.getProductDetails(id);
    }
    
    @GetMapping("/inventory/{sku}")
    public InventoryResponse checkInventory(
            @PathVariable String sku) {

        return productService.checkInventory(sku);
    }
}