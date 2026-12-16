package com.example.demo.controller;

import com.example.demo.entity.User;

import com.example.demo.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public User add( @RequestBody User user) {
        return service.add(user);
    }

    @GetMapping
    public List<User> getAll() {
        return service.getAll();
    }
@GetMapping({"/{id}"})
    public User getByIdUser(@PathVariable Long id){
        return service.getById(id);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable long id){
        service.delete(id);
    }
}