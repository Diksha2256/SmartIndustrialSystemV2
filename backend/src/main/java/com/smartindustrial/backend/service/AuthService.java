package com.smartindustrial.backend.service;

import com.smartindustrial.backend.dto.LoginRequest;
import com.smartindustrial.backend.dto.RegisterRequest;
import com.smartindustrial.backend.dto.TokenResponse;
import com.smartindustrial.backend.dto.UserResponse;
import com.smartindustrial.backend.entity.Role;
import com.smartindustrial.backend.entity.User;
import com.smartindustrial.backend.exception.DuplicateResourceException;
import com.smartindustrial.backend.repository.UserRepository;
import java.util.Locale;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository repository, PasswordEncoder passwordEncoder,
                       JwtService jwtService) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public UserResponse register(RegisterRequest request) {
        String email = request.email().toLowerCase(Locale.ROOT);
        if (repository.existsByEmail(email)) {
            throw new DuplicateResourceException("Email is already registered");
        }
        User user = repository.save(new User(request.name(), email,
                passwordEncoder.encode(request.password()), Role.OPERATOR));
        return new UserResponse(user.getId(), user.getName(), user.getEmail(), user.getRole());
    }

    public TokenResponse login(LoginRequest request) {
        User user = repository.findByEmail(request.email().toLowerCase(Locale.ROOT))
                .filter(u -> passwordEncoder.matches(request.password(), u.getPasswordHash()))
                .orElseThrow(() -> new BadCredentialsException("Invalid email or password"));
        return new TokenResponse(jwtService.createToken(user));
    }
}