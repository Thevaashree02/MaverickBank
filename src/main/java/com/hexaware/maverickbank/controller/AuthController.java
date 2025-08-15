package com.hexaware.maverickbank.controller;

import com.hexaware.maverickbank.entities.Role;
import com.hexaware.maverickbank.entities.UserAccount;
import com.hexaware.maverickbank.repository.UserAccountRepository;
import com.hexaware.maverickbank.security.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final UserAccountRepository userRepo;

    public AuthController(AuthenticationManager authenticationManager, PasswordEncoder passwordEncoder, JwtService jwtService, UserAccountRepository userRepo) {
        this.authenticationManager = authenticationManager;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.userRepo = userRepo;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
        if (userRepo.existsByUsername(request.username())) {
            return ResponseEntity.badRequest().body(Map.of("message", "username already exists"));
        }
        UserAccount user = UserAccount.builder()
                .username(request.username())
                .passwordHash(passwordEncoder.encode(request.password()))
                .role(request.role())
                .build();
        userRepo.save(user);
        String token = jwtService.generateToken(user.getUsername(), Map.of("role", user.getRole().name()));
        return ResponseEntity.ok(Map.of("token", token));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password())
        );
        // Reload from repository to get role reliably
        Role role = userRepo.findByUsername(request.username()).map(UserAccount::getRole).orElse(Role.CUSTOMER);
        String token = jwtService.generateToken(request.username(), Map.of("role", role.name()));
        return ResponseEntity.ok(Map.of("token", token));
    }

    public record RegisterRequest(String username, String password, Role role) {}
    public record LoginRequest(String username, String password) {}
}


