package com.financeTracker.finance_tracker_backend.dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class BudgetAnalysisDTO {
	private Long categoryId;
    private String categoryName;
    private BigDecimal monthlyLimit;
    private BigDecimal amountSpent;
    private BigDecimal remaining;
    private Double percentageUsed;
    private boolean overBudget;
}
