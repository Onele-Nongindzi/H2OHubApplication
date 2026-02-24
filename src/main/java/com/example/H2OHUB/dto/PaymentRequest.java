package com.example.H2OHUB.dto;

public class PaymentRequest {
    private String email;
    private int amountInKobo; // e.g., 500000 for ₦5,000
    private String orderId;

    // getters and setters
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int getAmountInKobo() { return amountInKobo; }
    public void setAmountInKobo(int amountInKobo) { this.amountInKobo = amountInKobo; }
    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
}