package com.business.business.automation.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "buyers")
public class Buyer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "buyer_name", nullable = false, length = 150)
    private String buyerName;

    @Column(length = 15)
    private String phone;

    @Column(length = 150)
    private String email;

    @Column(name = "account_name", length = 150)
    private String accountName;

    @Column(name = "whatsapp_opt_in")
    private Boolean whatsappOptIn = false;

    @Column(length = 30)
    private String status = "ACTIVE";

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
        if (whatsappOptIn == null) {
            whatsappOptIn = false;
        }
        if (status == null) {
            status = "ACTIVE";
        }
    }

    public Buyer() {}

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public String getBuyerName() { return buyerName; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getAccountName() { return accountName; }
    public Boolean getWhatsappOptIn() { return whatsappOptIn; }
    public String getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setUserId(Long userId) { this.userId = userId; }
    public void setBuyerName(String buyerName) { this.buyerName = buyerName; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setEmail(String email) { this.email = email; }
    public void setAccountName(String accountName) { this.accountName = accountName; }
    public void setWhatsappOptIn(Boolean whatsappOptIn) {
        this.whatsappOptIn = whatsappOptIn;
    }
    public void setStatus(String status) { this.status = status; }
}
