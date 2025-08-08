package org.budget.budgetbackend;

//import org.budget.budgetbackend.service.RecurringTransactionScheduler;
import org.budget.budgetbackend.service.TransactionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
//@EnableScheduling
public class BudgetBackEndApplication {
    public static void main(String[] args) {
        SpringApplication.run(BudgetBackEndApplication.class, args);
    }

    /*@Bean
    public CommandLineRunner run(TransactionService transactionService) {
        return args -> {
            // generate upcoming recurring transaction immediately on startup
            transactionService.generateRecurringTransactions();

            // start recurring scheduler for future dates.
            //RecurringTransactionScheduler scheduler = new RecurringTransactionScheduler(transactionService);
            //scheduler.startScheduler(); // Start the scheduler
        };
    } */
}
