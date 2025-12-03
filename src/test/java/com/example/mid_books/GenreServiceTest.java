package com.example.mid_books;

import com.example.mid_books.dto.GenreDto;
import com.example.mid_books.service.GenreService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Random;

@SpringBootTest
@Transactional
public class GenreServiceTest {

    @Autowired
    private GenreService genreService;

    @Test
    void getAllTest() {
        List<GenreDto> list = genreService.getAll();
        Assertions.assertNotNull(list);

        if (list.isEmpty()) {
            GenreDto newGenre = new GenreDto();
            newGenre.setName("Init Genre");
            genreService.addGenre(newGenre);
            list = genreService.getAll();
        }

        Assertions.assertNotEquals(0, list.size());

        for (GenreDto genreDto : list) {
            Assertions.assertNotNull(genreDto);
            Assertions.assertNotNull(genreDto.getId());
            Assertions.assertNotNull(genreDto.getName());
        }
    }

    @Test
    void getByIdTest() {
        if (genreService.getAll().isEmpty()) {
            GenreDto g = new GenreDto();
            g.setName("Test");
            genreService.addGenre(g);
        }

        Random random = new Random();
        List<GenreDto> list = genreService.getAll();
        int randomIndex = random.nextInt(list.size());

        Long someIndex = list.get(randomIndex).getId();

        GenreDto genreDto = genreService.getById(someIndex);

        Assertions.assertNotNull(genreDto);
        Assertions.assertEquals(someIndex, genreDto.getId());
        Assertions.assertNotNull(genreDto.getName());

        GenreDto checkNull = genreService.getById(-1L);
        Assertions.assertNull(checkNull);
    }

    @Test
    void addGenreTest() {
        GenreDto genreDto = new GenreDto();
        genreDto.setName("New Unique Genre");

        genreService.addGenre(genreDto);

        List<GenreDto> list = genreService.getAll();
        GenreDto createdGenre = list.get(list.size() - 1);

        Assertions.assertNotNull(createdGenre);
        Assertions.assertNotNull(createdGenre.getId());
        Assertions.assertEquals(genreDto.getName(), createdGenre.getName());
    }

    @Test
    void deleteGenreTest() {
        GenreDto g = new GenreDto();
        g.setName("To Delete");
        genreService.addGenre(g);
        List<GenreDto> list = genreService.getAll();
        Long idToDelete = list.get(list.size() - 1).getId();

        Assertions.assertTrue(genreService.deleteGenre(idToDelete));

        GenreDto check = genreService.getById(idToDelete);
        Assertions.assertNull(check);
    }
}