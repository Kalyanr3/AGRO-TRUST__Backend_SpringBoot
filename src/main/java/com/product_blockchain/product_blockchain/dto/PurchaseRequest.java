package com.product_blockchain.product_blockchain.dto;

import lombok.Data;

@Data
public class PurchaseRequest {

    private Long userId;
    private Long productId;
    private int quantity = 1;  // default 1
}
