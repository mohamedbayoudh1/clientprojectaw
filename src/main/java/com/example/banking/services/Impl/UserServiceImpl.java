package com.example.banking.services.Impl;


import com.example.banking.DTO.LoginRequest;
import com.example.banking.DTO.LoginResponse;
import com.example.banking.entities.Roleentitie;
import com.example.banking.entities.User;
import com.example.banking.enums.Role;
import com.example.banking.enums.UserStatus;
import com.example.banking.repository.RoleRepository;
import com.example.banking.repository.UserRepository;
import com.example.banking.service.EmailService;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;
    private final RoleRepository roleRepository;

    @Value("${jwt.secretKey}")
    private String secretKey;

    @Autowired
    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder,
                           EmailService emailService, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
        this.roleRepository = roleRepository;
    }




    @Transactional
    public User updateUserRole(Long userId, Long roleId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User with ID " + userId + " not found."));

        Roleentitie role = roleRepository.findById(roleId)
                .orElseThrow(() -> new IllegalArgumentException("Role with ID " + roleId + " not found."));

        user.setRole(role);
        return userRepository.save(user);
    }
    public List<User> getUsersByRole(String roleName) {
        // Fetch users with the specified role
        List<User> users = roleRepository.findByName(roleName);
        if (users.isEmpty()) {
            throw new IllegalArgumentException("No users found with role: " + roleName);
        }
        return users;
    }


    @Transactional
    public User createUser(User user) {
        // Check if email or mobile already exists
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new IllegalArgumentException("Email already exists.");
        }
        if (userRepository.existsByMobile(user.getMobile())) {
            throw new IllegalArgumentException("Mobile number already exists.");
        }
        user.setStatus(UserStatus.ACTIVE);

        // Generate a random password
        String plainPassword = generateRandomPassword();
        user.setPassword(passwordEncoder.encode(plainPassword));

        // Save the user to the database
        userRepository.save(user);

        // Send email with the password
        emailService.sendEmail(user.getEmail(), "Your Account Details",
                "Welcome, " + user.getFirstName() + " " + user.getLastName() + "!\n\n" +
                        "Your account has been created. Below are your login details:\n" +
                        "Email: " + user.getEmail() + "\n" +
                        "Password: " + plainPassword + "\n\n" +
                        "Please change your password after your first login for security reasons.");

        return user;
    }

    public User updateUser(Long id, User updatedUser) {
        Optional<User> userOpt = userRepository.findById(id);
        if (userOpt.isEmpty()) {
            throw new IllegalArgumentException("User not found.");
        }

        User existingUser = userOpt.get();

        // Update fields
        existingUser.setFirstName(updatedUser.getFirstName());
        existingUser.setLastName(updatedUser.getLastName());
        existingUser.setEmail(updatedUser.getEmail());
        existingUser.setMobile(updatedUser.getMobile());
        existingUser.setCountry(updatedUser.getCountry());
        existingUser.setCity(updatedUser.getCity());
        existingUser.setState(updatedUser.getState());
        existingUser.setAddress(updatedUser.getAddress());
        existingUser.setDateOfBirth(updatedUser.getDateOfBirth());
        existingUser.setRoles(updatedUser.getRoles());

        // Update status if provided
        if (updatedUser.getStatus() != null) {
            validateStatus(updatedUser.getStatus());
            existingUser.setStatus(updatedUser.getStatus());
        }

        // Update password if requested
        if (updatedUser.getPassword() != null) {
            String plainPassword = generateRandomPassword();
            existingUser.setPassword(passwordEncoder.encode(plainPassword));

            // Send the new password via email
            emailService.sendEmail(existingUser.getEmail(), "Your Password Has Been Updated",
                    "Hello, " + existingUser.getFirstName() + " " + existingUser.getLastName() + "!\n\n" +
                            "Your password has been updated. Below are your new login details:\n" +
                            "Email: " + existingUser.getEmail() + "\n" +
                            "Password: " + plainPassword + "\n\n" +
                            "Please change your password after your next login for security reasons.");
        }

        // Save the updated user to the database
        return userRepository.save(existingUser);
    }

    private void validateStatus(UserStatus status) {
        if (status != UserStatus.ACTIVE && status != UserStatus.INACTIVE) {
            throw new IllegalArgumentException("Invalid status. Allowed values are ACTIVE or INACTIVE.");
        }
    }

    private String generateRandomPassword() {
        return UUID.randomUUID().toString().substring(0, 8); // Simple random password generator
    }

    public List<User> getAllUsers() {
        return userRepository.findAll(); // Fetch all users from the repository
    }

    public User updateUserStatus(Long id, UserStatus status) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found."));
        user.setStatus(status);
        return userRepository.save(user);
    }
    public boolean isEmailAvailable(String email) {
        return !userRepository.existsByEmail(email);  // Returns true if email is not found (available)
    }

    // Method to validate mobile (check if mobile already exists in the database)
    public boolean isMobileAvailable(String mobile) {
        return !userRepository.existsByMobile(mobile);  // Returns true if mobile is not found (available)
    }
    public User findUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found."));
    }

    public User findUserByMobile(String mobile) {
        return userRepository.findByMobile(mobile)
                .orElseThrow(() -> new IllegalArgumentException("User not found."));
    }


    public User findUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found."));
    }

    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new IllegalArgumentException("User not found.");
        }
        userRepository.deleteById(id);
    }

    public LoginResponse loginUser(LoginRequest loginRequest) {
        System.out.println("Starting login process for email: " + loginRequest.getEmail());

        // Step 1: Find user by email
        User user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> {
                    System.out.println("User not found with email: " + loginRequest.getEmail());
                    return new RuntimeException("Invalid email or password");
                });
        System.out.println("User found: " + user.getEmail());
        System.out.println("Password provided in login request: " + loginRequest.getPassword());
        System.out.println("Stored hashed password for user: " + user.getPassword());
        // Step 2: Check password
        if (!passwordEncoder.matches(loginRequest.getPassword().trim(), user.getPassword().trim())) {
            System.out.println("Password mismatch for email: " + loginRequest.getEmail());
            throw new RuntimeException("Invalid email or password");
        }
        System.out.println("Password verified for email: " + loginRequest.getEmail());

        // Step 3: Check email verification
        if (!user.isEmailVerified()) {
            System.out.println("Email not verified for user: " + loginRequest.getEmail());
            throw new RuntimeException("Email not verified");
        }
        System.out.println("Email verified for user: " + loginRequest.getEmail());

        // Step 4: Check user status
        if (user.getStatus() != UserStatus.ACTIVE) {
            System.out.println("User status is not ACTIVE for email: " + loginRequest.getEmail());
            throw new RuntimeException("User is not active");
        }
        System.out.println("User status is ACTIVE for email: " + loginRequest.getEmail());

        // Step 5: Generate JWT token
        String token = generateJwtToken(user);
        System.out.println("JWT token generated for user: " + loginRequest.getEmail());

        // Step 6: Determine role type
        Set<Roleentitie> roles = user.getRoles();
        boolean isAdmin = roles.stream()
                .anyMatch(role -> {
                    boolean isAdminRole = role.getName().equalsIgnoreCase("ADMIN")
                            || role.getName().equalsIgnoreCase("DIRECTEUR")
                            || role.getName().equalsIgnoreCase("STAFF");
                    if (isAdminRole) {
                        System.out.println("Admin role detected for user: " + loginRequest.getEmail());
                    }
                    return isAdminRole;
                });

        // Step 7: Return the LoginResponse
        System.out.println("Login process successful for email: " + loginRequest.getEmail());
        return new LoginResponse(
                token,
                isAdmin ? "ADMIN" : "CLIENT",
                isAdmin ? "admindash" : "admindash",
                user.getId(), // Correctly passing the Long type id
                user.getFirstName(),
                user.getLastName()
        );
    }




    private String generateJwtToken(User user) {
        // Use the secret key injected from application.properties
        return Jwts.builder()
                .setSubject(user.getEmail())
                .claim("role", user.getRoles().stream().map(Roleentitie::getName).collect(Collectors.toList()))
                .claim("userId", user.getId())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 86400000)) // 1-day expiration
                .signWith(SignatureAlgorithm.HS512, secretKey) // Using the secretKey from the properties file
                .compact();
    }
}