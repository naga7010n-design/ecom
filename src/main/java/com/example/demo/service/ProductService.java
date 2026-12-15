package com.example.demo.service;

import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product addProduct(Product product) {
        if (product.getQuantity() == null || product.getQuantity() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid quantity");
        }

        Optional<Product> existingProduct = productRepository.findFirstByNameIgnoreCase(product.getName());

        if (existingProduct.isPresent()) {
            Product savedProduct = existingProduct.get();
            savedProduct.setQuantity(savedProduct.getQuantity() + product.getQuantity());
            return productRepository.save(savedProduct);
        }

        return productRepository.save(product);
    }

    public List<Product> getAll() {
        return productRepository.findAll();
    }

    public Product getById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Product not found"));
    }

    public Product update(Long id, Product data) {
        Product product = getById(id);
        product.setName(data.getName());
        product.setPrice(data.getPrice());
        product.setQuantity(data.getQuantity());
        return productRepository.save(product);
    }

    public Product restock(Long id, int quantity) {
        if (quantity <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid restock quantity");
        }
        Product product = getById(id);
        product.setQuantity(product.getQuantity() + quantity);
        return productRepository.save(product);
    }

    public void delete(Long id) {
        productRepository.delete(getById(id));
    }
}