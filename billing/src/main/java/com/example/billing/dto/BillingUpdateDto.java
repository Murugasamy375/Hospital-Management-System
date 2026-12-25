package com.example.billing.dto;

import java.math.BigDecimal;

public class BillingUpdateDto {
	private BigDecimal amount;
    private String status;
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
    
}
