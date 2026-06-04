package com.ecommerce.mcp.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ecommerce.mcp.dto.AddToCartResponse;
import com.ecommerce.mcp.dto.CartResponse;
import com.ecommerce.mcp.dto.InventoryResponse;
import com.ecommerce.mcp.entity.Cart;
import com.ecommerce.mcp.entity.CartItem;
import com.ecommerce.mcp.entity.Product;
import com.ecommerce.mcp.repository.CartItemRepository;
import com.ecommerce.mcp.repository.CartRepository;
import com.ecommerce.mcp.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository repository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;

    public ProductService(
            ProductRepository repository,
            CartRepository cartRepository,
            CartItemRepository cartItemRepository) {

        this.repository = repository;
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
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

    public CartResponse createCart(String userId) {

        Cart cart = new Cart();

        cart.setCartId(UUID.randomUUID().toString());
        cart.setUserId(userId);

        cartRepository.save(cart);

        CartResponse response = new CartResponse();
        response.setCartId(cart.getCartId());

        return response;
    }

    public AddToCartResponse addToCart(
            String cartId,
            String productId,
            Integer qty) {

        CartItem item = new CartItem();

        item.setCartId(cartId);
        item.setProductId(productId);
        item.setQty(qty);

        cartItemRepository.save(item);

        List<CartItem> items =
                cartItemRepository.findByCartId(cartId);

        BigDecimal total = BigDecimal.ZERO;

        for (CartItem cartItem : items) {

            Product product =
                    repository.findById(cartItem.getProductId())
                            .orElse(null);

            if (product != null) {

                total = total.add(
                        product.getPrice()
                                .multiply(
                                        BigDecimal.valueOf(
                                                cartItem.getQty())));
            }
        }

        AddToCartResponse response =
                new AddToCartResponse();

        response.setCartId(cartId);

        response.setItems(
                items.stream()
                        .map(CartItem::getProductId)
                        .collect(Collectors.toList()));

        response.setTotal(total);

        return response;
    }
}