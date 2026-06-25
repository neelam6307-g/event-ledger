package com.event.gateway.dto;

import java.time.Instant;
import jakarta.validation.constraints.Pattern;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class EventRequest {

    @NotBlank
    private String eventId;

    @NotBlank
    private String accountId;

    @NotBlank
    @Pattern(regexp = "CREDIT|DEBIT",
             message = "Type must be CREDIT or DEBIT")
    private String type;

    @Positive
    private Double amount;

    @NotBlank
    private String currency;

    @NotNull
    private Instant eventTimestamp;

	public String getEventId() {
		return eventId;
	}

	public void setEventId(String eventId) {
		this.eventId = eventId;
	}

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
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

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public Instant getEventTimestamp() {
		return eventTimestamp;
	}

	public void setEventTimestamp(Instant eventTimestamp) {
		this.eventTimestamp = eventTimestamp;
	}

	@Override
	public String toString() {
		return "EventRequest [eventId=" + eventId + ", accountId=" + accountId + ", type=" + type + ", amount=" + amount
				+ ", currency=" + currency + ", eventTimestamp=" + eventTimestamp + "]";
	}
    
    
    
    
}