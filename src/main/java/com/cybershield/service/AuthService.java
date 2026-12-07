package com.cybershield.service;

import com.cybershield.model.AppUser;
import com.cybershield.repository.AppUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final AppUserRepository users;
    private final PasswordEncoder encoder;
    public AuthService(AppUserRepository users, PasswordEncoder encoder) {
        this.users=users; this.encoder=encoder;
    }
    public AppUser authenticate(String email, String password) {
        return users.findByEmail(email.trim().toLowerCase())
                .filter(u -> encoder.matches(password, u.getPassword())).orElse(null);
    }
    public String register(String name, String email, String password) {
        email=email.trim().toLowerCase();
        if (users.existsByEmail(email)) return "An account with this email already exists.";
        if (password == null || password.length() < 8) return "Password must contain at least 8 characters.";
        users.save(new AppUser(email, encoder.encode(password), name.trim(), "USER"));
        return null;
    }
}
