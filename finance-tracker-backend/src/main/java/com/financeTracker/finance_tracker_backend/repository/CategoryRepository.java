package com.financeTracker.finance_tracker_backend.repository;

import com.financeTracker.finance_tracker_backend.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,Long>{

}
