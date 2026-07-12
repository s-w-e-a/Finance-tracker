package com.financeTracker.finance_tracker_backend.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;


@Entity
@Table(name="transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable=false)
	private BigDecimal amount;
	
	@Column(nullable=false)
	private LocalDate date;
	
	private String description;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable=false)
	private CategoryType type;
	
	@ManyToOne
	@JoinColumn(name="category_id",nullable=false)
	private Category category;
	
	@ManyToOne
	@JoinColumn(name="user_id",nullable=false)
	private User user;
}
