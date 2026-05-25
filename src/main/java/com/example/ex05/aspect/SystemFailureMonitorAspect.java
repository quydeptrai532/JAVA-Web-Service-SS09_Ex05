package com.example.ex05.aspect;

import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Aspect
@Component
public class SystemFailureMonitorAspect {

    private static final Logger log = LoggerFactory.getLogger(SystemFailureMonitorAspect.class);

    // Bắt toàn bộ lỗi (Exception) phát sinh từ các hàm trong OrderService
    @AfterThrowing(pointcut = "execution(* com.example.ex05.OrderService.*(..))", throwing = "ex")
    public void logErrorExactlyOnce(Exception ex) {
        try {
            // 1. Tạo requestId duy nhất
            String requestId = UUID.randomUUID().toString();

            // 2. Đẩy requestId vào MDC (Mapped Diagnostic Context)
            MDC.put("requestId", requestId);

            // 3. In log lỗi đúng 1 lần tại trạm gác này
            log.error("System Failure Detected - Lỗi hệ thống: {}", ex.getMessage());

        } finally {
            // 4. BẮT BUỘC: Xóa dữ liệu MDC để tránh rò rỉ bộ nhớ (Memory Leak)
            // hoặc ảnh hưởng tới các request khác dùng chung Thread
            MDC.clear();
        }
    }
}