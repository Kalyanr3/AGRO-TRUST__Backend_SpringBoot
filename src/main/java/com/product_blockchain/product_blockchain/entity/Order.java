package com.product_blockchain.product_blockchain.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Link to retailer
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "retailer_id")
    private Retailer retailer;

    @Column(name = "farmer_id")
    private Long farmerId;

    @Column(name = "transporter_id")
    private Long transporterId;

    private String vehicleNo;
    private String driverName;
    private String driverContact;

    @Column(name = "vehicle_type")
    private String vehicleType;


    @Column(name = "total_amount")
    private Double totalAmount;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "delivered_date")
    private LocalDateTime deliveredDate;

    @Column(name = "status")
    private String status;  // PROCESSING / DISPATCHED / DELIVERED

    @Column(name = "payment_method")
    private String paymentMethod;

    @Column(name = "payment_status")
    private String paymentStatus;  // PAID / PENDING

    @Column(name = "retailer_confirmed")
    private Boolean retailerConfirmed;


    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnoreProperties({"order"})
    private List<CartItem> items;

}