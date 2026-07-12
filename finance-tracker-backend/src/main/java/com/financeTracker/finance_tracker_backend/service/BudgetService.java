package com.financeTracker.finance_tracker_backend.service;

import com.financeTracker.finance_tracker_backend.dto.BudgetDTO;
import com.financeTracker.finance_tracker_backend.model.*;
import com.financeTracker.finance_tracker_backend.repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class BudgetService {
	@Autowired
    private BudgetRepository budgetRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public List<BudgetDTO> getAllBudgets() {
        User user = getCurrentUser();
        return budgetRepository.findByUserId(user.getId())
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public BudgetDTO createBudget(BudgetDTO dto) {
        User user = getCurrentUser();
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Budget budget = new Budget();
        budget.setMonthlyLimit(dto.getMonthlyLimit());

        // Auto-fill current month/year if not provided (remember our earlier discussion!)
        LocalDate today = LocalDate.now();
        budget.setMonth(dto.getMonth() != null ? dto.getMonth() : today.getMonthValue());
        budget.setYear(dto.getYear() != null ? dto.getYear() : today.getYear());

        budget.setUser(user);
        budget.setCategory(category);

        Budget saved = budgetRepository.save(budget);
        return convertToDTO(saved);
    }

    public void deleteBudget(Long id) {
        budgetRepository.deleteById(id);
    }

    private BudgetDTO convertToDTO(Budget b) {
        BudgetDTO dto = new BudgetDTO();
        dto.setId(b.getId());
        dto.setMonthlyLimit(b.getMonthlyLimit());
        dto.setMonth(b.getMonth());
        dto.setYear(b.getYear());
        dto.setCategoryId(b.getCategory().getId());
        dto.setCategoryName(b.getCategory().getName());
        return dto;
    }
}
