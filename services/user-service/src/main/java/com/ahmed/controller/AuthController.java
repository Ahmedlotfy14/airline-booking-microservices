package com.ahmed.controller;

import com.ahmed.payload.dto.UserDTO;
import com.ahmed.payload.request.LoginRequest;
import com.ahmed.payload.response.AuthResponse;
import com.ahmed.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(@Valid @RequestBody UserDTO userDTO) throws Exception {
        AuthResponse auth = authService.signup(userDTO);
        return ResponseEntity.ok(auth);

    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest req) throws Exception {
        AuthResponse auth = authService.login(req.getEmail(),req.getPassword());
        return ResponseEntity.ok(auth);

    }

}
