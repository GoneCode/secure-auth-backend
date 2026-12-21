package com.secure_auth.secure_auth_backend.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "enter valid email address")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min =8,message = "password must contain atleast 8 characters")
    private String password;

    @NotBlank(message = "confirm password is required")
    private String confirmPassword;
}
