package com.example.mid_books;

import com.example.mid_books.dto.AuthorDto;
import com.example.mid_books.mapper.AuthorMapper;
import com.example.mid_books.model.Author;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class AuthorMapperTest {

    @Autowired
    private AuthorMapper authorMapper;

    @Test
    void toDtoTest() {
        Author author = new Author();
        author.setId(5L);
        author.setFullName("Stephen King");

        AuthorDto dto = authorMapper.toDto(author);

        Assertions.assertNotNull(dto);
        Assertions.assertEquals(author.getId(), dto.getId());
        Assertions.assertEquals(author.getFullName(), dto.getFullName());
    }

    @Test
    void toEntityTest() {
        AuthorDto dto = new AuthorDto();
        dto.setId(5L);
        dto.setFullName("Pushkin");

        Author entity = authorMapper.toEntity(dto);

        Assertions.assertNotNull(entity);
        Assertions.assertEquals(dto.getId(), entity.getId());
        Assertions.assertEquals(dto.getFullName(), entity.getFullName());
    }
}