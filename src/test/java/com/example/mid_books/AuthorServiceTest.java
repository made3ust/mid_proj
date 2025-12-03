package com.example.mid_books;

import com.example.mid_books.dto.AuthorDto;
import com.example.mid_books.service.AuthorService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Random;

@SpringBootTest
@Transactional
public class AuthorServiceTest {

    @Autowired
    private AuthorService authorService;

    @Test
    void getAllTest() {
        List<AuthorDto> list = authorService.getAll();
        Assertions.assertNotNull(list);

        if (list.isEmpty()) {
            AuthorDto a = new AuthorDto();
            a.setFullName("First Author");
            authorService.addAuthor(a);
            list = authorService.getAll();
        }

        Assertions.assertNotEquals(0, list.size());

        for (AuthorDto dto : list) {
            Assertions.assertNotNull(dto);
            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getFullName());
        }
    }

    @Test
    void getByIdTest() {
        if (authorService.getAll().isEmpty()) {
            AuthorDto a = new AuthorDto();
            a.setFullName("Test Author");
            authorService.addAuthor(a);
        }

        Random random = new Random();
        List<AuthorDto> list = authorService.getAll();
        int randomIndex = random.nextInt(list.size());

        Long id = list.get(randomIndex).getId();

        AuthorDto dto = authorService.getById(id);

        Assertions.assertNotNull(dto);
        Assertions.assertEquals(id, dto.getId());
        Assertions.assertNotNull(dto.getFullName());

        Assertions.assertNull(authorService.getById(-999L));
    }

    @Test
    void addAuthorTest() {
        AuthorDto dto = new AuthorDto();
        dto.setFullName("New Author Name");

        authorService.addAuthor(dto);

        List<AuthorDto> list = authorService.getAll();
        AuthorDto created = list.get(list.size() - 1);

        Assertions.assertNotNull(created);
        Assertions.assertNotNull(created.getId());
        Assertions.assertEquals(dto.getFullName(), created.getFullName());
    }

    @Test
    void deleteAuthorTest() {
        AuthorDto dto = new AuthorDto();
        dto.setFullName("Delete Me");
        authorService.addAuthor(dto);
        List<AuthorDto> list = authorService.getAll();
        Long id = list.get(list.size() - 1).getId();

        Assertions.assertTrue(authorService.deleteAuthor(id));
        Assertions.assertNull(authorService.getById(id));
    }
}