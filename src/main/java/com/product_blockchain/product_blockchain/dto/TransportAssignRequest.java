package com.product_blockchain.product_blockchain.dto;

import lombok.Data;

@Data
public class TransportAssignRequest {
    private Long transporterId;
    private String vehicleNo;
    private String driverName;
    private String driverContact;
}
