package com.product_blockchain.product_blockchain.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class ProductDTO {

    private Long id;
    private String name;
    private String category;
    private Double price;
    private String batchNumber;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate productionDate;

    private String description;
    private String imagePath;
    private String qrCodePath;

    private String farmerEmail;
    private String farmerName;

    private LocalDateTime createdAt;

    private int quantity;

    // ⭐ NEW FIELD — REQUIRED FOR RETAILER FILTER
    private Long retailerId;

    // ⭐ IMPORTANT — MANUALLY ADD GETTER & SETTER
    public Long getRetailerId() {
        return retailerId;
    }

    public void setRetailerId(Long retailerId) {
        this.retailerId = retailerId;
    }

    public String getImageUrl() {
        if (imagePath == null || imagePath.isEmpty()) return null;
        return "http://localhost:8080/uploads/" + imagePath;
    }

    public String getQrCodeUrl() {
        if (qrCodePath == null || qrCodePath.isEmpty()) return null;
        return "http://localhost:8080" + qrCodePath;
    }

    public String get_name() {
        return this.name;
    }

    public String getFarmerEmail() {
        return this.farmerEmail;
    }
}
