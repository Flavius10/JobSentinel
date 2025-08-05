package com.example.JobSentinel.auth;

import com.example.JobSentinel.user.User;
import com.example.JobSentinel.user.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor

//mapping this page with /auth url ending
@RequestMapping("/auth")
public class AuthController {

    //here have a DI from a field
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    //make here a post-method
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {

        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Username is already taken");
        }

        //if the app runs till here, it means the user from the request introduce by the user doesn't exist
        User user = new User();
        user.setUsername(request.getUsername());
        //we're going to encode the password to be into the BCryptoPasswordEncoder format
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        userRepository.save(user);

        return ResponseEntity.ok("User registered successfully");
    }

}
