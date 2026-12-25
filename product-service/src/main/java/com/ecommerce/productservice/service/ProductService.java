package com.ecommerce.productservice.service;

import com.ecommerce.productservice.entity.Product;
import com.ecommerce.productservice.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repository;
    public ProductService(ProductRepository repository) { this.repository = repository; }
    public Product create(Product product) { return repository.save(product); }
    public List<Product> findAll() { return repository.findAll(); }
    public Product findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
    }
    public Product update(Long id, Product input) {
        Product current = findById(id);
        current.setName(input.getName());
        current.setDescription(input.getDescription());
        current.setPrice(input.getPrice());
        current.setQuantity(input.getQuantity());
        return repository.save(current);
    }
    public void delete(Long id) { repository.delete(findById(id)); }

    public static class ProductNotFoundException extends RuntimeException {
        public ProductNotFoundException(Long id) { super("Product not found: " + id); }
    }
}