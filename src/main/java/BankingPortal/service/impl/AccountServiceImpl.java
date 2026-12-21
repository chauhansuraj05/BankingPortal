
package BankingPortal.service.impl;

import BankingPortal.dto.AccountRequest;
import BankingPortal.dto.AccountResponse;
import BankingPortal.entity.Account;
import BankingPortal.entity.User;
import BankingPortal.enums.AccountStatus;
import BankingPortal.exception.ResourceNotFoundException;
import BankingPortal.repository.AccountRepository;
import BankingPortal.repository.UserRepository;
import BankingPortal.service.AccountService;
import BankingPortal.util.AccountNumberGenerator;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

import BankingPortal.exception.BadRequestException;

import BankingPortal.dto.DepositRequest;
import BankingPortal.enums.TransactionType;
import BankingPortal.entity.BankTransaction;
import BankingPortal.repository.BankTransactionRepository;

@AllArgsConstructor
@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;
    private final AccountNumberGenerator accountNumberGenerator;
    private final BankTransactionRepository bankTransactionRepository;



    @Override
    @Transactional
    public AccountResponse createAccount(
            AccountRequest request,
            String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        String accountNumber;

        do {
            accountNumber =
                    accountNumberGenerator.generateAccountNumber();
        } while (accountRepository.existsByAccountNumber(accountNumber));

        Account account = new Account();

        account.setAccountNumber(accountNumber);
        account.setAccountType(request.getAccountType());
        account.setBalance(BigDecimal.ZERO);
        account.setStatus(AccountStatus.ACTIVE);
        account.setUser(user);

        Account savedAccount = accountRepository.save(account);

        return new AccountResponse(
                savedAccount.getId(),
                savedAccount.getAccountNumber(),
                savedAccount.getAccountType(),
                savedAccount.getBalance(),
                savedAccount.getStatus(),
                savedAccount.getCreatedAt()
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<AccountResponse> getMyAccounts(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        List<Account> accounts = accountRepository.findByUser(user);

        return accounts.stream()
                .map(account -> new AccountResponse(
                        account.getId(),
                        account.getAccountNumber(),
                        account.getAccountType(),
                        account.getBalance(),
                        account.getStatus(),
                        account.getCreatedAt()
                ))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public AccountResponse getAccountByNumber(
            String accountNumber,
            String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        Account account = accountRepository
                .findByAccountNumberAndUser(accountNumber, user)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Account not found"));

        return new AccountResponse(
                account.getId(),
                account.getAccountNumber(),
                account.getAccountType(),
                account.getBalance(),
                account.getStatus(),
                account.getCreatedAt()
        );
    }

    @Override
    @Transactional
    public void closeAccount(String accountNumber, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        Account account = accountRepository
                .findByAccountNumberAndUser(accountNumber, user)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Account not found"));

        if (account.getStatus() != AccountStatus.ACTIVE) {
            throw new BadRequestException(
                    "Only active accounts can be closed"
            );
        }

        if (account.getBalance().compareTo(BigDecimal.ZERO) != 0) {
            throw new BadRequestException(
                    "Account cannot be closed because balance is not zero"
            );
        }

        account.setStatus(AccountStatus.CLOSED);

        accountRepository.save(account);
    }


    @Override
    @Transactional
    public AccountResponse depositMoney(
            String accountNumber,
            DepositRequest request,
            String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        Account account = accountRepository
                .findByAccountNumberAndUserForUpdate(accountNumber, user)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Account not found"));

        if (account.getStatus() != AccountStatus.ACTIVE) {
            throw new BadRequestException(
                    "Deposits are allowed only for active accounts"
            );
        }

        BigDecimal amount = request.getAmount();

        // Update the account balance.
        BigDecimal updatedBalance = account.getBalance().add(amount);
        account.setBalance(updatedBalance);

        // Create a transaction record.
        BankTransaction transaction = new BankTransaction();

        transaction.setAccount(account);
        transaction.setTransactionType(TransactionType.DEPOSIT);
        transaction.setAmount(amount);
        transaction.setBalanceAfter(updatedBalance);
        transaction.setDescription("Money deposited");

        // Save the transaction record.
        bankTransactionRepository.save(transaction);

        return new AccountResponse(
                account.getId(),
                account.getAccountNumber(),
                account.getAccountType(),
                account.getBalance(),
                account.getStatus(),
                account.getCreatedAt()
        );
    }

}
