package com.example.mid_books.service;

import com.example.mid_books.dto.AuthorDto;
import java.util.List;

public interface AuthorService {
    List<AuthorDto> getAll();
    AuthorDto getById(Long id);
    void addAuthor(AuthorDto authorDto);
    boolean deleteAuthor(Long id);
}