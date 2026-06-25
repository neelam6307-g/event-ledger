package com.account.event.dto;

public class TransactionRequest {

    private String eventId;

    private String type;

    private Double amount;

    public TransactionRequest() {
    }

    public TransactionRequest(String eventId, String type, Double amount) {
        this.eventId = eventId;
        this.type = type;
        this.amount = amount;
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "TransactionRequest [eventId=" + eventId + ", type=" + type + ", amount=" + amount + "]";
    }
}