package com.nagesh.banking.dto;

public class TransferRequestDTO {
	private long fromAccountId;
	private long toAccountId;
	private double amount;
	
	public TransferRequestDTO() {
		
	}
	public long getFromAccountId() {
		return fromAccountId;
	}
	public void setFromAccountId(long fromAccountId) {
		this.fromAccountId = fromAccountId;
	}
	
	public long getToAccountId() {
		return toAccountId;
	}
	public void setAccountId(long toAccountId) {
		this.toAccountId = toAccountId;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}

}
