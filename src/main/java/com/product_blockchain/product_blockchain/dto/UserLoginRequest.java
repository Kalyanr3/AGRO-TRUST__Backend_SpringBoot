package com.product_blockchain.product_blockchain.dto;

import lombok.Data;

@Data
public class UserLoginRequest {
    private String email;
    private String password;
}

