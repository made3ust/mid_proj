package com.example.mid_books;

import com.example.mid_books.dto.AuthorDto;
import com.example.mid_books.dto.BookDto;
import com.example.mid_books.dto.GenreDto;
import com.example.mid_books.mapper.BookMapper;
import com.example.mid_books.model.Author;
import com.example.mid_books.model.Book;
import com.example.mid_books.model.Genre;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Collections;

@SpringBootTest
public class BookMapperTest {

    @Autowired
    private BookMapper bookMapper;

    @Test
    void toDtoTest() {
        Genre genre = new Genre();
        genre.setId(10L);
        genre.setName("Drama");

        Author author = new Author();
        author.setId(20L);
        author.setFullName("Author Test");

        Book book = new Book();
        book.setId(100L);
        book.setTitle("Mapper Test Book");
        book.setPages(123);
        book.setGenre(genre);
        book.setAuthors(Collections.singletonList(author));

        BookDto dto = bookMapper.toDto(book);

        Assertions.assertNotNull(dto);
        Assertions.assertEquals(book.getId(), dto.getId());
        Assertions.assertEquals(book.getTitle(), dto.getTitle());
        Assertions.assertNotNull(dto.getGenre());
        Assertions.assertEquals("Drama", dto.getGenre().getName());
        Assertions.assertNotNull(dto.getAuthors());
        Assertions.assertEquals(1, dto.getAuthors().size());
    }

    @Test
    void toEntityTest() {
        GenreDto genreDto = new GenreDto();
        genreDto.setId(10L);
        genreDto.setName("Drama");

        AuthorDto authorDto = new AuthorDto();
        authorDto.setId(20L);
        authorDto.setFullName("Author Test");

        BookDto dto = new BookDto();
        dto.setId(200L);
        dto.setTitle("Dto to Entity");
        dto.setPages(456);
        dto.setGenre(genreDto);
        dto.setAuthors(Collections.singletonList(authorDto));

        Book book = bookMapper.toEntity(dto);

        Assertions.assertNotNull(book);
        Assertions.assertEquals(dto.getId(), book.getId());
        Assertions.assertNotNull(book.getGenre());
        Assertions.assertEquals(genreDto.getId(), book.getGenre().getId());
        Assertions.assertNotNull(book.getAuthors());
        Assertions.assertFalse(book.getAuthors().isEmpty());
    }
}