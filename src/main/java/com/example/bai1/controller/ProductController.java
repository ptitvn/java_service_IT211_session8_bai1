package com.example.bai1.controller;

import com.example.bai1.dto.StockRequest;
import com.example.bai1.service.InventoryService;
import com.example.bai1.aspect.MessageContext;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final InventoryService service;

    public ProductController(InventoryService service) {
        this.service = service;
    }

    @PostMapping("/stock-in")
    public ResponseEntity<String> stockIn(@RequestHeader("X-User") String user,
                                          @RequestHeader("X-Role") String role,
                                          @Valid @RequestBody StockRequest request) {
        service.stockIn(request.getSku(), request.getQuantity(), user, role);
        return ResponseEntity.ok(MessageContext.getMessage());
    }

    @PostMapping("/stock-out")
    public ResponseEntity<String> stockOut(@RequestHeader("X-User") String user,
                                           @RequestHeader("X-Role") String role,
                                           @Valid @RequestBody StockRequest request) {
        service.stockOut(request.getSku(), request.getQuantity(), user, role);
        return ResponseEntity.ok(MessageContext.getMessage());
    }

    @GetMapping("/inspect")
    public ResponseEntity<String> inspect(@RequestHeader("X-User") String user,
                                          @RequestHeader("X-Role") String role) {
        double totalValue = service.inspectInventory();
        return ResponseEntity.ok(MessageContext.getMessage() + " | Tổng giá trị kho: " + totalValue);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@RequestHeader("X-User") String user,
                                         @RequestHeader("X-Role") String role,
                                         @PathVariable Long id) {
        service.deleteProduct(id, user, role);
        return ResponseEntity.ok("Xóa sản phẩm thành công");
    }
}
