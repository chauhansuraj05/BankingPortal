package BankingPortal.util;

import java.security.SecureRandom;

public class AccountNumberGenerator {

    private static final SecureRandom RANDOM = new SecureRandom();

    public String generateAccountNumber() {
        long number = RANDOM.nextLong(1_000_000_000_000L);
        return String.format("%012d", number);
    }
}