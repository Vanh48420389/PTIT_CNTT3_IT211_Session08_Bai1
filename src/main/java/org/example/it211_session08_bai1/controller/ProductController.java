package org.example.it211_session08_bai1.controller;

import jakarta.validation.Valid;
import org.example.it211_session08_bai1.dto.StockRequestDTO;
import org.example.it211_session08_bai1.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/stock-in")
    public ResponseEntity<String> stockIn(
            @RequestHeader("X-User") String user,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequestDTO request) {

        productService.stockIn(request.getSku(), request.getQuantity(), user, role);
        return ResponseEntity.ok("Nhập kho thành công");
    }

    @PostMapping("/stock-out")
    public ResponseEntity<String> stockOut(
            @RequestHeader("X-User") String user,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequestDTO request) {

        productService.stockOut(request.getSku(), request.getQuantity(), user, role);
        return ResponseEntity.ok("Xuất kho thành công");
    }

    @GetMapping("/inspect")
    public ResponseEntity<?> inspect(
            @RequestHeader("X-User") String user,
            @RequestHeader("X-Role") String role) {

        return ResponseEntity.ok(productService.inspectInventory(user, role));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(
            @PathVariable Long id,
            @RequestHeader("X-User") String user,
            @RequestHeader("X-Role") String role) {

        productService.deleteProduct(id, user, role);
        return ResponseEntity.ok("Đã xóa sản phẩm thành công");
    }
}