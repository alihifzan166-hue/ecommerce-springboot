package com.ecommerce.ecommerce.service;

import com.ecommerce.ecommerce.entity.User;
import java.util.List;

public interface UserService {

    User saveUser(User user);

    List<User> getAllUsers();

    User getUserById(Long id);

    void deleteUser(Long id);

    // OTP methods
    User generateOtp(String email);

    boolean verifyOtp(String email, String otp);

    // Reset password
    boolean resetPassword(String email, String otp, String newPassword);
}