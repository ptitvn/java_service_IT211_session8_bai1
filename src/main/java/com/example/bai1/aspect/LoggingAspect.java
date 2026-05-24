package com.example.bai1.aspect;

import com.example.bai1.entity.InventoryLog;
import com.example.bai1.repository.InventoryLogRepository;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
@Aspect
@Component
public class LoggingAspect {

    private final InventoryLogRepository logRepository;

    public LoggingAspect(InventoryLogRepository logRepository) {
        this.logRepository = logRepository;
    }

    @AfterReturning(
            value = "execution(* com.example.bai1.service.InventoryService.stockIn(..)) && args(sku, quantity, username, role)",
            argNames = "sku,quantity,username,role")
    public void logStockIn(String sku, int quantity, String username, String role) {
        InventoryLog log = new InventoryLog();
        log.setTimestamp(LocalDateTime.now());
        log.setUsername(username);
        log.setAction("Stock In");
        log.setDetail("User: " + username +
                " performed Stock In successfully. Quantity changed: " + quantity);
        logRepository.save(log);

        MessageContext.setMessage("Nhập thêm hàng vào kho (Tự động ghi log)");
    }

    @AfterReturning(
            value = "execution(* com.example.bai1.service.InventoryService.stockOut(..)) && args(sku, quantity,username,role)",
            argNames = "sku,quantity,username,role")
    public void logStockOut(String sku, int quantity, String username, String role) {
        InventoryLog log = new InventoryLog();
        log.setTimestamp(LocalDateTime.now());
        log.setUsername(username);
        log.setAction("Stock Out");
        log.setDetail("User: " + username +
                " performed Stock Out successfully. Quantity changed: " + quantity);
        logRepository.save(log);

        MessageContext.setMessage("Xuất hàng khỏi kho (Tự động ghi log)");
    }
}
