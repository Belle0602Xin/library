package com.library.controller;

import com.library.entity.Book;
import com.library.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


public class BookController {

    private BookService bookService;

    @GetMapping
    public ResponseEntity<?> getAllBooks() {
        return new ResponseEntity<> (bookService.getAllBooks(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBookById(@PathVariable Long id) {
        return new ResponseEntity<> (bookService.getBookById(id), HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<?> createBook(@RequestBody Book book) {
        return new ResponseEntity<> (bookService.createBook(book), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateBook(@PathVariable Long id, @RequestBody Book book) {
        return new ResponseEntity<> (bookService.updateBook(id,book), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable Long id) {
        return new ResponseEntity<> (bookService.deleteBook(id), HttpStatus.OK);
    }
}
