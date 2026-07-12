package com.financeTracker.finance_tracker_backend.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name="budgets")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Budget {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable=false)
	private BigDecimal monthlyLimit;
	
	@Column(nullable=false)
	private Integer month;
	
	@Column(nullable=false)
	private Integer year;
	
	@ManyToOne
	@JoinColumn(name="category_id",nullable=false)
	private Category category;
	
	@ManyToOne
	@JoinColumn(name="user_id",nullable=false)
	private User user;
}
