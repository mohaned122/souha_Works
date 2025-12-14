package com.elearning.Course_Service.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User_Dto {
    private Long id;
    private String username;
    private String email;
    private String role;
    private String token;
}
