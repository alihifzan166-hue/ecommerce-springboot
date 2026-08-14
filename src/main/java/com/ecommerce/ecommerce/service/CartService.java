package com.ecommerce.ecommerce.service;

import com.ecommerce.ecommerce.entity.Cart;
import java.util.List;

public interface CartService {

    Cart addToCart(Cart cart);

    List<Cart> getAllCartItems();

    void removeFromCart(Long id);
}