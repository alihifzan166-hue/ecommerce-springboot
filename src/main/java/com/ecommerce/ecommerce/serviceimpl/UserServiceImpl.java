package com.ecommerce.ecommerce.serviceimpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.ecommerce.entity.User;
import com.ecommerce.ecommerce.repository.UserRepository;
import com.ecommerce.ecommerce.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    // Generate OTP
    @Override
    public User generateOtp(String email) {

        User user = userRepository.findByEmail(email);

        if (user == null) {
            return null;
        }

        String otp = String.format("%06d",
                new Random().nextInt(1000000));

        LocalDateTime createdAt = LocalDateTime.now();
        LocalDateTime expiresAt = createdAt.plusMinutes(5);

        user.setOtp(otp);
        user.setOtpCreatedAt(createdAt);
        user.setOtpExpiresAt(expiresAt);

        return userRepository.save(user);
    }

    // Verify OTP
    @Override
    public boolean verifyOtp(String email, String otp) {

        User user = userRepository.findByEmail(email);

        if (user == null) {
            return false;
        }

        if (user.getOtp() == null ||
                !user.getOtp().equals(otp)) {
            return false;
        }

        if (user.getOtpExpiresAt() == null ||
                LocalDateTime.now().isAfter(user.getOtpExpiresAt())) {
            return false;
        }

        return true;
    }

    // Reset Password
    @Override
    public boolean resetPassword(String email, String otp, String newPassword) {

        User user = userRepository.findByEmail(email);

        if (user == null) {
            return false;
        }

        // Check OTP
        if (user.getOtp() == null ||
                !user.getOtp().equals(otp)) {
            return false;
        }

        // Check OTP expiry
        if (user.getOtpExpiresAt() == null ||
                LocalDateTime.now().isAfter(user.getOtpExpiresAt())) {
            return false;
        }

        // Update password
        user.setPassword(newPassword);

        // OTP use hone ke baad clear kar do
        user.setOtp(null);
        user.setOtpCreatedAt(null);
        user.setOtpExpiresAt(null);

        userRepository.save(user);

        return true;
    }
}