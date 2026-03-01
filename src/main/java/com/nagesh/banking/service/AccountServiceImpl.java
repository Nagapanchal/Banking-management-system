package com.nagesh.banking.service;

import org.springframework.stereotype.Service;

import com.nagesh.banking.dto.AccountRequestDTO;
import com.nagesh.banking.dto.TransferRequestDTO;
import com.nagesh.banking.entity.Account;
import com.nagesh.banking.exception.ResourceNotFoundException;
import com.nagesh.banking.repository.AccountRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService{
	private final AccountRepository repository;
	
	public AccountServiceImpl(AccountRepository repository) {
		this.repository = repository;
	}

	@Override
	public Account createAccount(AccountRequestDTO dto) {
		Account account = new Account(dto.getAccountHolderName(), dto.getBalance());
		return repository.save(account);
	}

	@Override
	public Account getAccount(long id) {
		return repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Account not found"));
	}

	@Override
	public Account deposit(long id, double amount) {
		Account account = getAccount(id);
		account.setBalance(account.getBalance()+amount);
		return repository.save(account);
	}

	@Override
	public Account withdraw(long id, double amount) {
		Account account = getAccount(id);
		if(account.getBalance() < amount) {
			throw new RuntimeException("Insufficient balance");
		}
		account.setBalance(account.getBalance()-amount);
		return repository.save(account);
	}

	@Transactional
	@Override
	public void transfer(TransferRequestDTO dto) {
		Account from = getAccount(dto.getFromAccountId());
		Account to = getAccount(dto.getToAccountId());
		if(from.getBalance() < dto.getAmount()) {
			throw new RuntimeException("Insufficient balace");
		}
		from.setBalance(from.getBalance()-dto.getAmount());
		to.setBalance(to.getBalance()+ dto.getAmount());
		repository.save(from);
		repository.save(to);
	}
	

}
