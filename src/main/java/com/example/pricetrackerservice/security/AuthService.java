package com.example.pricetrackerservice.security;

import com.example.pricetrackerservice.dto.SignInRequest;
import com.example.pricetrackerservice.dto.SignUpRequest;
import com.example.pricetrackerservice.dto.JwtAuthResponse;
import com.example.pricetrackerservice.model.User;
import com.example.pricetrackerservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Transactional
    public JwtAuthResponse signUp(SignUpRequest authRequest) {
        if(userRepository.findByEmail(authRequest.getEmail()).isPresent()) {
            throw new RuntimeException("Email Already Exists");
        }
        User user = new User();
        user.setEmail(authRequest.getEmail());
        user.setUsername(authRequest.getUsername());
        user.setPassword(passwordEncoder.encode(authRequest.getPassword()));
        userRepository.save(user);

        String token = jwtService.generateToken(user);
        JwtAuthResponse jwtAuthResponse = new JwtAuthResponse();
        jwtAuthResponse.setToken(token);

        return jwtAuthResponse;
    }

    public JwtAuthResponse signIn(SignInRequest signInRequest) {
       authenticationManager.authenticate(
               new UsernamePasswordAuthenticationToken(signInRequest.getEmail(), signInRequest.getPassword()));

       User user = userRepository.findByEmail(signInRequest.getEmail()).orElseThrow(() -> new RuntimeException("Email Not Found"));

       String token = jwtService.generateToken(user);
       JwtAuthResponse jwtAuthResponse = new JwtAuthResponse();
       jwtAuthResponse.setToken(token);

       return jwtAuthResponse;

    }
}
