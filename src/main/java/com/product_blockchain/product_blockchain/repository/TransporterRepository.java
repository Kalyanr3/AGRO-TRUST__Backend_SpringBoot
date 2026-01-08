package com.product_blockchain.product_blockchain.repository;

import com.product_blockchain.product_blockchain.entity.Transporter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TransporterRepository extends JpaRepository<Transporter, Long> {
    Optional<Transporter> findByEmail(String email);
}
