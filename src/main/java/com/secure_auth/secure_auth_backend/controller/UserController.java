package com.secure_auth.secure_auth_backend.controller;

import com.secure_auth.secure_auth_backend.dto.ApiResponse;
import com.secure_auth.secure_auth_backend.dto.LoginRequest;
import com.secure_auth.secure_auth_backend.dto.LoginResponse;
import com.secure_auth.secure_auth_backend.dto.RegisterRequest;
import com.secure_auth.secure_auth_backend.entity.User;
import com.secure_auth.secure_auth_backend.security.JwtService;
import com.secure_auth.secure_auth_backend.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private final JwtService jwtService;

    public UserController(UserService userService,JwtService jwtService){
        this.userService=userService;
        this.jwtService=jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> registerUser(@Valid @RequestBody RegisterRequest request){
        User user = userService.registerUser(request);
        ApiResponse response = new ApiResponse("User registered successfully",user.getEmail());

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }


    @PostMapping("/login")
    public ResponseEntity<LoginResponse> LoginRequest(@Valid @RequestBody LoginRequest request){
        // 1. Verify user credentials
        User user = userService.loginUser(request);

        // 2. Generate JWT
        String token = jwtService.generateToken(user.getEmail());

        // 3.Create Response
        LoginResponse response = new LoginResponse("Login successful",user.getEmail(),token);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/profile")
    public ResponseEntity<ApiResponse> getUserProfile(Authentication authentication){
        String email = authentication.getName();
        User user = userService.findUserByEmail(email).orElseThrow(()->new UsernameNotFoundException("User not found"));
        ApiResponse response = new ApiResponse("User profile retrieved successfully",user.getEmail());
        return ResponseEntity.ok(response);
    }
}
