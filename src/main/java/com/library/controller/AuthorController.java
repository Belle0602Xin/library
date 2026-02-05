package com.library.controller;

import com.library.entity.Author;
import com.library.repository.AuthorRepository;
import com.library.service.AuthorService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/author")
public class AuthorController {

    private AuthorService authorService;

    @GetMapping
    public ResponseEntity<?> getAuthors() {
        return new ResponseEntity<> (authorService.getAllAuthors(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getAuthorById(@PathVariable Long id) {
        return new ResponseEntity<> (authorService.getAuthorById(id), HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<?> createAuthor(@RequestBody Author author) {
        return new ResponseEntity<> (authorService.createAuthor(author), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateAuthor(@PathVariable Long id, @RequestBody Author author) {
        return new ResponseEntity<> (authorService.updateAuthor(id,author), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAuthor(@PathVariable Long id) {
        return new ResponseEntity<> (authorService.deleteAuthor(id), HttpStatus.OK);
    }

}
