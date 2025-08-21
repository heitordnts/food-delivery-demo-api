package com.toptal.fooddeli.auth.service;

import com.toptal.fooddeli.auth.entity.User;
import com.toptal.fooddeli.auth.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    private static final String BUILT_IN_ADMIN_EMAIL = "admin@fooddeli.com";

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User findById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("User not found"));
    }

    @Transactional
    public User setBlocked(Long id, boolean blocked) {
        User user = findById(id);
        if (BUILT_IN_ADMIN_EMAIL.equals(user.getEmail())) {
            throw new IllegalStateException("Built-in admin cannot be blocked");
        }
        user.setBlocked(blocked);
        return userRepository.save(user);
    }

    @Transactional
    public void changePassword(Long userId, String newPassword) {
        User user = findById(userId);

        user.setPasswordHash(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }

    @Transactional
    public void deleteUser(Long id) {
        User user = findById(id);
        if (BUILT_IN_ADMIN_EMAIL.equals(user.getEmail())) {
            throw new IllegalStateException("Built-in admin cannot be deleted");
        }
        userRepository.delete(user);
    }
}
