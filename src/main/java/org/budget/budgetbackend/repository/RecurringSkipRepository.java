package org.budget.budgetbackend.repository;

import org.budget.budgetbackend.model.RecurringSkip;

import org.budget.budgetbackend.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface RecurringSkipRepository extends JpaRepository<RecurringSkip, Long> {

    // Checks if a specific parent/date pair was skipped
    boolean existsByParentAndDate(Transaction parent, LocalDate date);

    void deleteByParent(Transaction parent);

}


