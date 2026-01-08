package com.product_blockchain.product_blockchain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemDTO {
    private String productName;
    private Integer quantity;
    private Double price;
    private Double total;
    private String farmerName;
}
