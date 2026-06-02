package com.example.ss16_bai5.service;

import lombok.RequiredArgsConstructor;
import com.example.ss16_bai5.dto.RegisterRequest;
import com.example.ss16_bai5.entity.User;
import com.example.ss16_bai5.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void register(RegisterRequest dto) {

        if (userRepository.existsByUsername(
                dto.getUsername()))
        {
            throw new IllegalArgumentException("Username đã tồn tại!");
        }

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setFullName(dto.getFullName());
        user.setRole("USER");
        user.setEnabled(true);

        user.setPassword(passwordEncoder.encode(dto.getPassword())
        );

        userRepository.save(user);
    }
}