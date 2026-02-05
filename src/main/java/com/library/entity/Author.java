package com.library.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import com.library.entity.Book;
import java.util.List;

@Data
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Author {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    public Long id;

    public String name;

    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
    public List<Book> books;
}
