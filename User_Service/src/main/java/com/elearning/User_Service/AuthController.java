package com.elearning.User_Service;

import com.elearning.User_Service.Entity.DTO.AuthResponse;
import com.elearning.User_Service.Entity.DTO.LoginRequest;
import com.elearning.User_Service.Entity.DTO.RegisterRequest;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class AuthController {

    private final UserService service;
    private final UserEventPublisher publisher;



    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest req){
        AuthResponse response = service.register(req);
        publisher.publishUserCreated(response.getId());
        return response;
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest req){
        AuthResponse response = service.login(req);
        publisher.publishLoginSuccess(response.getId());
        return service.login(req);
    }
}

