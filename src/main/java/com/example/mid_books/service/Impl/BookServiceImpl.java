package com.example.mid_books.service.impl;

import com.example.mid_books.dto.BookDto;
import com.example.mid_books.mapper.BookMapper;
import com.example.mid_books.model.Book;
import com.example.mid_books.repository.BookRepository;
import com.example.mid_books.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    @Override
    public List<BookDto> getAll() {
        return bookMapper.toDtoList(bookRepository.findAll());
    }

    @Override
    public BookDto getById(Long id) {
        return bookMapper.toDto(bookRepository.findById(id).orElse(null));
    }

    @Override
    public void addBook(BookDto bookDto) {
        bookRepository.save(bookMapper.toEntity(bookDto));
    }

    @Override
    public void updateBook(Long id, BookDto bookDto) {
        Book book = bookRepository.findById(id).orElse(null);
        if (book != null) {
            Book bookEntity = bookMapper.toEntity(bookDto);

            book.setTitle(bookDto.getTitle());
            book.setPages(bookDto.getPages());

            book.setGenre(bookEntity.getGenre());
            book.setAuthors(bookEntity.getAuthors());

            bookRepository.save(book);
        }
    }

    @Override
    public boolean deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            return false;
        }
        bookRepository.deleteById(id);
        return true;
    }
}