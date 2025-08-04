package org.budget.budgetbackend.repository;

import org.budget.budgetbackend.model.Account;
import org.budget.budgetbackend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AccountRepository extends JpaRepository<Account, Long> {
    List<Account> findByUser(User user);
}
