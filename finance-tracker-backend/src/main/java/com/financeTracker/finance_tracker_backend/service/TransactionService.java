package com.financeTracker.finance_tracker_backend.service;

import com.financeTracker.finance_tracker_backend.dto.TransactionDTO;
import com.financeTracker.finance_tracker_backend.model.*;
import com.financeTracker.finance_tracker_backend.repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionService {
	
	@Autowired
	private TransactionRepository transactionRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private CategoryRepository categoryRepository;
	
	//Get the current logged in user from security context.
	private User getCurrentUser() {
		String username=SecurityContextHolder.getContext().getAuthentication().getName();
		return userRepository.findByUsername(username).orElseThrow(()-> new RuntimeException("User not found."));
		
	}
	
	public List<TransactionDTO> getAllTransactions(){
		User user=getCurrentUser();
		return transactionRepository.findByUserId(user.getId()).stream().map(this::convertToDTO).collect(Collectors.toList());
		
	}
	
	public TransactionDTO createTransaction(TransactionDTO dto) {
		User user=getCurrentUser();
		Category category=categoryRepository.findById(dto.getCategoryId()).orElseThrow(()-> new RuntimeException("Category not found."));
		
		Transaction transaction=new Transaction();
		transaction.setAmount(dto.getAmount());
		transaction.setDate(dto.getDate());
		transaction.setDescription(dto.getDescription());
		transaction.setType(CategoryType.valueOf(dto.getType()));
		transaction.setUser(user);
		transaction.setCategory(category);
		
		Transaction saved=transactionRepository.save(transaction);
		return convertToDTO(saved);
	}
	
	public TransactionDTO updateTransaction(Long id,TransactionDTO dto) {
		Transaction transaction=transactionRepository.findById(id).orElseThrow(()->new RuntimeException("Transaction not found."));
		Category category=categoryRepository.findById(dto.getCategoryId()).orElseThrow(()->new RuntimeException("Category not found."));
		
		transaction.setAmount(dto.getAmount());
		transaction.setDate(dto.getDate());
		transaction.setDescription(dto.getDescription());
		transaction.setType(CategoryType.valueOf(dto.getType()));
		transaction.setCategory(category);
		
		Transaction updated=transactionRepository.save(transaction);
		return convertToDTO(updated);
	}
	
	public void deleteTransaction(Long id) {
		transactionRepository.deleteById(id);
	}
	
	//Convert entity to dto
	private TransactionDTO convertToDTO(Transaction t) {
		TransactionDTO dto=new TransactionDTO();
		dto.setId(t.getId());
		dto.setAmount(t.getAmount());
		dto.setDate(t.getDate());
		dto.setDescription(t.getDescription());
		dto.setType(t.getType().name());
		dto.setCategoryId(t.getCategory().getId());
		dto.setCategoryName(t.getCategory().getName());
		return dto;
	}
}

