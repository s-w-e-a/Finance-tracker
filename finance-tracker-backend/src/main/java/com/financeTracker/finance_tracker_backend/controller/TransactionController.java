package com.financeTracker.finance_tracker_backend.controller;

import com.financeTracker.finance_tracker_backend.dto.TransactionDTO;
import com.financeTracker.finance_tracker_backend.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import jakarta.servlet.http.HttpServletResponse;
import java.io.PrintWriter;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
	@Autowired
    private TransactionService transactionService;

    @GetMapping
    public ResponseEntity<List<TransactionDTO>> getAllTransactions() {
        return ResponseEntity.ok(transactionService.getAllTransactions());
    }

    @PostMapping
    public ResponseEntity<TransactionDTO> createTransaction(@RequestBody TransactionDTO dto) {
        return ResponseEntity.ok(transactionService.createTransaction(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TransactionDTO> updateTransaction(@PathVariable Long id, @RequestBody TransactionDTO dto) {
        return ResponseEntity.ok(transactionService.updateTransaction(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaction(@PathVariable Long id) {
        transactionService.deleteTransaction(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/export")
    public void exportTransactionsToCsv(HttpServletResponse response) throws java.io.IOException {
        response.setContentType("text/csv");
        response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=transactions.csv");

        List<TransactionDTO> transactions = transactionService.getAllTransactions();

        PrintWriter writer = response.getWriter();
        writer.println("Date,Description,Category,Type,Amount");

        for (TransactionDTO t : transactions) {
            writer.println(
                t.getDate() + "," +
                t.getDescription() + "," +
                t.getCategoryName() + "," +
                t.getType() + "," +
                t.getAmount()
            );
        }

        writer.flush();
        writer.close();
    }
}
    
