package com.financeTracker.finance_tracker_backend.repository;

import com.financeTracker.finance_tracker_backend.model.Budget;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BudgetRepository extends JpaRepository<Budget,Long>{
	List<Budget> findByUserId(Long userId);
}
