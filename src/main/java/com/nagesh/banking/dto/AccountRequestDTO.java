package com.nagesh.banking.dto;

public class AccountRequestDTO {
	private String accountHolderName;
	private double balance;
	
	public AccountRequestDTO() {
		
	}
	
	public String getAccountHolderName() {
		return accountHolderName;
	}
	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}
	
	public double getBalance() {
		return balance;
	}
	public void setBalance(Double balance) {
		this.balance = balance;
	}

}
