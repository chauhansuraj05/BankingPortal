package BankingPortal.repository;

import BankingPortal.entity.Account;
import BankingPortal.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AccountRepository extends JpaRepository<Account, Long> {

    Optional<Account> findByAccountNumber(String accountNumber);

    List<Account> findByUser(User user);

    boolean existsByAccountNumber(String accountNumber);

    Optional<Account> findByAccountNumberAndUser(
            String accountNumber,
            User user
    );

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
       SELECT a FROM Account a
       WHERE a.accountNumber = :accountNumber
       AND a.user = :user
       """)
    Optional<Account> findByAccountNumberAndUserForUpdate(
            @Param("accountNumber") String accountNumber,
            @Param("user") User user
    );
}
