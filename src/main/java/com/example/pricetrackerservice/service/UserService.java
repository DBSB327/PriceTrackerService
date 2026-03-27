package com.example.pricetrackerservice.service;

import com.example.pricetrackerservice.exception.UserNotFoundException;
import com.example.pricetrackerservice.model.User;
import com.example.pricetrackerservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public User getCurrentUser() {
        return userRepository.findById(getCurrentUserId())
                .orElseThrow(() -> new UserNotFoundException(getCurrentUserId()));
    }

    public Long getCurrentUserId(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if(authentication == null || !authentication.isAuthenticated()){
            throw new IllegalStateException("Authentication required");
        }

        if(authentication.getPrincipal() instanceof User user){
            return user.getId();
        }

        throw new IllegalStateException("Unexpected principal type");

    }
}
