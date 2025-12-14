package com.elearning.User_Service;

import com.elearning.User_Service.Entity.DTO.AuthResponse;
import com.elearning.User_Service.Entity.DTO.LoginRequest;
import com.elearning.User_Service.Entity.DTO.RegisterRequest;
import com.elearning.User_Service.Entity.Role;
import com.elearning.User_Service.Entity.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repo;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    private final JwtUtil jwt;

    public UserService(UserRepository repo, JwtUtil jwt){
        this.repo = repo;
        this.jwt = jwt;
    }

    public AuthResponse register(RegisterRequest req){

        if(repo.existsByEmail(req.getEmail()))
            throw new RuntimeException("Email already used");

        User u = new User();
        u.setUsername(req.getUsername());
        u.setEmail(req.getEmail());
        u.setPassword(encoder.encode(req.getPassword()));
        u.setRole(req.getRole());

        u = repo.save(u);

        String token = jwt.generate(u.getEmail(), u.getRole());

        AuthResponse r = new AuthResponse();
        r.setToken(token);
        r.setId(u.getId());
        r.setUsername(u.getUsername());
        r.setEmail(u.getEmail());
        r.setRole(Role.valueOf(u.getRole()));

        return r;
    }


    public AuthResponse login(LoginRequest req){

        User u = repo.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if(!encoder.matches(req.getPassword(), u.getPassword()))
            throw new RuntimeException("Wrong password");

        String token = jwt.generate(u.getEmail(), u.getRole());

        AuthResponse r = new AuthResponse();
        r.setToken(token);
        r.setId(u.getId());
        r.setUsername(u.getUsername());
        r.setEmail(u.getEmail());
        r.setRole(Role.valueOf(u.getRole()));

        return r;
    }
}
