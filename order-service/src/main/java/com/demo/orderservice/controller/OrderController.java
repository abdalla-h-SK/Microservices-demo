package com.demo.orderservice.controller;

import com.demo.orderservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping("/feign/{productId}")
    public ResponseEntity<String> getProductViaFeign(@PathVariable String productId) {
        return ResponseEntity.ok(orderService.getProductViaFeign(productId));
    }

    @GetMapping("/rest-template/{productId}")
    public ResponseEntity<String> getProductViaRestTemplate(@PathVariable String productId) {
        return ResponseEntity.ok(orderService.getProductViaRestTemplate(productId));
    }

    @PostMapping
    public ResponseEntity<String> createOrder(@RequestParam String productId) {
        return ResponseEntity.ok(orderService.createOrder(productId));
    }

    @GetMapping
    public ResponseEntity<String> getAllProducts(){
        return ResponseEntity.ok(orderService.getAllProducts());
    }
}
