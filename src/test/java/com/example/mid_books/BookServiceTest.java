package com.example.mid_books;

import com.example.mid_books.dto.AuthorDto;
import com.example.mid_books.dto.BookDto;
import com.example.mid_books.dto.GenreDto;
import com.example.mid_books.service.AuthorService;
import com.example.mid_books.service.BookService;
import com.example.mid_books.service.GenreService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Collections;
import java.util.List;
import java.util.Random;

@SpringBootTest
@Transactional
public class BookServiceTest {

    @Autowired
    private BookService bookService;
    @Autowired
    private GenreService genreService;
    @Autowired
    private AuthorService authorService;

    private GenreDto existingGenre;
    private AuthorDto existingAuthor;

    @BeforeEach
    void setup() {
        GenreDto g = new GenreDto();
        g.setName("Service Test Genre");
        genreService.addGenre(g);
        List<GenreDto> genres = genreService.getAll();
        existingGenre = genres.get(genres.size() - 1);

        AuthorDto a = new AuthorDto();
        a.setFullName("Service Test Author");
        authorService.addAuthor(a);
        List<AuthorDto> authors = authorService.getAll();
        existingAuthor = authors.get(authors.size() - 1);

        BookDto b = new BookDto();
        b.setTitle("Setup Book");
        b.setPages(10);
        b.setGenre(existingGenre);
        b.setAuthors(Collections.singletonList(existingAuthor));
        bookService.addBook(b);
    }

    @Test
    void getAllTest() {
        List<BookDto> list = bookService.getAll();
        Assertions.assertNotNull(list);
        Assertions.assertNotEquals(0, list.size());

        for (BookDto dto : list) {
            Assertions.assertNotNull(dto);
            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getTitle());
            Assertions.assertNotNull(dto.getGenre());
            Assertions.assertNotNull(dto.getAuthors());
        }
    }

    @Test
    void getByIdTest() {
        Random random = new Random();
        List<BookDto> list = bookService.getAll();
        int randomIndex = random.nextInt(list.size());

        Long id = list.get(randomIndex).getId();

        BookDto dto = bookService.getById(id);

        Assertions.assertNotNull(dto);
        Assertions.assertEquals(id, dto.getId());
        Assertions.assertNotNull(dto.getGenre());
        Assertions.assertNotNull(dto.getAuthors());

        Assertions.assertNull(bookService.getById(-1L));
    }

    @Test
    void addBookTest() {
        BookDto dto = new BookDto();
        dto.setTitle("Brand New Book");
        dto.setPages(999);
        dto.setGenre(existingGenre);
        dto.setAuthors(Collections.singletonList(existingAuthor));

        bookService.addBook(dto);

        List<BookDto> list = bookService.getAll();
        BookDto created = list.get(list.size() - 1);

        Assertions.assertNotNull(created);
        Assertions.assertEquals(dto.getTitle(), created.getTitle());
        Assertions.assertEquals(existingGenre.getId(), created.getGenre().getId());
        Assertions.assertEquals(existingAuthor.getId(), created.getAuthors().get(0).getId());
    }

    @Test
    void updateBookTest() {
        Random random = new Random();
        List<BookDto> list = bookService.getAll();
        BookDto existing = list.get(random.nextInt(list.size()));
        Long id = existing.getId();

        BookDto updateDto = new BookDto();
        updateDto.setId(id);
        updateDto.setTitle("Updated Title");
        updateDto.setPages(555);
        updateDto.setGenre(existing.getGenre());
        updateDto.setAuthors(existing.getAuthors());

        bookService.updateBook(id, updateDto);

        BookDto updated = bookService.getById(id);
        Assertions.assertNotNull(updated);
        Assertions.assertEquals("Updated Title", updated.getTitle());
        Assertions.assertEquals(555, updated.getPages());
    }

    @Test
    void deleteBookTest() {
        Random random = new Random();
        List<BookDto> list = bookService.getAll();
        Long id = list.get(random.nextInt(list.size())).getId();

        Assertions.assertTrue(bookService.deleteBook(id));
        Assertions.assertNull(bookService.getById(id));
    }
}