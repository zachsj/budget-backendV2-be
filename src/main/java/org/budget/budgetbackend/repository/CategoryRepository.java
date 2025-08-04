package org.budget.budgetbackend.repository;

import org.budget.budgetbackend.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    boolean existsByName(String name); // Method to check if a category exists
}
