package com.veera.library.controller;

import com.veera.library.dto.UserDTO;
import com.veera.library.model.Role;
import com.veera.library.model.User;
import com.veera.library.security.JwtUtil;
import com.veera.library.service.UserService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService service;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwt;

    // 🔐 REGISTER
    @PostMapping("/register")
    public String register(@Valid @RequestBody UserDTO dto) {

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        if (dto.getRole() != null) {
            user.setRole(Role.ADMIN);
        } else {
            user.setRole(Role.USER);
        }

        service.save(user);

        return "User Registered Successfully";
    }

    // 🔐 LOGIN
    @PostMapping("/login")
    public String login(@RequestBody UserDTO dto) {

        User dbUser = service.findByUsername(dto.getUsername());

        if (dbUser == null ||
            !passwordEncoder.matches(dto.getPassword(), dbUser.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return jwt.generateToken(
                dbUser.getUsername(),
                dbUser.getRole().name()
        );
    }
}