
package BankingPortal.service;

import BankingPortal.dto.RegisterRequest;
import BankingPortal.dto.UserResponse;

public interface UserService {

    UserResponse registerUser(RegisterRequest request);
}
