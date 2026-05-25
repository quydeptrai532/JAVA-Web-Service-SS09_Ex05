package com.example.ex05.service;

import org.springframework.stereotype.Service;

@Service
public class OrderService {
    public void createOrder() {
        // Giả lập lỗi
        throw new RuntimeException("Đứt kết nối DB!");
    }
}