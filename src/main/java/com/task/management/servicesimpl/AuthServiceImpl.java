package com.task.management.servicesimpl;

import org.springframework.stereotype.Service;

import com.task.management.config.JwtUtil;
import com.task.management.dto.LoginRequest;
import com.task.management.dto.RegisterRequest;
import com.task.management.entity.Users;
import com.task.management.exception.UserAlreadyExistsException;
import com.task.management.exception.UserNotFoundException;
import com.task.management.repository.UsersRepository;
import com.task.management.services.AuthService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UsersRepository userRepo;
    
    private final JwtUtil jwtUtil;

    @Override
    public String register(RegisterRequest request) {

        if (userRepo.findByUsername(request.getUsername()).isPresent()) {
            throw new UserAlreadyExistsException("Username already exists");
        }

        Users user = new Users();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());

        userRepo.save(user);

        return jwtUtil.generateToken(user.getUsername());
    }

    @Override
    public String login(LoginRequest request) {

        Users user = userRepo.findByUsername(request.getUsername())
                .orElseThrow(() -> new UserNotFoundException("Invalid username or password"));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new UserNotFoundException("Invalid username or password");
        }

        return jwtUtil.generateToken(user.getUsername());
    }
}