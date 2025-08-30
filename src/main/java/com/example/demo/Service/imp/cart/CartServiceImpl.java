package com.example.demo.Service.imp.cart;

import com.example.demo.entity.Cart;
import com.example.demo.repository.CartRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartRepo cartRepo;

    @Override
    public List<Cart> getCarts() {
        return cartRepo.findAll();
    }

    @Override
    public Cart addToCart(Cart cart) {

        Cart existingCart = cartRepo.findByTitle(cart.getTitle());

        if (existingCart != null) {
            existingCart.setQuantity(existingCart.getQuantity()+1);
            return cartRepo.save(existingCart);
        }else {
            cart.setQuantity(1);
            return cartRepo.save(cart);
        }

    }


    @Override
    public void updateCartOrder(String phone, String username) {
        List<Cart> carts = cartRepo.findAll();

        for (Cart cart : carts) {
            if (!cart.isActive()) {
                cart.setActive(true);
                cart.setPhone(phone);
                cart.setUsername(username);
                cartRepo.save(cart);
            }
        }
    }

    @Override
    public void deleteCart(UUID id) {
        cartRepo.deleteById(id);
    }


}
