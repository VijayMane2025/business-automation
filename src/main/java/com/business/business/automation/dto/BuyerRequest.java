package com.business.business.automation.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class BuyerRequest {

    private Long userId;

    @NotBlank(message = "Buyer name is required")
    @Size(max = 150)
    private String buyerName;

    @Size(max = 15)
    private String phone;

    @Size(max = 150)
    private String email;

    @Size(max = 150)
    private String accountName;

    private Boolean whatsappOptIn;

    public Long getUserId() { return userId; }
    public String getBuyerName() { return buyerName; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getAccountName() { return accountName; }
    public Boolean getWhatsappOptIn() { return whatsappOptIn; }

    public void setUserId(Long userId) { this.userId = userId; }
    public void setBuyerName(String buyerName) { this.buyerName = buyerName; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setEmail(String email) { this.email = email; }
    public void setAccountName(String accountName) { this.accountName = accountName; }
    public void setWhatsappOptIn(Boolean whatsappOptIn) {
        this.whatsappOptIn = whatsappOptIn;
    }
}
