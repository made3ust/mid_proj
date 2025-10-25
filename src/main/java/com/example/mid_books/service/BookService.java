package com.example.mid_books.service;

import com.example.mid_books.dto.BookDto;
import java.util.List;

public interface BookService {
    List<BookDto> getAll();
    BookDto getById(Long id);
    void addBook(BookDto bookDto);
    void updateBook(Long id, BookDto bookDto);
    boolean deleteBook(Long id);
}