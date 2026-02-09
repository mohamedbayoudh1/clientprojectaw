package com.example.banking.controllers;

import com.example.banking.DTO.LoginRequest;
import com.example.banking.entities.User;
import com.example.banking.enums.UserStatus;
import com.example.banking.services.Impl.UserServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kong.unirest.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "http://localhost:3000")

@RequestMapping("/users")
public class UserController {

    private final UserServiceImpl userServiceImpl;
    private final AuthenticationManager authenticationManager;
    @Autowired
    public UserController(UserServiceImpl userServiceImpl, AuthenticationManager authenticationManager) {
        this.userServiceImpl = userServiceImpl;
        this.authenticationManager = authenticationManager;

    }

    @GetMapping
    public List<User> getAllUsers() {
        return userServiceImpl.getAllUsers(); // Call the service method to get all users
    }
    @GetMapping("/validate-email/{email}")
    public boolean validateEmail(@PathVariable String email) {
        return !userServiceImpl.findUserByEmail(email).isPresent();  // Return true if email is not found (valid), false if it exists
    }

    @GetMapping("/validate-mobile/{mobile}")
    public boolean validateMobile(@PathVariable String mobile) {
        return !userServiceImpl.findUserByMobile(mobile).isPresent();  // Return true if mobile is not found (valid), false if it exists
    }
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userServiceImpl.createUser(user);
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {
        return userServiceImpl.updateUser(id, user);
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userServiceImpl.findUserById(id);
    }

    @GetMapping("/mobile/{mobile}")
    public User getUserByMobile(@PathVariable String mobile) {
        return userServiceImpl.findUserByMobile(mobile);
    }

    @GetMapping("/email/{email}")
    public User getUserByEmail(@PathVariable String email) {
        return userServiceImpl.findUserByEmail(email);
    }

    @PatchMapping("/{id}/status")
    public User updateUserStatus(@PathVariable Long id, @RequestParam UserStatus status) {
        return userServiceImpl.updateUserStatus(id, status);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userServiceImpl.deleteUser(id);
    }



    @GetMapping("/users/by-role/{roleName}")
    public ResponseEntity<List<User>> getUsersByRole(@PathVariable String roleName) {
        try {
            // Validate role
            if (roleName == null || roleName.trim().isEmpty()) {
                return ResponseEntity.badRequest().body(null);
            }

            // Fetch users by role
            List<User> users = userServiceImpl.getUsersByRole(roleName.toUpperCase());
            return ResponseEntity.ok(users);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    @PutMapping("/{userId}/role")
    public ResponseEntity<User> updateUserRole(
            @PathVariable Long userId,
            @RequestBody Map<String, Long> roleRequest) {
        try {
            Long roleId = roleRequest.get("roleId");
            if (roleId == null) {
                return ResponseEntity.badRequest().build(); // 400 Bad Request if roleId is missing
            }
            // Use the injected service instance to call the method
            User updatedUser = userServiceImpl.updateUserRole(userId, roleId);
            return ResponseEntity.ok(updatedUser);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null); // Role or user not found
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null); // Other errors
        }
    }


    @PostMapping("/logout")
    public String logoutUser(HttpServletRequest request, HttpServletResponse response) {
        try {
            // Invalidate the session and clear the security context
            new SecurityContextLogoutHandler().logout(request, response, SecurityContextHolder.getContext().getAuthentication());

            // Optionally, remove the authentication token or session attributes if using JWT or custom tokens

            return "Logout successful";
        } catch (Exception e) {
            return "Logout failed: " + e.getMessage();
        }
    }
}
