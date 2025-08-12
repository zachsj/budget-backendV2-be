package org.budget.budgetbackend.service;

import org.budget.budgetbackend.exception.BudgetNotFoundException;
import org.budget.budgetbackend.model.Budget;
import org.budget.budgetbackend.model.Transaction;
import org.budget.budgetbackend.repository.BudgetRepository;
import org.budget.budgetbackend.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.time.LocalDate;


@Service
public class BudgetService {
    private final BudgetRepository budgetRepository;
    private final TransactionRepository transactionRepository;

    public BudgetService(BudgetRepository budgetRepository,
                         TransactionRepository transactionRepository
                         ) {
        this.budgetRepository = budgetRepository;
        this.transactionRepository = transactionRepository;
    }

    public Budget createBudget(Budget budget) {
        return budgetRepository.save(budget);
    }

    public Budget updateBudget(Long id, Budget updatedBudget) {
        Budget existingBudget = budgetRepository.findById(id)
                .orElseThrow(() -> new BudgetNotFoundException("Budget not found with ID: " + id));

        existingBudget.setCategory(updatedBudget.getCategory());
        existingBudget.setAmount(updatedBudget.getAmount());
        existingBudget.setPeriod(updatedBudget.getPeriod());
        existingBudget.setEnabled(updatedBudget.isEnabled());

        return budgetRepository.save(existingBudget);
    }

    public void deleteBudget(Long id) {
        if (!budgetRepository.existsById(id)) {
            throw new BudgetNotFoundException("Budget not found with ID: " + id);
        }

        budgetRepository.deleteById(id);
    }

    public List<Budget> getAllBudgets() {
        return budgetRepository.findAll();
    }


    public Map<String, Object> getBudgetsVsActualSpend(LocalDate startDate, LocalDate endDate) {
        List<Budget> budgets = budgetRepository.findAll();
        Map<String, Object> result = new HashMap<>();

        for (Budget budget : budgets) {
            if (!budget.isEnabled()) continue; //skip disabled budgets

            BigDecimal actualSpend = calculateActualSpend(budget, startDate, endDate);
            boolean overspent = actualSpend.compareTo(budget.getAmount()) > 0;

            // Calculate percentage of budget spent
            BigDecimal percentageSpent = actualSpend
                    .divide(budget.getAmount(), 2, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100));

            Map<String, Object> budgetInfo = new HashMap<>();
            budgetInfo.put("actualSpend", actualSpend);
            budgetInfo.put("budgetAmount", budget.getAmount());
            budgetInfo.put("overspent", overspent);
            budgetInfo.put("percentageSpent", percentageSpent);

            result.put(budget.getCategory().getName(), budgetInfo);
        }

        //result.put("alerts", alerts);
        return result;
    }

    private BigDecimal calculateActualSpend(Budget budget, LocalDate startDate, LocalDate endDate) {
        if (!budget.isEnabled()) return BigDecimal.ZERO; // Return 0 if disabled

            // Fetch transactions related to the budget that fall within the date range
        List<Transaction> transactions = transactionRepository.findByBudgetFromAndDateBetween(
                budget, startDate, endDate);

        // Calculate total spend
        return transactions.stream()
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Include future recurring transactions
        //if (budget.isEnabled()) {
        // logic to calculate future recurring transactions
        //}
    }

   public List<Map<String, Object>> getTopSpendingCategories(
           LocalDate startDate, LocalDate endDate
   ) {
            List<Map<String, Object>> topSpending = new ArrayList<>();

            // Fetch all transactions
            List<Transaction> allTransactions = transactionRepository.
                    findByDateBetween(startDate, endDate); // Renamed variable

            // Create a map to store total spending per category
       Map<Budget, BigDecimal> spendingMap = new HashMap<>();

       for (Transaction transaction : allTransactions) {
           Budget budget = transaction.getBudgetFrom();
           if (budget != null && budget.isEnabled()) {
               spendingMap.put(budget, spendingMap.getOrDefault(budget, BigDecimal.ZERO)
                       .add(transaction.getAmount()));
           }
       }

       spendingMap.entrySet().stream()
               .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
               .limit(5)
               .forEach(entry -> {
                   Map<String, Object> budgetInfo = new HashMap<>();
                   budgetInfo.put("category", entry.getKey().getCategory()); // or getDescription()
                   budgetInfo.put("totalSpend", entry.getValue().doubleValue());
                   topSpending.add(budgetInfo);
               });

       return topSpending;
        }

        public Map<String, BigDecimal> getMonthlySpending(LocalDate startDate, LocalDate endDate) {
        //System.out.println("getMonthlySpending() CALLED");
            Map<String, BigDecimal> monthlySpending = new HashMap<>();

            // Fetch all transactions
            List<Transaction> transactions = transactionRepository.findByDateBetween(startDate, endDate);

            for (Transaction transaction : transactions) {
                if (transaction.getTransactionType() == null) continue;
                if ("INCOME".equalsIgnoreCase(transaction.getTransactionType())) continue;

                Budget budget = transaction.getBudgetFrom();
                if (budget != null && !budget.isEnabled()) continue; //skip disabled


                String monthYear = transaction.getDate().getYear() + "-" + String
                        .format("%02d", transaction.getDate().getMonthValue());
                System.out.println("Adding to month " + monthYear + ": " + transaction.getAmount() + " [" + transaction.getTransactionType() + "]");



                monthlySpending.put(monthYear, monthlySpending.getOrDefault(monthYear, BigDecimal.ZERO)
                        .add(transaction.getAmount()));
            }

            return monthlySpending;
        }

    public List<String> getBudgetAlerts(LocalDate startDate, LocalDate endDate) {
        List<Budget> budgets = budgetRepository.findAll();
        List<String> alerts = new ArrayList<>();

        for (Budget budget : budgets) {
            if (!budget.isEnabled()) continue; // skip disabled budgets

            BigDecimal actualSpend = calculateActualSpend(budget, startDate, endDate);
            BigDecimal percentageSpent = actualSpend
                    .divide(budget.getAmount(), 2, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100));

            if (percentageSpent.compareTo(BigDecimal.valueOf(100)) >= 0) {
                alerts.add("You have hit or exceeded your budget for " + budget.getCategory().getName());
            } else if (percentageSpent.compareTo(BigDecimal.valueOf(75)) >= 0) {
                alerts.add("Warning: You have reached 75% of your budget for " + budget.getCategory().getName());
            }
        }
        return alerts;
    }

}

