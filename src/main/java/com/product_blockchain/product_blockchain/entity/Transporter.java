package com.product_blockchain.product_blockchain.entity;

import jakarta.persistence.*;
import lombok.*;



@Entity
@Table(name = "transporters")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transporter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String phone;
    private String vehicleNo;
    private String password;

    // We are storing transporterId in Order as Long. If you prefer,
    // you can map a bidirectional relationship later.
}
