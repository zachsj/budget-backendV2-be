package org.budget.budgetbackend.dto;

import org.budget.budgetbackend.model.AccountType;

import java.math.BigDecimal;

public class AccountRequest {
    private String description;
    private AccountType type;
    private BigDecimal balance;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public AccountType getType() {
        return type;
    }

    public void setType(AccountType type) {
        this.type = type;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
