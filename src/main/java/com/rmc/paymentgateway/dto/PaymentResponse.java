package com.rmc.paymentgateway.dto;

public class PaymentResponse {

    private String transactionId;
    private String paymentRef;
    private String status;
    private String message;
    private double amount;

    public PaymentResponse() {}

    public PaymentResponse(String transactionId, String paymentRef, String status, String message, double amount) {
        this.transactionId = transactionId;
        this.paymentRef = paymentRef;
        this.status = status;
        this.message = message;
        this.amount = amount;
    }

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }

    public String getPaymentRef() { return paymentRef; }
    public void setPaymentRef(String paymentRef) { this.paymentRef = paymentRef; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
}
