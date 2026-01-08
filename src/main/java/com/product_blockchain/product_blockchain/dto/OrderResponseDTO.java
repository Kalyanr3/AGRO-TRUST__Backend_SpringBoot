package com.product_blockchain.product_blockchain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponseDTO {

    private Long orderId;
    private LocalDateTime createdAt;
    private Double totalAmount;
    private String paymentMethod;
    private String paymentStatus;
    private String status;

    private List<OrderItemDTO> items;

    private Long retailerId;
    private String retailerName;

    private String farmerName;


    private Long transporterId;
    private String vehicleType;
    private String vehicleNo;
    private String driverName;
    private String driverContact;

    private Boolean retailerConfirmed;
    private LocalDateTime deliveredDate;
}
