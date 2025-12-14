package com.elearning.Course_Service.Controller;

import com.elearning.Course_Service.Entity.Book;
import com.elearning.Course_Service.Repo.BookRepo;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
@AllArgsConstructor
public class bookController {

    private final BookRepo repo;


    @GetMapping
    public List<Book> getAll(){
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Book getById(@PathVariable Long id){
        return repo.findById(id).orElse(null);
    }

    @PostMapping
    public Book create(@RequestBody Book c){
        return repo.save(c);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        repo.deleteById(id);
    }
}
