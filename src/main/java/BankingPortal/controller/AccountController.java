
package BankingPortal.controller;

import BankingPortal.dto.AccountRequest;
import BankingPortal.dto.AccountResponse;
import BankingPortal.service.AccountService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<AccountResponse> createAccount(
            @Valid @RequestBody AccountRequest request,
            Authentication authentication) {

        AccountResponse response = accountService.createAccount(
                request,
                authentication.getName()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<AccountResponse>> getMyAccounts(
            Authentication authentication) {

        List<AccountResponse> accounts =
                accountService.getMyAccounts(authentication.getName());

        return ResponseEntity.ok(accounts);
    }

    @GetMapping("/{accountNumber}")
    public ResponseEntity<AccountResponse> getAccountByNumber(
            @PathVariable String accountNumber,
            Authentication authentication) {

        AccountResponse response = accountService.getAccountByNumber(
                accountNumber,
                authentication.getName()
        );

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{accountNumber}/close")
    public ResponseEntity<String> closeAccount(
            @PathVariable String accountNumber,
            Authentication authentication) {

        accountService.closeAccount(
                accountNumber,
                authentication.getName()
        );

        return ResponseEntity.ok("Bank account closed successfully");
    }
}
