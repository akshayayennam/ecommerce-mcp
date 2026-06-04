package com.ecommerce.mcp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.mcp.entity.Cart;

public interface CartRepository extends JpaRepository<Cart, String> {

}