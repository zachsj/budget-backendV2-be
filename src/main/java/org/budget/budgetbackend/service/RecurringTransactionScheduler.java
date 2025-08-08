/*
package org.budget.budgetbackend.service;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

*/
/*public class RecurringTransactionScheduler {
    private final TransactionService transactionService;
    private final ScheduledExecutorService scheduler;

    public RecurringTransactionScheduler(TransactionService transactionService) {
        this.transactionService = transactionService;
        this.scheduler = Executors.newScheduledThreadPool(1);
    }

    public void startScheduler() {
        scheduler.scheduleAtFixedRate(transactionService::generateRecurringTransactions,
                0, 24, TimeUnit.HOURS); // Every 24 hours
    }

    public void stopScheduler() {
        scheduler.shutdown();
    }
} *//*


import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class RecurringTransactionScheduler {

    private final TransactionService transactionService;

    public RecurringTransactionScheduler(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @Scheduled(cron = "0 0 0 * * *") // Runs at midnight every day
    public void generateRecurringTransactions() {
        transactionService.generateRecurringTransactions();
    }
}
*/



