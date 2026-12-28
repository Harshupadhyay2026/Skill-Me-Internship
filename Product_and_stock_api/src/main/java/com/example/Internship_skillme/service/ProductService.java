package com.example.Internship_skillme.service;

import com.example.Internship_skillme.entity.Product;
import com.example.Internship_skillme.repository.ProductRepository;
import com.example.Internship_skillme.web.ProductRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional
    public Product create(ProductRequest request) {
        if (request == null || request.id() == null || request.name() == null || request.name().isBlank()
                || request.price() == null || request.price() < 0
                || request.stockQuantity() == null || request.stockQuantity() < 0) {
            throw new IllegalArgumentException("Provide an ID, a name, and non-negative price and stock.");
        }
        if (productRepository.existsById(request.id())) {
            throw new IllegalArgumentException("Product ID " + request.id() + " already exists.");
        }
        Product product = new Product(request.id(), request.name(), request.price(), request.stockQuantity());
        return productRepository.save(product);
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Product findById(Integer id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product ID " + id + " was not found."));
    }
}
