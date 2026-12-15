package com.example.demo.controller;


import com.example.demo.entity.Cart;
import com.example.demo.service.CartService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {

    private final CartService service;


    public CartController(CartService service) {
        this.service = service;
    }

    @PostMapping
    public Cart add(@RequestBody Cart cart) {
        return service.add(cart);
    }

    @GetMapping("/{userId}")
    public List<Cart> get(@PathVariable Long userId) {
        return service.getByUser(userId);
    }
    @GetMapping("/{userId}/total")
    public BigDecimal total(@PathVariable Long userId) {
        return service.getTotal(userId);
    }

    @DeleteMapping("/{cartId}")
    public void delete(@PathVariable Long cartId) {
        service.delete(cartId);
    }
}