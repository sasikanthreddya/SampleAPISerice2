package com.rmc.paymentgateway.dto;

public class PaymentRequest {

    private String transactionId;
    private double amount;

    public PaymentRequest() {}

    public PaymentRequest(String transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
}
