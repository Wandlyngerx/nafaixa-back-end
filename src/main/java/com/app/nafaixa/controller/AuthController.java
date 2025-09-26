package com.app.nafaixa.controller;

import com.app.nafaixa.dtos.LoginRequest;
import com.app.nafaixa.dtos.LoginResponse;
import com.app.nafaixa.dtos.UserRequest;
import com.app.nafaixa.services.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.security.auth.login.LoginException;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity createUser(@Valid @RequestBody UserRequest userRequest){
        this.authService.save(userRequest);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest) throws LoginException {
        LoginResponse loginResponse = this.authService.login(loginRequest);
        return ResponseEntity.ok().body(loginResponse);
    }

}
