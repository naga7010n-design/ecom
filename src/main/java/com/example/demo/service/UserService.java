package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
    public class UserService {

        private final UserRepository userRepository;

        public UserService(UserRepository userRepository) {
            this.userRepository = userRepository;
        }

        public User add(User user) {
            return userRepository.save(user);
        }

        public List<User> getAll() {
            return userRepository.findAll();
        }

        public void delete(long id){
             userRepository.deleteById(id);
        }
    }

