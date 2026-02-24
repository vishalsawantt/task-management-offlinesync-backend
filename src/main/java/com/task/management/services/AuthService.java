package com.task.management.services;

import com.task.management.dto.LoginRequest;
import com.task.management.dto.RegisterRequest;

public interface AuthService {
    String login(LoginRequest request);
    
    String register(RegisterRequest request);
}
