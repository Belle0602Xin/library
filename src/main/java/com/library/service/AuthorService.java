package com.library.service;

import com.library.entity.Author;
import com.library.repository.AuthorRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class AuthorService {
    private AuthorRepository authorRepository;

    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    public Author getAuthorById (Long id) {
        return authorRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Author id is not found."));
    }

    public Author createAuthor(Author author) {
        return authorRepository.save(author);
    }


    public Author updateAuthor(Long id, Author author) {
        Author existing = authorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Author id not found"));

        Author updated = Author.builder()
                .id(existing.getId())
                .name(author.getName())
                .books(author.getBooks())
                .build();

        return authorRepository.save(updated);
    }

    public Author deleteAuthor(Long id) {
        Author ifExisting = authorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Author id is not found."));

        authorRepository.deleteById(id);
        return ifExisting;
    }
}
