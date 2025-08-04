package org.budget.budgetbackend;

import org.budget.budgetbackend.model.Category;
import org.budget.budgetbackend.repository.CategoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepository;

    // Constructor for dependency injection
    public DataInitializer(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void run(String... args) {
        List<String> predefinedCategories = Arrays.asList(
                "Housing",
                "Utilities",
                "Food",
                "Transportation",
                "Debt Payments",
                "Personal & Family",
                "Entertainment",
                "Health",
                "Miscellaneous"
        );

        for (String categoryName : predefinedCategories) {
            if (!categoryRepository.existsByName(categoryName)) {
                Category category = new Category();
                category.setName(categoryName);
                categoryRepository.save(category);
            }
        }
    }
}
