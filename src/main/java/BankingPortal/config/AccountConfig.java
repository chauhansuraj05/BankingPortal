package BankingPortal.config;

import BankingPortal.util.AccountNumberGenerator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AccountConfig {

    @Bean
    public AccountNumberGenerator accountNumberGenerator() {
        return new AccountNumberGenerator();
    }
}