package com.luxora.luxora.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.luxora.luxora.config.JwtUtil; // Ensure this import exists
import com.luxora.luxora.dto.AuthResponse;
import com.luxora.luxora.entity.User;
import com.luxora.luxora.repository.UserRepository;

@Service
public class AuthService {

    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepo,
                       PasswordEncoder passwordEncoder,
                       JwtUtil jwtUtil) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public AuthResponse login(String email, String password) {
    User user = userRepo.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    if (!passwordEncoder.matches(password, user.getPassword())) {
        throw new RuntimeException("Invalid password");
    }
        String token = jwtUtil.generateToken(user.getEmail());

    String role = user.getRoles().iterator().next().getName(); 

    return new AuthResponse(token, role);
}
}