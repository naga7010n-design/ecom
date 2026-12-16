package com.example.demo.service;

import com.example.demo.entity.Cart;
import com.example.demo.entity.CartItem;
import com.example.demo.entity.Product;
import com.example.demo.repository.CartItemRepository;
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
    private final CartItemRepository cartItemRepository;
    private final ProductService productService;
    private final UserService userService;

    public CartService(CartRepository cartRepository,
                       CartItemRepository cartItemRepository,
                       ProductService productService,
                       UserService userService) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.productService = productService;
        this.userService = userService;
    }

    public CartItem add(Long userId, Long productId, Integer quantity) {
        if (quantity == null || quantity <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quantity must be greater than 0");
        }
        Cart cart = getCart(userId);
        Product product = productService.getById(productId);
        CartItem oldItem = cartItemRepository.findByCart_IdAndProduct_Id(cart.getId(), productId)
                .orElse(null);
        int total = quantity;
        if (oldItem != null) {
            total = total + oldItem.getQuantity();
        }
        if (total > product.getQuantity()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Only our product quantity" + product.getQuantity() + " in stock");
        }

        if (oldItem != null) {
            oldItem.setQuantity(total);
            return cartItemRepository.save(oldItem);
        }

        CartItem item = new CartItem();
        item.setCart(cart);
        item.setProduct(product);
        item.setQuantity(quantity);
        return cartItemRepository.save(item);
    }

    public List<CartItem> getByUser(Long userId) {
        Cart cart = getCart(userId);
        return cartItemRepository.findByCart_Id(cart.getId());
    }

    public void delete(Long cartItemId) {
        cartItemRepository.deleteById(cartItemId);
    }

    public BigDecimal getTotal(Long userId) {
        BigDecimal total = BigDecimal.ZERO;

        for (CartItem item : getByUser(userId)) {
            BigDecimal price = item.getProduct().getPrice();
            BigDecimal amount = price.multiply(BigDecimal.valueOf(item.getQuantity()));
            total = total.add(amount);
        }

        return total;
    }
    private Cart getCart(Long userId) {
        Cart cart = cartRepository.findByUser_Id(userId).orElse(null);

        if (cart == null) {
            cart = new Cart();
            cart.setUser(userService.getById(userId));
            cart = cartRepository.save(cart);
        }
        return cart;
    }
    public void clearCart(Long userId) {
        Cart cart = getCart(userId);
        List<CartItem> items = cartItemRepository.findByCart_Id(cart.getId());
        cartItemRepository.deleteAll(items);
    }
}