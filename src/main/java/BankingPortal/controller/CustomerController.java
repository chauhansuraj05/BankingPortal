package BankingPortal.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    @GetMapping("/test")
    public ResponseEntity<String> customerTest() {

        return ResponseEntity.ok("Customer access granted");
    }
}