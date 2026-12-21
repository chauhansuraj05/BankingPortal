
package BankingPortal.repository;

import BankingPortal.entity.Account;
import BankingPortal.entity.BankTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BankTransactionRepository
        extends JpaRepository<BankTransaction, Long> {

    List<BankTransaction> findByAccountOrderByCreatedAtDesc(
            Account account
    );
}
