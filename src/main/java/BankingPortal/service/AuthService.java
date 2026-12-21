
package BankingPortal.service;

import BankingPortal.dto.AuthResponse;
import BankingPortal.dto.LoginRequest;

public interface AuthService {

    AuthResponse login(LoginRequest request);
}
