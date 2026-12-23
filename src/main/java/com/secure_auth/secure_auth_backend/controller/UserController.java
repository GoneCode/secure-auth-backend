package com.secure_auth.secure_auth_backend.controller;

import com.secure_auth.secure_auth_backend.dto.ApiResponse;
import com.secure_auth.secure_auth_backend.dto.LoginRequest;
import com.secure_auth.secure_auth_backend.dto.RegisterRequest;
import com.secure_auth.secure_auth_backend.entity.User;
import com.secure_auth.secure_auth_backend.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService=userService;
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
    public ResponseEntity<ApiResponse> LoginRequest(@Valid @RequestBody LoginRequest request){
        User user = userService.loginUser(request);
        ApiResponse response = new ApiResponse("Login successful",user.getEmail());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
