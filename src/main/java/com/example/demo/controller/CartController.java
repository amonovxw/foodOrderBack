package com.example.demo.controller;

import com.example.demo.Service.imp.cart.CartService;
import com.example.demo.entity.Cart;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @GetMapping("/all")
    public List<Cart> getCarts() {
        return cartService.getCarts();
    }

    @PostMapping("/add")
    public Cart addCart(@RequestBody Cart cart) {
        return cartService.addToCart(cart);
    }

    @PutMapping("/update-order")
    public ResponseEntity<String> updateCartOrder(@RequestBody Cart cartData) {
        cartService.updateCartOrder(cartData.getPhone(), cartData.getUsername());
        return ResponseEntity.ok("Buyurtma muvaffaqiyatli yangilandi ✅");
    }

    @DeleteMapping("/delete/{id}")
    public HttpEntity<?> deleteCart(@PathVariable UUID id) {
        cartService.deleteCart(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
