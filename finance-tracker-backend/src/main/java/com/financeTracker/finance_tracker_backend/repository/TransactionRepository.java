package com.financeTracker.finance_tracker_backend.repository;

import com.financeTracker.finance_tracker_backend.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction,Long>{
	List<Transaction> findByUserId(Long userId);
	
	@Query("SELECT COALESCE(SUM(t.amount), 0) FROM Transaction t " +
	           "WHERE t.user.id = :userId " +
	           "AND t.category.id = :categoryId " +
	           "AND t.type = 'EXPENSE' " +
	           "AND FUNCTION('MONTH', t.date) = :month " +
	           "AND FUNCTION('YEAR', t.date) = :year")
	    BigDecimal getTotalSpentForCategoryInMonth(
	        @Param("userId") Long userId,
	        @Param("categoryId") Long categoryId,
	        @Param("month") Integer month,
	        @Param("year") Integer year
	    );
}
