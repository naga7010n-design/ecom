package com.example.demo.controller;


import com.example.demo.entity.CartItem;
import com.example.demo.service.CartService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/add")
    public CartItem add(@RequestParam Long userId, @RequestParam Long productId, @RequestParam Integer quantity) {
        return cartService.add(userId, productId, quantity);
    }

    @GetMapping("/user/{userId}")
    public List<CartItem> getByUserId(@PathVariable Long userId) {
        return cartService.getByUser(userId);
    }

    @GetMapping("/total/{userId}")
    public BigDecimal getTotal(@PathVariable Long userId) {
        return cartService.getTotal(userId);
    }

    @DeleteMapping("/item/{cartItemId}")
    public void delete(@PathVariable Long cartItemId) {
        cartService.delete(cartItemId);
    }
    @DeleteMapping("/clear/{userId}")
    public void clear(@PathVariable Long userId) {
        cartService.clearCart(userId);
    }
}