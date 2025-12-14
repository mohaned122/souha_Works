package com.elearning.Course_Service.Controller;


import com.elearning.Course_Service.BookEventPublisher;
import com.elearning.Course_Service.Entity.Brow;
import com.elearning.Course_Service.Repo.BrowRepo;
import com.elearning.Course_Service.service.BrowService;
import com.elearning.Course_Service.service.UserClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/brows")
public class BrowController {

    public record BrowWithUserDto(
            Long id,
            String reason,
            Long bookId,
            LocalDateTime browedAt,
            Long who,
            UserDto user
    ) {
        public record UserDto(Long id, String username, String email) {}
    }


    private final BrowRepo browRepository;
    private final BookEventPublisher bookEventPublisher;
    private final BrowService browService;
    private final UserClient userClient;

    public BrowController(BrowRepo browRepository, BookEventPublisher bookEventPublisher, BrowService browService, UserClient userClient) {
        this.browRepository = browRepository;
        this.bookEventPublisher = bookEventPublisher;
        this.browService = browService;
        this.userClient = userClient;
    }

    @GetMapping
    public List<Brow> getAll() {
        return browRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<BrowWithUserDto> getById(@PathVariable Long id) {
        return browRepository.findById(id)
                .map(b -> {
                    // call user service using the 'who' field
                    var userDto = userClient.getUserById(b.getWho());

                    var dto = new BrowWithUserDto(
                            b.getId(),
                            b.getReason(),
                            b.getBook().getId(),
                            b.getBrowedAt(),
                            b.getWho(),
                            userDto
                    );
                    return ResponseEntity.ok(dto);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }


    @PostMapping
    public Brow create(@RequestHeader("Authorization") String authHeader,
                       @RequestParam Long bookId,
                       @RequestParam String reason,
                       @RequestParam int forHowMany) {

        String token = authHeader.replace("Bearer ", "");
        return browService.createBrow(bookId, token, reason, forHowMany);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        browRepository.deleteById(id);
    }
}
