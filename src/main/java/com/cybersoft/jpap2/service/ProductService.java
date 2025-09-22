package com.cybersoft.jpap2.service;

import com.cybersoft.jpap2.entity.Product;
import com.cybersoft.jpap2.repository.ProductRepository;
import com.cybersoft.jpap2.request.AddProductRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    ProductRepository productRepository;
//    POST /products → thêm sản phẩm.
    public Boolean addProduct(AddProductRequest request){
        Product product = new Product();
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setDescription(request.getDescription());
        productRepository.save(product);
        return true;
    }
//    GET /products → lấy tất cả sản phẩm.
    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }
//    GET /products/{id} → lấy chi tiết sản phẩm.
    public Product getProductById(int id){
        return productRepository.findById(id).get();
    }
//    PUT /products/{id} → cập nhật.
    public Boolean updateProduct(int id, AddProductRequest request){
        Optional<Product> product = productRepository.findById(id);
        if (product.isPresent()){
            Product productEntity = new Product();
            productEntity.setId(id);
            productEntity.setName(request.getName());
            productEntity.setPrice(request.getPrice());
            productEntity.setDescription(request.getDescription());
            productRepository.save(productEntity);
            return true;
        } else return false;
    }
//    DELETE /products/{id} → xóa.
    public Boolean deleteProduct(int id){
        productRepository.deleteById(id);
        return true;
    }
}
