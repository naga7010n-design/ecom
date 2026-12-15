package com.example.demo.service;

import com.example.demo.entity.Cart;
import com.example.demo.entity.Product;
import com.example.demo.repository.CartRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final ProductService productService;

    public CartService(CartRepository cartRepository, ProductService productService) {
        this.cartRepository = cartRepository;
        this.productService = productService;
    }
    public Cart add(Cart cart) {
        if (cart.getQuantity() == null || cart.getQuantity() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quantity must be greater than 0");
        }
        Product product = productService.getById(cart.getProduct().getId());
        Cart oldCart = cartRepository.findByUser_IdAndProduct_Id(cart.getUser().getId(), product.getId())
                .orElse(null);
        int total = cart.getQuantity();
        if (oldCart != null) {
            total = total + oldCart.getQuantity();}
        if (total > product.getQuantity()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Only " + product.getQuantity() + " in stock");}
        if (oldCart != null) {
            oldCart.setQuantity(total);
            return cartRepository.save(oldCart);}
        cart.setId(null);
        return cartRepository.save(cart);}

    public List<Cart> getByUser(Long userId) {
        return cartRepository.findByUser_Id(userId);
    }

    public void delete(Long cartId) {
        cartRepository.deleteById(cartId);
    }
    public BigDecimal getTotal(Long userId) {
        BigDecimal total = BigDecimal.ZERO;

        for (Cart cart : cartRepository.findByUser_Id(userId)) {
            BigDecimal price = cart.getProduct().getPrice();
            BigDecimal amount = price.multiply(BigDecimal.valueOf(cart.getQuantity()));
            total = total.add(amount);
        }

        return total;
    }
}