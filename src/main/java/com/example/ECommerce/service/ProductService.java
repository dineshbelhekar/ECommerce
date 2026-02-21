package com.example.ECommerce.service;


import com.example.ECommerce.entity.Product;
import com.example.ECommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;


    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Transactional
    public Product addProduct(Product product) {
        productRepository.save(product);
        return product;
    }

    @Transactional
    public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());
          return productRepository.save(product);
    }

    public Product getProductByid(int id) {
        return productRepository.findById(id).orElse(null);
    }


    public Product updateProduct(int id, Product product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());
        return productRepository.save(product);

    }

    @Transactional
    public void deleteProduct(int id) {
        productRepository.deleteById(id);
    }


    public List<Product> searchProduct(String keyword) {
        return productRepository.searchProduct(keyword);
    }
}
