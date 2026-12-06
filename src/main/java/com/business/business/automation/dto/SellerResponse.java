package com.business.business.automation.dto;


import java.time.LocalDateTime;

import com.business.business.automation.entity.SellerStatus;

public class SellerResponse {

    private Long id;
    private String sellerName;
    private String phone;
    private String email;
    private String platformName;
    private String sellerCode;
    private SellerStatus status;
    private LocalDateTime createdAt;

    public SellerResponse(
            Long id,
            String sellerName,
            String phone,
            String email,
            String platformName,
            String sellerCode,
            SellerStatus status,
            LocalDateTime createdAt) {

        this.id = id;
        this.sellerName = sellerName;
        this.phone = phone;
        this.email = email;
        this.platformName = platformName;
        this.sellerCode = sellerCode;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getSellerName() {
        return sellerName;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public String getPlatformName() {
        return platformName;
    }

    public String getSellerCode() {
        return sellerCode;
    }

    public SellerStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
