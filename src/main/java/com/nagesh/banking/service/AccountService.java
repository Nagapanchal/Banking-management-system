package com.nagesh.banking.service;

import com.nagesh.banking.dto.AccountRequestDTO;
import com.nagesh.banking.dto.TransferRequestDTO;
import com.nagesh.banking.entity.Account;

public interface AccountService {
	Account createAccount(AccountRequestDTO dto);
	Account getAccount(long id);
	Account deposit(long id, double amount);
	Account withdraw(long id, double amount);
		
	void transfer(TransferRequestDTO dto);
	
}
