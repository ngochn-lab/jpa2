package com.cybersoft.jpap2.service;

import com.cybersoft.jpap2.entity.Category;
import com.cybersoft.jpap2.entity.Product;
import com.cybersoft.jpap2.repository.CategoryRepository;
import com.cybersoft.jpap2.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ProductRepository productRepository;


    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    // Tạo category
    public Category createCategory(Category category) {
        return categoryRepository.save(category);
    }

    // Thêm product vào category
    public Product addProductToCategory(Integer categoryId, Product product) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        Optional<Product> newProduct = productRepository.findById(product.getId());
        Product productEntity = new Product();
        productEntity.setId(product.getId());
        productEntity.setName(product.getName());
        productEntity.setPrice(product.getPrice());
        productEntity.setDescription(product.getDescription());
        productEntity.setCategory(category);
        return productRepository.save(productEntity);
    }

    // Lấy list product theo category
    public List<Product> getProductsByCategory(Integer categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        return category.getProducts();
    }
}
