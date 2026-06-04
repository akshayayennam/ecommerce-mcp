package com.ecommerce.mcp.dto;

import java.math.BigDecimal;
import java.util.List;

public class AddToCartResponse {

    private String cartId;

    private List<String> items;

    private BigDecimal total;

    public String getCartId() {
        return cartId;
    }

    public void setCartId(String cartId) {
        this.cartId = cartId;
    }

    public List<String> getItems() {
        return items;
    }

    public void setItems(List<String> items) {
        this.items = items;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }
}