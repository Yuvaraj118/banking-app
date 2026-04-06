package com.bankapp.service;

import com.bankapp.model.User;
import com.bankapp.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository repo;

    public AuthService(UserRepository repo) {
        this.repo = repo;
    }

    // 🔹 REGISTER
    public User register(User user) {

        if (user.getEmail() == null || user.getPassword() == null) {
            throw new RuntimeException("Email and Password are required");
        }

        if (repo.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("User already exists");
        }

        return repo.save(user);
    }

    // 🔹 LOGIN
    public User login(String email, String password) {

        User user = repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid password");
        }

        return user;
    }

    // 🔐 CHANGE PASSWORD
    public String changePassword(String userId, String oldPassword, String newPassword) {

        User user = repo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // verify old password
        if (!user.getPassword().equals(oldPassword)) {
            throw new RuntimeException("Old password is incorrect");
        }

        // update new password
        user.setPassword(newPassword);
        repo.save(user);

        return "Password updated successfully";
    }
}