package BankingPortal.repository;

import BankingPortal.entity.Account;
import BankingPortal.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {

    Optional<Account> findByAccountNumber(String accountNumber);

    List<Account> findByUser(User user);

    boolean existsByAccountNumber(String accountNumber);

    Optional<Account> findByAccountNumberAndUser(
            String accountNumber,
            User user
    );
}
