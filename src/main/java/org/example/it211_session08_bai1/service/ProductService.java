package org.example.it211_session08_bai1.service;

import org.example.it211_session08_bai1.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Map;

@Service
@Transactional
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void stockIn(String sku, int quantity, String username, String role) {
        int updatedRows = productRepository.increaseStock(sku, quantity);
        if (updatedRows == 0) {
            throw new RuntimeException("Không tìm thấy sản phẩm với SKU: " + sku);
        }
    }

    public void stockOut(String sku, int quantity, String username, String role) {
        int updatedRows = productRepository.decreaseStock(sku, quantity);
        if (updatedRows == 0) {
            throw new RuntimeException("Xuất kho thất bại: SKU không tồn tại hoặc không đủ số lượng tồn kho!");
        }
    }

    public void deleteProduct(Long id, String username, String role) {
        productRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> inspectInventory(String username, String role) {
        Integer totalQty = productRepository.calculateTotalQuantity();
        Double totalValue = productRepository.calculateTotalValue();
        return Map.of(
                "totalQuantity", totalQty != null ? totalQty : 0,
                "totalValue", totalValue != null ? totalValue : 0.0
        );
    }
}