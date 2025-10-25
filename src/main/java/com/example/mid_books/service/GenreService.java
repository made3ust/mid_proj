package com.example.mid_books.service;

import com.example.mid_books.dto.GenreDto;
import java.util.List;

public interface GenreService {
    List<GenreDto> getAll();
    GenreDto getById(Long id);
    void addGenre(GenreDto genreDto);
    boolean deleteGenre(Long id);
}