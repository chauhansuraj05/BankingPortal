package BankingPortal.service;

import BankingPortal.dto.AccountRequest;
import BankingPortal.dto.AccountResponse;

public interface AccountService {

    AccountResponse createAccount(
            AccountRequest request,
            String email
    );
}