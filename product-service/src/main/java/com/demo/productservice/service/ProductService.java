package com.demo.productservice.service;

import org.springframework.stereotype.Service;

@Service
public class ProductService {

    public String getProductById(String id) {
        return "Product with id=" + id + " fetched successfully";
    }

    public String getAllProducts() {
        return "All products: [Laptop, Phone, Tablet] fetched successfully";
    }
}
