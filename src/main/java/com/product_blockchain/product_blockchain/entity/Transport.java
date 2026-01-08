package com.product_blockchain.product_blockchain.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Transport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String driverName;
    private String contact;
    private String vehicleNo;

    private String status = "ASSIGNED";  // ASSIGNED, PICKED_UP, DELIVERED

    @ManyToOne
    private Transporter transporter;

    @OneToOne
    private Order order;
}
