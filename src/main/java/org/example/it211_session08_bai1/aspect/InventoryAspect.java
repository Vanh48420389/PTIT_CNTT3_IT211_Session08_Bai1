package org.example.it211_session08_bai1.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
import org.example.it211_session08_bai1.model.InventoryLog;
import org.example.it211_session08_bai1.repository.InventoryLogRepository;

import java.time.LocalDateTime;

@Aspect
@Component
public class InventoryAspect {

    private final InventoryLogRepository logRepository;

    public InventoryAspect(InventoryLogRepository logRepository) {
        this.logRepository = logRepository;
    }

    @Before("execution(* org.example.it211_session08_bai1.service.ProductService.deleteProduct(..)) && args(id, username, role)")
    public void checkAdminPrivileges(Long id, String username, String role) {
        if (!"ADMIN".equalsIgnoreCase(role)) {
            throw new SecurityException("Access Denied: User '" + username + "' không có quyền xóa sản phẩm.");
        }
    }

    @AfterReturning("execution(* org.example.it211_session08_bai1.service.ProductService.stockIn(..)) && args(sku, quantity, username, role)")
    public void logStockInSuccess(String sku, int quantity, String username, String role) {
        saveLog(username, "Stock In", quantity);
    }

    @AfterReturning("execution(* org.example.it211_session08_bai1.service.ProductService.stockOut(..)) && args(sku, quantity, username, role)")
    public void logStockOutSuccess(String sku, int quantity, String username, String role) {
        saveLog(username, "Stock Out", -quantity);
    }

    @Around("execution(* org.example.it211_session08_bai1.service.ProductService.inspectInventory(..))")
    public Object trackPerformance(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long endTime = System.currentTimeMillis();
        System.out.println("====== PERFORMANCE TRACKING ======");
        System.out.println("Method: " + joinPoint.getSignature().getName());
        System.out.println("Execution Time: " + (endTime - startTime) + " ms");
        System.out.println("==================================");

        return result;
    }

    private void saveLog(String username, String action, int quantityChanged) {
        InventoryLog log = new InventoryLog();
        log.setTimestamp(LocalDateTime.now());
        log.setUsername(username);
        log.setAction(action);

        String detailMessage = String.format("[%s] - User: %s performed %s successfully. Quantity changed: %d",
                log.getTimestamp().toString(), username, action, quantityChanged);
        log.setDetail(detailMessage);

        logRepository.save(log);
    }
}