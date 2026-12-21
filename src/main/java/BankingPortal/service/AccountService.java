
package BankingPortal.service;

import BankingPortal.dto.AccountRequest;
import BankingPortal.dto.AccountResponse;

import java.util.List;
import BankingPortal.dto.DepositRequest;

public interface AccountService {

    AccountResponse createAccount(
            AccountRequest request,
            String email
    );

    List<AccountResponse> getMyAccounts(String email);

    AccountResponse getAccountByNumber(String accountNumber, String email);

    void closeAccount(String accountNumber, String email);

    AccountResponse depositMoney(
            String accountNumber,
            DepositRequest request,
            String email
    );
}
