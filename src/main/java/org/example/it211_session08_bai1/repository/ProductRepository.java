package org.example.it211_session08_bai1.repository;

import org.example.it211_session08_bai1.model.InventoryLog;
import org.example.it211_session08_bai1.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Modifying
    @Query("UPDATE Product p SET p.quantity = p.quantity + :quantity WHERE p.sku = :sku")
    int increaseStock(@Param("sku") String sku, @Param("quantity") Integer quantity);

    @Modifying
    @Query("UPDATE Product p SET p.quantity = p.quantity - :quantity WHERE p.sku = :sku AND p.quantity >= :quantity")
    int decreaseStock(@Param("sku") String sku, @Param("quantity") Integer quantity);

    @Query("SELECT SUM(p.quantity) FROM Product p")
    Integer calculateTotalQuantity();

    @Query("SELECT SUM(p.quantity * p.price) FROM Product p")
    Double calculateTotalValue();
}

