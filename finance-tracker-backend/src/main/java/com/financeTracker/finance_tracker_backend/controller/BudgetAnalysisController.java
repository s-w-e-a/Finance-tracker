package com.financeTracker.finance_tracker_backend.controller;

import com.financeTracker.finance_tracker_backend.dto.BudgetAnalysisDTO;
import com.financeTracker.finance_tracker_backend.service.BudgetAnalysisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/budget-analysis")
public class BudgetAnalysisController {

    @Autowired
    private BudgetAnalysisService budgetAnalysisService;

    @GetMapping
    public ResponseEntity<List<BudgetAnalysisDTO>> getBudgetAnalysis() {
        return ResponseEntity.ok(budgetAnalysisService.getBudgetAnalysis());
    }
}
