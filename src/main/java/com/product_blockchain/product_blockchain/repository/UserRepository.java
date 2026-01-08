package com.product_blockchain.product_blockchain.repository;


import com.product_blockchain.product_blockchain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}

