package com.product_blockchain.product_blockchain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TransportDTO {
    private Long id;
    private Long orderId;
    private String status;
}
