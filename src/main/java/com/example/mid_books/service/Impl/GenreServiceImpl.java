package com.example.mid_books.service.Impl;

import com.example.mid_books.dto.GenreDto;
import com.example.mid_books.mapper.GenreMapper;
import com.example.mid_books.repository.GenreRepository;
import com.example.mid_books.service.GenreService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GenreServiceImpl implements GenreService {
    private final GenreRepository genreRepository;
    private final GenreMapper genreMapper;

    @Override
    public List<GenreDto> getAll() {
        return genreMapper.toDtoList(genreRepository.findAll());
    }

    @Override
    public GenreDto getById(Long id) {
        return genreMapper.toDto(genreRepository.findById(id).orElse(null));
    }

    @Override
    public void addGenre(GenreDto genreDto) {
        genreRepository.save(genreMapper.toEntity(genreDto));
    }

    @Override
    public boolean deleteGenre(Long id) {
        if (!genreRepository.existsById(id)) {
            return false;
        }
        genreRepository.deleteById(id);
        return true;
    }
}