package org.budget.budgetbackend.service;

import org.budget.budgetbackend.model.User;
import org.budget.budgetbackend.repository.UserRepository;
import org.budget.budgetbackend.exception.UserNotFoundException;
import org.budget.budgetbackend.exception.InvalidCredentialsException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.RequestHeader;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashedBytes = md.digest(password.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashedBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public User registerUser(String email, String password, String fullName, String phoneNumber) {
        String hashedPassword = hashPassword(password);
        User user = new User();
        user.setEmail(email);
        user.setPassword(hashedPassword);
        user.setFullName(fullName);
        user.setPhoneNumber(phoneNumber);
        return userRepository.save(user);
    }

    public Optional<User> loginUser(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found with email: " + email));

        if (!user.getPassword().equals(hashPassword(password))) {
            throw new InvalidCredentialsException("Invalid credentials");
        }

        String sessionToken = UUID.randomUUID().toString();
        user.setSessionToken(sessionToken);
        user.setTokenExpiry(LocalDateTime.now().plusHours(8)); // Token expires in 8 hours
        userRepository.save(user);

        return Optional.of(user);
    }

    public Optional<User> findBySessionToken(String sessionToken) {
        return userRepository.findBySessionToken(sessionToken)
        .filter(user -> user.getTokenExpiry().isAfter(LocalDateTime.now()));
    }

    public User updateUser(User existingUser, User updatedUser) {
        existingUser.setEmail(updatedUser.getEmail());
        existingUser.setFullName(updatedUser.getFullName());
        existingUser.setPhoneNumber(updatedUser.getPhoneNumber());

        if (updatedUser.getPassword() != null && !updatedUser.getPassword().isEmpty()) {
            existingUser.setPassword(hashPassword(updatedUser.getPassword()));
        }

        return userRepository.save(existingUser);
    }

    public void logoutUser(String sessionToken) {
        User user = userRepository.findBySessionToken(sessionToken)
                .orElseThrow(() -> new UserNotFoundException("User not found with session token: " + sessionToken));
        user.setSessionToken(null);
        user.setTokenExpiry(null);
        userRepository.save(user);
    }
}

