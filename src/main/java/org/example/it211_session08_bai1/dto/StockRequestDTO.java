package org.example.it211_session08_bai1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class StockRequestDTO {
    @NotBlank(message = "SKU không được để trống")
    private String sku;

    @Positive(message = "Số lượng phải lớn hơn 0")
    private int quantity;
}
