package org.budget.budgetbackend.dto;

import org.budget.budgetbackend.model.Category;
import org.budget.budgetbackend.model.AccountType;

public class TransactionFilter {
    private String startDate;
    private String endDate;
    //private Long categoryId;
    private Long budgetFromId;
    private AccountType accountFrom;

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    /*public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }*/

    public Long getBudgetFromId() {
        return budgetFromId;
    }

    public void setBudgetFromId(Long budgetFromId) {
        this.budgetFromId = budgetFromId;
    }

    public AccountType getAccountFrom() {
        return accountFrom;
    }

    public void setAccountFrom(AccountType accountFrom) {
        this.accountFrom = accountFrom;
    }
}
