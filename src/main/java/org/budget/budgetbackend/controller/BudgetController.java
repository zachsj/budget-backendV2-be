package org.budget.budgetbackend.controller;

import org.budget.budgetbackend.model.Budget;
import org.budget.budgetbackend.service.BudgetService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/budgets")
public class BudgetController {
    private final BudgetService budgetService;


    public BudgetController(BudgetService budgetService) {
        this.budgetService = budgetService;
    }

    @PostMapping
    public ResponseEntity<Budget> createBudget(@RequestBody Budget budget) {
        Budget createdBudget = budgetService.createBudget(budget);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdBudget);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Budget> updateBudget(
            @PathVariable Long id,
            @RequestBody Budget updatedBudget) {
        Budget budget = budgetService.updateBudget(id, updatedBudget);
        return ResponseEntity.ok(budget);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBudget(@PathVariable Long id) {
        budgetService.deleteBudget(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Budget deleted successfully.");
    }

    @GetMapping
    public ResponseEntity<List<Budget>> getBudgets() {
        List<Budget> budgets = budgetService.getAllBudgets();
        return ResponseEntity.ok(budgets);
    }

    @GetMapping("/spend")
    public ResponseEntity<Map<String, Object>> getBudgetsVsActualSpend(
            @RequestParam LocalDate startDate, @RequestParam LocalDate endDate) {
        Map<String, Object> budgetsVsActualSpend = budgetService.getBudgetsVsActualSpend(startDate, endDate);
        return ResponseEntity.ok(budgetsVsActualSpend);
    }

    @GetMapping("/top-spending")
    public ResponseEntity<List<Map<String, Object>>> getTopSpendingCategories(
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate
    ) {
        List<Map<String, Object>> topSpending = budgetService.getTopSpendingCategories(startDate, endDate);
        return ResponseEntity.ok(topSpending);
    }

    @GetMapping("/monthly-spending")
    public ResponseEntity<Map<String, BigDecimal>> getMonthlySpending(
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate
    ) {
        Map<String, BigDecimal> monthlySpending = budgetService.getMonthlySpending(startDate, endDate);
        return ResponseEntity.ok(monthlySpending);
    }

    @GetMapping("/alerts")
    public ResponseEntity<Map<String, List<String>>> getBudgetAlerts(
            @RequestParam LocalDate startDate, @RequestParam LocalDate endDate) {
        List<String> alerts = budgetService.getBudgetAlerts(startDate, endDate);
        Map<String, List<String>> response = new HashMap<>();
        response.put("alerts", alerts);
        return ResponseEntity.ok(response);
    }


}

