package com.example.mid_books;

import com.example.mid_books.dto.GenreDto;
import com.example.mid_books.mapper.GenreMapper;
import com.example.mid_books.model.Genre;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class GenreMapperTest {

    @Autowired
    private GenreMapper genreMapper;

    @Test
    void toDtoTest() {
        Genre genre = new Genre();
        genre.setId(1L);
        genre.setName("Horror");

        GenreDto genreDto = genreMapper.toDto(genre);

        Assertions.assertNotNull(genreDto);
        Assertions.assertEquals(genre.getId(), genreDto.getId());
        Assertions.assertEquals(genre.getName(), genreDto.getName());
    }

    @Test
    void toEntityTest() {
        GenreDto genreDto = new GenreDto();
        genreDto.setId(1L);
        genreDto.setName("Comedy");

        Genre genre = genreMapper.toEntity(genreDto);

        Assertions.assertNotNull(genre);
        Assertions.assertEquals(genreDto.getId(), genre.getId());
        Assertions.assertEquals(genreDto.getName(), genre.getName());
    }
}