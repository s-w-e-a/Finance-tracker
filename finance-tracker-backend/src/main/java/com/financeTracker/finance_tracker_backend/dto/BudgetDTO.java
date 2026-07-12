package com.financeTracker.finance_tracker_backend.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class BudgetDTO {
	private Long id;
    private BigDecimal monthlyLimit;
    private Integer month;
    private Integer year;
    private Long categoryId;
    private String categoryName;
}
