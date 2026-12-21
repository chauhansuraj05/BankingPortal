
package BankingPortal.controller;

import BankingPortal.dto.RegisterRequest;
import BankingPortal.dto.UserResponse;
import BankingPortal.dto.LoginRequest;
import BankingPortal.dto.AuthResponse;

import BankingPortal.service.UserService;
import BankingPortal.service.AuthService;

import jakarta.validation.Valid;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final AuthService authService;

//    public AuthController(
//            UserService userService,
//            AuthService authService) {
//
//        this.userService = userService;
//        this.authService = authService;
//    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        UserResponse response = userService.registerUser(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody LoginRequest request) {

        AuthResponse response = authService.login(request);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/profile")
    public ResponseEntity<String> getProfile(Authentication authentication) {
        return ResponseEntity.ok(
                "Welcome, " + authentication.getName()
        );
    }

    @GetMapping("/customer-test")
    public ResponseEntity<String> customerTest() {
        return ResponseEntity.ok("Customer access granted");
    }
}
