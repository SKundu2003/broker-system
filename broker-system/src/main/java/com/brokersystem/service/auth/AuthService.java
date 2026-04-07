package com.brokersystem.service.auth;

import com.brokersystem.dto.response.auth.AuthResponse;
import com.brokersystem.entity.user.User;
import com.brokersystem.repository.UserRepository;
import com.brokersystem.security.JwtUtils;
import com.brokersystem.exceptions.BusinessException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JwtUtils jwtUtils;

    public void sendOtp(String phone) {
        Optional<User> userOptional = userRepository.findByPhone(phone);
        if (userOptional.isEmpty()) {
            User newUser = User.builder()
                    .phone(phone)
                    .build();
            userRepository.save(newUser);
        }
        log.info("OTP for {}: 000000", phone);
        System.out.println("OTP for " + phone + ": 000000");
    }

    public AuthResponse verifyOtp(String phone, String otp) {
        if (!"000000".equals(otp)) {
            throw new BusinessException("Invalid OTP", HttpStatus.UNAUTHORIZED);
        }

        User user = userRepository.findByPhone(phone)
                .orElseThrow(() -> new BusinessException("User not found", HttpStatus.NOT_FOUND));

        String token = jwtUtils.generateTokenFromPhoneNumber(phone);

        return AuthResponse.builder()
                .token(token)
                .userId(user.getId())
                .name(user.getName())
                .build();
    }

    public Long getUserIdByPhone(String phone) {
        return userRepository.findByPhone(phone)
                .map(User::getId)
                .orElseThrow(() -> new BusinessException("User not found", HttpStatus.NOT_FOUND));
    }
}
