package com.demo.orderservice.service;

import com.demo.orderservice.client.ProductFeignClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService {


    private final ProductFeignClient productFeignClient;

    private final RestTemplate restTemplate;

    @Value("${product.service.url}")
    private String productServiceUrl;


    public String getProductViaFeign(String productId) {
        log.info("[OpenFeign] Calling product-service for id={}", productId);

        String result = productFeignClient.getProductById(productId);

        return "[via OpenFeign] " + result;
    }

    public String getProductViaRestTemplate(String productId) {
        log.info("[RestTemplate] Calling product-service for id={}", productId);

        String url = productServiceUrl + "/api/products/" + productId;

        String result = restTemplate.getForObject(url, String.class);

        return "[via RestTemplate] " + result;
    }

    public String createOrder(String productId) {
        log.info("Creating order for product id={}", productId);

        String productInfo = productFeignClient.getProductById(productId);

        return "Order created successfully for → " + productInfo;
    }

    public String getAllProducts() {
        log.info("[OpenFeign] Getting all products...");

        var result = productFeignClient.getAllProducts();

        return "[Via OpenFeign] " + result;
    }
}
