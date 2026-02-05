package com.library.service;

import com.library.entity.Book;
import com.library.repository.BookRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private BookRepository bookRepository;

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book getBookById (Long id) {
        return bookRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Book id is not found."));
    }

    public Book createBook(Book book) {
        return bookRepository.save(book);
    }

    public Book updateBook(Long id, Book book) {
        Book existing = bookRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Book id not found"));

        Book updated = Book.builder()
                .id(existing.getId())
                .name(book.getName())
                .author(book.getAuthor())
                .build();

        return bookRepository.save(updated);
    }

    public Book deleteBook(Long id) {
        Book ifExisting = bookRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Book id is not found."));

        bookRepository.deleteById(id);
        return ifExisting;
    }

}
