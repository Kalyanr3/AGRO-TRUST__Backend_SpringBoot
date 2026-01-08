package com.product_blockchain.product_blockchain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "retailers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Retailer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String storeName;
    private String ownerName;

    private String email;
    private String password;
    private String phone;

    private String address;           // ← ADD THIS
    private String businessLicense;   // ← ADD THIS

    @OneToMany(mappedBy = "retailer", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Order> orders;

    @OneToMany(mappedBy = "retailer", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<CartItem> cartItems;
}
