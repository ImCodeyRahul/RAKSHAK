package com.rescue.rescue.service;

import com.rescue.rescue.dto.LoginRequest;
import com.rescue.rescue.model.User;
import com.rescue.rescue.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    public AuthService(UserRepository userRepository) { this.userRepository = userRepository; }


    @Transactional
    public User loginOrRegister(LoginRequest req) {
        Optional<User> existing = userRepository.findByMobileAndRole(req.getMobile(), req.getRole());
        if (existing.isPresent()) {
            // optionally update name if changed
            User u = existing.get();
            if (!u.getName().equals(req.getName())) {
                u.setName(req.getName());
                userRepository.save(u);
            }
            return u;
        }
        User newUser = new User(req.getRole(), req.getName(), req.getMobile());
        return userRepository.save(newUser);
    }

    public Optional<User> findById(String id) {
        return userRepository.findById(id);
    }
}