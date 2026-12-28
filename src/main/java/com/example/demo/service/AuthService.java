package com.example.demo.service;

import com.example.demo.dto.AuthResponse;
import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuthService {
//    @Autowired
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }
    public void registerUser(RegisterRequest user) {
        String userEmail = user.getEmail();
        Optional<User> userByEmail = userRepository.findByEmail(userEmail);
        if(userByEmail.isEmpty()) {

            String password = user.getPassword();
            String hashedPassword = passwordEncoder.encode(password);
            String name = user.getName();

            User newUser = new User();
            newUser.setEmail(userEmail);
            newUser.setName(name);
            newUser.setPassword(hashedPassword);
            newUser.setRoles(List.of("USER"));


            userRepository.save(newUser);

        }
        else {
            throw new RuntimeException("Email already registered");
        }
    }
    public AuthResponse login(LoginRequest request) {

        String email = request.getEmail();
        String password = request.getPassword();

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(email, password)
                );

        String token = jwtService.generateToken(authentication.getName());

        return new AuthResponse(token, "Bearer");
    }
}
