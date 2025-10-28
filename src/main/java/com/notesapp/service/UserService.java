package com.notesapp.service;

import com.notesapp.model.User;
import com.notesapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class UserService {
    
    private final UserRepository userRepository;
    
    /**
     * Create a new user
     * @param user User object
     * @return Created user
     */
    public User createUser(User user) {
        log.info("Creating new user with email: {}", user.getEmail());
        
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already exists: " + user.getEmail());
        }
        
        User savedUser = userRepository.save(user);
        log.info("User created successfully with ID: {}", savedUser.getUserId());
        return savedUser;
    }
    
    /**
     * Get all users
     * @return List of all users
     */
    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        log.info("Fetching all users");
        return userRepository.findAll();
    }
    
    /**
     * Get user by ID
     * @param userId User ID
     * @return User object
     */
    @Transactional(readOnly = true)
    public User getUserById(Long userId) {
        log.info("Fetching user with ID: {}", userId);
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));
    }
    
    /**
     * Get user by email
     * @param email User email
     * @return Optional containing user if found
     */
    @Transactional(readOnly = true)
    public Optional<User> getUserByEmail(String email) {
        log.info("Fetching user with email: {}", email);
        return userRepository.findByEmail(email);
    }
    
    /**
     * Update user
     * @param userId User ID
     * @param userDetails Updated user details
     * @return Updated user
     */
    public User updateUser(Long userId, User userDetails) {
        log.info("Updating user with ID: {}", userId);
        
        User user = getUserById(userId);
        
        if (!user.getEmail().equals(userDetails.getEmail()) && 
            userRepository.existsByEmail(userDetails.getEmail())) {
            throw new RuntimeException("Email already exists: " + userDetails.getEmail());
        }
        
        user.setName(userDetails.getName());
        user.setEmail(userDetails.getEmail());
        user.setContact(userDetails.getContact());
        
        User updatedUser = userRepository.save(user);
        log.info("User updated successfully with ID: {}", updatedUser.getUserId());
        return updatedUser;
    }
    
    /**
     * Delete user
     * @param userId User ID
     */
    public void deleteUser(Long userId) {
        log.info("Deleting user with ID: {}", userId);
        
        User user = getUserById(userId);
        userRepository.delete(user);
        
        log.info("User deleted successfully with ID: {}", userId);
    }
    
    /**
     * Check if email exists
     * @param email Email to check
     * @return true if email exists
     */
    @Transactional(readOnly = true)
    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }
}

