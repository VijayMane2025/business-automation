package com.business.business.automation.dto;



import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ProductResponse {

    private Long id;
    private Long sellerId;
    private String productName;
    private String productLink;
    private String productImage;
    private BigDecimal listedPrice;
    private BigDecimal offerPrice;
    private String status;
    private LocalDateTime createdAt;

    public ProductResponse(Long id, Long sellerId,
            String productName, String productLink,
            String productImage, BigDecimal listedPrice,
            BigDecimal offerPrice, String status,
            LocalDateTime createdAt) {

        this.id = id;
        this.sellerId = sellerId;
        this.productName = productName;
        this.productLink = productLink;
        this.productImage = productImage;
        this.listedPrice = listedPrice;
        this.offerPrice = offerPrice;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public Long getSellerId() { return sellerId; }
    public String getProductName() { return productName; }
    public String getProductLink() { return productLink; }
    public String getProductImage() { return productImage; }
    public BigDecimal getListedPrice() { return listedPrice; }
    public BigDecimal getOfferPrice() { return offerPrice; }
    public String getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}

