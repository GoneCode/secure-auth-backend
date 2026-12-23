package com.secure_auth.secure_auth_backend.service;

import com.secure_auth.secure_auth_backend.dto.LoginRequest;
import com.secure_auth.secure_auth_backend.dto.RegisterRequest;
import com.secure_auth.secure_auth_backend.entity.User;
import com.secure_auth.secure_auth_backend.exception.InvalidCredentialsException;
import com.secure_auth.secure_auth_backend.exception.PasswordMismatchException;
import com.secure_auth.secure_auth_backend.exception.UserAlreadyExistsException;
import com.secure_auth.secure_auth_backend.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,PasswordEncoder passwordEncoder){
        this.userRepository=userRepository;
        this.passwordEncoder=passwordEncoder;
    }

    public User registerUser(RegisterRequest request){

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException("Email already registered");
        }

        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new PasswordMismatchException("Passwords do not match");
        }

        //create User entity
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());

        //hash the password
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        //save
        return userRepository.save(user);
    }

    public User loginUser(LoginRequest request){

        //find user by email
        User user = userRepository.findByEmail(request.getEmail()).orElseThrow(()-> new InvalidCredentialsException("Invalid email or password"));

        //verify the password
        boolean passwordMatches = passwordEncoder.matches(request.getPassword(),user.getPassword());

        if(!passwordMatches){
            throw new InvalidCredentialsException("Invalid email or password");
        }

        return user;

    }

    public Optional<User> findUserByEmail(String email){
        return userRepository.findByEmail(email);
    }

    public boolean emailExists(String email){
        return userRepository.existsByEmail(email);
    }

}
