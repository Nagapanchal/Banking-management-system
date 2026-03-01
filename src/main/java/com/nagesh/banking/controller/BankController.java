package com.nagesh.banking.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.nagesh.banking.dto.AccountRequestDTO;
import com.nagesh.banking.dto.TransferRequestDTO;
import com.nagesh.banking.entity.Account;
import com.nagesh.banking.service.AccountService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class BankController {
	private final AccountService service;
	
	public BankController(AccountService service) {
		this.service = service;
	}
	
	@PostMapping
	public Account createAccount(@RequestBody AccountRequestDTO dto) {
		return service.createAccount(dto);
	}
	
	@GetMapping("/{id}")
	public Account getAccount(@PathVariable long id) {
		return service.getAccount(id);
	}
	
	@PutMapping("/{id}/deposit")
	public Account deposit(@PathVariable long id,@RequestParam double amount) {
		return service.deposit(id, amount);
	}
	
	@PutMapping("/{id}/withdraw")
	public Account withdraw(@PathVariable long id,@RequestParam double amount) {
		return service.withdraw(id, amount);
	}
	
	@PostMapping("/transfer")
	public String transfer(@RequestBody TransferRequestDTO dto) {
		service.transfer(dto);
		return "Transfer successful";		
	}
}
