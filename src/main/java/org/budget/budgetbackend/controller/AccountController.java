package org.budget.budgetbackend.controller;

import org.budget.budgetbackend.dto.AccountRequest;
import org.budget.budgetbackend.model.Account;
import org.budget.budgetbackend.model.User;
import org.budget.budgetbackend.service.AccountService;
import org.budget.budgetbackend.service.UserService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    // CREATE
    @PostMapping("/track")
    public ResponseEntity<?> trackAccount(
            @RequestBody AccountRequest request,
            @RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader) {

        String token = authorizationHeader.replace("Bearer ", "");
        accountService.trackAccount(request, token);
        return ResponseEntity.ok("Account tracked successfully");
    }

    // READ
    @GetMapping
    public List<Account> getUserAccounts(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader) {
        String token = authorizationHeader.replace("Bearer ", "");
        return accountService.getUserAccountsByToken(token);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Account> getAccountById(
            @PathVariable Long id,
            @RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader) {

        String token = authorizationHeader.replace("Bearer ", "");

        // Only return the account if it belongs to the user tied to this token
        Optional<Account> account = accountService.getAccountByIdForUser(id, token);

        return account.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }



    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<?> updateAccount(
            @PathVariable Long id,
            @RequestBody AccountRequest request,
            @RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader) {

        String token = authorizationHeader.replace("Bearer ", "");
        accountService.updateAccount(id, request, token);
        return ResponseEntity.ok("Account updated successfully");
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAccount(
            @PathVariable Long id,
            @RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader) {

        String token = authorizationHeader.replace("Bearer ", "");
        accountService.deleteAccount(id, token);
        return ResponseEntity.ok("Account deleted successfully");
    }
}
