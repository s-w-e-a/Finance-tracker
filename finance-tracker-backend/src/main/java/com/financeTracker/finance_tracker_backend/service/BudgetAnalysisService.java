package com.financeTracker.finance_tracker_backend.service;

import com.financeTracker.finance_tracker_backend.dto.BudgetAnalysisDTO;
import com.financeTracker.finance_tracker_backend.model.Budget;
import com.financeTracker.finance_tracker_backend.model.User;
import com.financeTracker.finance_tracker_backend.repository.BudgetRepository;
import com.financeTracker.finance_tracker_backend.repository.TransactionRepository;
import com.financeTracker.finance_tracker_backend.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BudgetAnalysisService {

    @Autowired
    private BudgetRepository budgetRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private UserRepository userRepository;

    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public List<BudgetAnalysisDTO> getBudgetAnalysis() {
        User user = getCurrentUser();
        List<Budget> budgets = budgetRepository.findByUserId(user.getId());

        return budgets.stream().map(budget -> {
            BigDecimal spent = transactionRepository.getTotalSpentForCategoryInMonth(
                    user.getId(),
                    budget.getCategory().getId(),
                    budget.getMonth(),
                    budget.getYear()
            );

            BigDecimal limit = budget.getMonthlyLimit();
            BigDecimal remaining = limit.subtract(spent);

            double percentageUsed = limit.compareTo(BigDecimal.ZERO) > 0
                    ? spent.divide(limit, 4, RoundingMode.HALF_UP).doubleValue() * 100
                    : 0.0;

            boolean overBudget = spent.compareTo(limit) > 0;

            return new BudgetAnalysisDTO(
                    budget.getCategory().getId(),
                    budget.getCategory().getName(),
                    limit,
                    spent,
                    remaining,
                    percentageUsed,
                    overBudget
            );
        }).collect(Collectors.toList());
    }
}