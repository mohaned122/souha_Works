package com.elearning.User_Service;

import com.elearning.User_Service.Entity.DTO.UserDto;
import com.elearning.User_Service.Entity.DTO.status;
import com.elearning.User_Service.Entity.User;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/me")
@AllArgsConstructor
public class MicroController {

    private final UserRepository userRepository;
    private final JwtUtil jwtTokenUtil;

    @GetMapping
    public ResponseEntity<UserDto> me(@RequestParam("token") String token) {

        // 1) extract email from JWT (subject)
        String email = jwtTokenUtil.getUsernameFromToken(token);

        // 2) load user from DB
        Optional<User> user = userRepository.findByEmail(email); // better: use email here

        if (user.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        // 3) map to DTO
        UserDto dto = new UserDto(
                user.get().getId(),
                user.get().getUsername(),
                user.get().getEmail(),
                user.get().getRole()
        );

        return ResponseEntity.ok(dto);
    }

    @GetMapping("/status")
    public status Status() {
        status s = new status();
        s.setNb_student(userRepository.countUserByRoleEquals("STUDENT"));
        s.setNb_teacher(userRepository.countUserByRoleEquals("TEACHER"));
        return s;
    }
}
