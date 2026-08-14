package com.ecommerce.ecommerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ecommerce.ecommerce.entity.User;
import com.ecommerce.ecommerce.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {

        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("USER");
        }

        return userService.saveUser(user);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "User deleted successfully";
    }

    // Generate OTP
    @PostMapping("/generate-otp")
    public User generateOtp(@RequestParam String email) {
        return userService.generateOtp(email);
    }

    // Verify OTP
    @PostMapping("/verify-otp")
    public String verifyOtp(
            @RequestParam String email,
            @RequestParam String otp) {

        boolean verified = userService.verifyOtp(email, otp);

        if (verified) {
            return "OTP verified successfully";
        }

        return "Invalid or expired OTP";
    }

    // Reset Password
    @PostMapping("/reset-password")
    public String resetPassword(
            @RequestParam String email,
            @RequestParam String otp,
            @RequestParam String newPassword) {

        boolean reset = userService.resetPassword(
                email,
                otp,
                newPassword
        );

        if (reset) {
            return "Password reset successfully";
        }

        return "Invalid or expired OTP";
    }
}