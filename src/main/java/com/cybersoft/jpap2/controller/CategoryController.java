package com.cybersoft.jpap2.controller;

import com.cybersoft.jpap2.entity.Category;
import com.cybersoft.jpap2.entity.Product;
import com.cybersoft.jpap2.request.AddCategoryRequest;
import com.cybersoft.jpap2.request.AddProductsToCategoryRequest;
import com.cybersoft.jpap2.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/categories")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @GetMapping
    public ResponseEntity<?> getAllCategories() {
        return ResponseEntity.ok(categoryService.findAll());
    }

    @PostMapping
    public ResponseEntity<?> addCategory(@RequestBody AddCategoryRequest request) {
        Category category = new Category();
        category.setName(request.getName());
        category.setProducts(request.getProducts());
        return ResponseEntity.ok(categoryService.createCategory(category));
    }

    @GetMapping("/{id}/products")
    public ResponseEntity<?> getProductByCategoryId(@PathVariable Integer id) {
        return ResponseEntity.ok(categoryService.getProductsByCategory(id));
    }

    @PostMapping("/{id}/products")
    public ResponseEntity<?> addProductToCategory(@PathVariable Integer id, @RequestBody AddProductsToCategoryRequest request) {
        Product product = new Product();
        product.setId(request.getId());
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setDescription(request.getDescription());
        product.setCategory(request.getCategory());
        return ResponseEntity.ok(categoryService.addProductToCategory(id, product));
    }
}
