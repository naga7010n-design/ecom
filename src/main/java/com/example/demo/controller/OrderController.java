package com.example.demo.controller;

import com.example.demo.entity.Order;
import com.example.demo.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping("/{userId}")
    public Order place(@PathVariable Long userId) {
        return service.placeOrder(userId);
    }

    @GetMapping("/{userId}")
    public List<Order> get(@PathVariable Long userId) {
        return service.getByUser(userId);
    }

    }

