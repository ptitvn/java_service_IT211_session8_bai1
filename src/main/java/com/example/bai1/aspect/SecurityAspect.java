package com.example.bai1.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    @Before("execution(* com.example.bai1.service.InventoryService.deleteProduct(..)) && args(id, username, role)")
    public void checkDeletePermission(Long id, String username, String role) {
        if (!"ADMIN".equalsIgnoreCase(role)) {
            throw new SecurityException("Chỉ ADMIN mới được xóa sản phẩm");
        }
    }
}
