package com.elearning.Course_Service.service;


import com.elearning.Course_Service.Controller.BrowController;
import org.springframework.stereotype.Service;
import com.elearning.Course_Service.Entity.User_Dto;
import org.springframework.web.client.RestTemplate;

@Service
public class UserClient {

    private final RestTemplate restTemplate;

    public UserClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // adapt URL to your user microservice / gateway
    public Long resolveUserIdFromToken(String token) {
        var response = restTemplate.getForObject(
                "http://USER-SERVICE/api/users/me?token={token}",
                User_Dto.class,
                token
        );
        return response.getId();
    }

    public BrowController.BrowWithUserDto.UserDto getUserById(Long userId) {
        // adapt URL to your user service or gateway
        var user = restTemplate.getForObject(
                "http://USER-SERVICE/api/users/{id}",
                BrowController.BrowWithUserDto.UserDto.class,
                userId
        );
        return user;
    }
}

