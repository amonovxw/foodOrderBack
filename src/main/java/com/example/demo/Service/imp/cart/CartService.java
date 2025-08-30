package com.example.demo.Service.imp.cart;

import com.example.demo.entity.Cart;

import java.util.List;
import java.util.UUID;

public interface CartService {
    List<Cart> getCarts();
    Cart addToCart(Cart cart);
    void updateCartOrder(String phone, String username);
    void deleteCart(UUID id);
}
