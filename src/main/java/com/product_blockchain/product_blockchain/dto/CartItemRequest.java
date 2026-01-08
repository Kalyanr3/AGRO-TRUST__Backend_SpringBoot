package com.product_blockchain.product_blockchain.dto;

import lombok.Data;

@Data
public class CartItemRequest {
    private Long retailerId;
    private Long productId;
    private int quantity;

    public CartItemRequest() {}

    public Long getRetailerId() {
        return retailerId;
    }

    public void setRetailerId(Long retailerId) {
        this.retailerId = retailerId;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
