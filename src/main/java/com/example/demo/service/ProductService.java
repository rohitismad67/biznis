package com.example.demo.service;

import com.example.demo.entity.Product;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    @Transactional
    public Product addProduct(String name, Long categoryId, Product.Unit unit) {
        Product product = new Product();
        product.setName(name);
        product.setCategoryId(categoryId);
        product.setUnit(unit);
        return productRepository.save(product);
    }

    public Product getById(Long id) {
        return productRepository.findById(id)
                .filter(p -> p.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll().stream()
                .filter(p -> p.getDeletedAt() == null)
                .toList();
    }

    public List<Product> searchProducts(String query) {
        return productRepository.findByNameContainingIgnoreCaseIgnoreSpaces(query).stream()
                .filter(p -> p.getDeletedAt() == null)
                .toList();
    }

    @Transactional
    public void deleteProduct(Long id) {
        Product product = getById(id);
        product.setDeletedAt(OffsetDateTime.now());
        productRepository.save(product);
    }
}
