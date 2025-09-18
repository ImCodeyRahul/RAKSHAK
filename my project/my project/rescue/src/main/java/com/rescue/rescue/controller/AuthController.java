package com.rescue.rescue.controller;

import com.rescue.rescue.dto.LoginRequest;
import com.rescue.rescue.dto.UserResponse;
import com.rescue.rescue.model.User;
import com.rescue.rescue.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final AuthService authService;
    public AuthController(AuthService authService) { this.authService = authService; }

    @PostMapping("/login")
    public ResponseEntity<UserResponse> login(@Valid @RequestBody LoginRequest req) {
        User user = authService.loginOrRegister(req);
        UserResponse resp = new UserResponse(user.getId(), user.getRole(), user.getName(), user.getMobile());
        return ResponseEntity.ok(resp);
    }

    // optional: get user by id
    @GetMapping("/user/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable String id) {
        return authService.findById(id)
                .map(u -> ResponseEntity.ok(new UserResponse(u.getId(), u.getRole(), u.getName(), u.getMobile())))
                .orElse(ResponseEntity.notFound().build());
    }
}