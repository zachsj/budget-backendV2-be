package org.budget.budgetbackend.service;

import org.budget.budgetbackend.dto.AccountRequest;
import org.budget.budgetbackend.exception.UserNotFoundException;
import org.budget.budgetbackend.model.Account;
import org.budget.budgetbackend.model.User;
import org.budget.budgetbackend.repository.AccountRepository;
import org.springframework.stereotype.Service;

import org.budget.budgetbackend.exception.AccountNotFoundException;
import java.util.List;
import java.util.Optional;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final UserService userService;

    public AccountService(AccountRepository accountRepository, UserService userService) {
        this.accountRepository = accountRepository;
        this.userService = userService;
    }

    public void trackAccount(AccountRequest request, String token) {
        User user = userService.findBySessionToken(token)
                .orElseThrow(() -> new UserNotFoundException("User not found or token expired"));

        Account account = new Account();
        account.setDescription(request.getDescription());
        account.setType(request.getType());
        account.setBalance(request.getBalance());
        account.setUser(user);

        accountRepository.save(account);
    }

    public List<Account> getUserAccountsByToken(String token) {
        User user = userService.findBySessionToken(token)
                .orElseThrow(() -> new UserNotFoundException("User not found or token expired"));
        return accountRepository.findByUser(user);
    }

    public Optional<Account> getAccountByIdForUser(Long id, String token) {
        User user = userService.findBySessionToken(token)
                .orElseThrow(() -> new UserNotFoundException("User not found or token expired"));

        return accountRepository.findById(id)
                .filter(account -> account.getUser().getId().equals(user.getId()));
    }


    public void updateAccount(Long id, AccountRequest request, String token) {
        User user = userService.findBySessionToken(token)
                .orElseThrow(() -> new UserNotFoundException("User not found or token expired"));

        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        if (!account.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized");
        }

        account.setDescription(request.getDescription());
        account.setType(request.getType());
        account.setBalance(request.getBalance());

        accountRepository.save(account);
    }

    public void deleteAccount(Long id, String token) {
        User user = userService.findBySessionToken(token)
                .orElseThrow(() -> new UserNotFoundException("User not found or token expired"));

        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        if (!account.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized");
        }

        accountRepository.delete(account);
    }
}



