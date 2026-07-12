package com.financeTracker.finance_tracker_backend.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class TransactionDTO {
	private Long id;
	private BigDecimal amount;
	private LocalDate date;
	private String description;
	private String type;
	private Long categoryId;
	private String categoryName;
}
